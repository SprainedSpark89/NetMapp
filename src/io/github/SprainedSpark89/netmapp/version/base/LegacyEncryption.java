package io.github.SprainedSpark89.netmapp.version.base;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/**
 * Crypto used by the 1.5.x-1.6.x (protocols 60-78) legacy login handshake: the server sends a
 * 1024-bit RSA public key plus a 4-byte nonce in the "hello" packet (id 253); the client replies
 * with the RSA-encrypted 16-byte AES key and nonce (packet id 252). After the server echoes an
 * empty id 252 packet, both directions are encrypted with AES-128/CFB8 using the secret key as
 * both key and IV (BouncyCastle {@code CFBBlockCipher(new AESFastEngine(), 8)} in the client).
 */
public final class LegacyEncryption {

	private static final KeyPair KEY_PAIR = generateKeyPair();
	private static final SecureRandom RANDOM = new SecureRandom();

	private LegacyEncryption() {
	}

	private static KeyPair generateKeyPair() {
		try {
			KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
			generator.initialize(1024);
			return generator.generateKeyPair();
		} catch (Exception e) {
			throw new IllegalStateException("Could not generate legacy login RSA key pair", e);
		}
	}

	/** X.509-encoded RSA public key sent in the server "hello" packet. */
	public static byte[] publicKeyEncoded() {
		return KEY_PAIR.getPublic().getEncoded();
	}

	public static byte[] newNonce() {
		byte[] nonce = new byte[4];
		RANDOM.nextBytes(nonce);
		return nonce;
	}

	/** Decrypts the client's RSA-encrypted AES session key. */
	public static SecretKey decryptSecretKey(byte[] encrypted) {
		byte[] raw = rsaDecrypt(encrypted);
		return new javax.crypto.spec.SecretKeySpec(raw, "AES");
	}

	/** Decrypts an RSA block with the server's private key (PKCS#1 v1.5 padding). */
	public static byte[] rsaDecrypt(byte[] data) {
		try {
			Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
			cipher.init(Cipher.DECRYPT_MODE, KEY_PAIR.getPrivate());
			return cipher.doFinal(data);
		} catch (Exception e) {
			throw new IllegalStateException("RSA decrypt failed", e);
		}
	}

	/** Encrypts with the server's public key (used by tests/synthetic legacy clients). */
	public static byte[] rsaEncrypt(byte[] data) {
		try {
			Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
			cipher.init(Cipher.ENCRYPT_MODE, KEY_PAIR.getPublic());
			return cipher.doFinal(data);
		} catch (Exception e) {
			throw new IllegalStateException("RSA encrypt failed", e);
		}
	}

	/** One direction pair of streaming AES-128/CFB8 ciphers keyed from the login secret key. */
	public static final class Stream {
		private final Cipher decryptCipher;
		private final Cipher encryptCipher;

		public Stream(SecretKey key) {
			try {
				byte[] iv = key.getEncoded();
				decryptCipher = Cipher.getInstance("AES/CFB8/NoPadding");
				decryptCipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(iv));
				encryptCipher = Cipher.getInstance("AES/CFB8/NoPadding");
				encryptCipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
			} catch (Exception e) {
				throw new IllegalStateException("Could not initialize legacy stream cipher", e);
			}
		}

		public synchronized byte[] decrypt(byte[] data) {
			if (data == null || data.length == 0) return new byte[0];
			try {
				return decryptCipher.update(data);
			} catch (Exception e) {
				throw new IllegalStateException("Legacy stream decrypt failed", e);
			}
		}

		public synchronized byte[] encrypt(byte[] data) {
			if (data == null || data.length == 0) return new byte[0];
			try {
				return encryptCipher.update(data);
			} catch (Exception e) {
				throw new IllegalStateException("Legacy stream encrypt failed", e);
			}
		}
	}
}
