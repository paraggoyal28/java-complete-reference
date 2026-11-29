package com.core.chapter22;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class MappedChannelWrite {
	public static void main(String[] args) {
	    // Obtain a channel to the file within a try-with-resources block
		try (FileChannel fChen = (FileChannel) Files.newByteChannel(Path.of("test.txt"),
				StandardOpenOption.WRITE,
				StandardOpenOption.READ,
				StandardOpenOption.CREATE)) {
			// Then, map the file into the buffer
			MappedByteBuffer mBuf = fChen.map(FileChannel.MapMode.READ_WRITE, 0, 26);

			// Write some byte to the buffer
			for (int i = 0; i < 26; ++i) {
				mBuf.put((byte) ('A' + i));
			}

		} catch (InvalidPathException e) {
			System.err.println("Path error: " + e.getMessage());
		} catch (IOException ioException) {
			System.err.println("IO Error: " + ioException.getMessage());
		}
	}
}
