// Part of SourceAFIS CLI for Java: https://sourceafis.machinezoo.com/cli
package com.machinezoo.sourceafis.cli.inputs;

import java.nio.file.*;

public record GrayscaleImageCache(Dataset dataset) implements DownloadCache {
	@Override
	public Path category() {
		return Paths.get("grayscale");
	}
	@Override
	public Path sector() {
		return dataset.path();
	}
	@Override
	public String url() {
		return switch (dataset) {
			case FVC2000_1B -> "https://sourceafis.machinezoo.com/datasets/fvc2000-1b-gray.zip";
			case FVC2000_2B -> "https://sourceafis.machinezoo.com/datasets/fvc2000-2b-gray.zip";
			case FVC2000_3B -> "https://sourceafis.machinezoo.com/datasets/fvc2000-3b-gray.zip";
			case FVC2000_4B -> "https://sourceafis.machinezoo.com/datasets/fvc2000-4b-gray.zip";
			case FVC2002_1B -> "https://sourceafis.machinezoo.com/datasets/fvc2002-1b-gray.zip";
			case FVC2002_2B -> "https://sourceafis.machinezoo.com/datasets/fvc2002-2b-gray.zip";
			case FVC2002_3B -> "https://sourceafis.machinezoo.com/datasets/fvc2002-3b-gray.zip";
			case FVC2002_4B -> "https://sourceafis.machinezoo.com/datasets/fvc2002-4b-gray.zip";
			case FVC2004_1B -> "https://sourceafis.machinezoo.com/datasets/fvc2004-1b-gray.zip";
			case FVC2004_2B -> "https://sourceafis.machinezoo.com/datasets/fvc2004-2b-gray.zip";
			case FVC2004_3B -> "https://sourceafis.machinezoo.com/datasets/fvc2004-3b-gray.zip";
			case FVC2004_4B -> "https://sourceafis.machinezoo.com/datasets/fvc2004-4b-gray.zip";
		};
	}
}
