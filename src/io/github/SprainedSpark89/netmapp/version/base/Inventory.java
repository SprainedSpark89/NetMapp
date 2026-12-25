package io.github.SprainedSpark89.netmapp.version.base;

/**
 * Inventory / open container contents. The window type differs between versions (legacy numeric
 * menu ids vs 1.13+ namespaced types), so both the raw protocol id and the version key are kept.
 */
public class Inventory {
	public Item[] items = new Item[0];
	public long containerId;
	/** Version-specific raw window/menu type id, kept to help remapping the type differences. */
	public long internalTypeId;
	public String containerName;
	public String originVersion;
}
