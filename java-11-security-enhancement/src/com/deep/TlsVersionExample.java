package com.deep;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

import javax.net.ssl.SSLSocketFactory;

public class TlsVersionExample {

	public static void main(String[] args) throws UnknownHostException, IOException {

		try (Socket socket = SSLSocketFactory.getDefault().createSocket("google.com", 443)) {
			String[] protocols = ((javax.net.ssl.SSLSocket) socket).getEnabledProtocols();

			for (String protocol : protocols) {
				System.out.println(protocol);
			}
		}
	}
}
