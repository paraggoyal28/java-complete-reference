package com.core.chapter22;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;

public class CharsetNIOExample {
	public static void main(String[] args) throws CharacterCodingException {
		Charset charset = StandardCharsets.UTF_8;

		CharsetEncoder encoder = charset.newEncoder()
				.onMalformedInput(CodingErrorAction.REPLACE)
				.onUnmappableCharacter(CodingErrorAction.REPLACE);

		CharsetDecoder decoder = charset.newDecoder()
				.onMalformedInput(CodingErrorAction.REPORT)
				.onUnmappableCharacter(CodingErrorAction.REPLACE);

		String original = "Namaste नमस्ते \uD83D\uDE80 — Java NIO Charsets";

		CharBuffer charInput = CharBuffer.wrap(original);
		ByteBuffer byteOut = encoder.encode(charInput);

		CharBuffer charOut = decoder.decode(byteOut.asReadOnlyBuffer());
		System.out.println("Decoded: " + charOut.toString());

	}
}
