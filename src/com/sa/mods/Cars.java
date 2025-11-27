package com.sa.mods;

public record Cars(String name,String brand) {
	@Override
	public final String toString() {
		return this.name+"\n"+this.brand;
	}
}
