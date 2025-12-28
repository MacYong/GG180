package com.golde.nrus.hers;


import android.content.Context;
import android.content.res.AssetManager;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;

import fi.iki.elonen.NanoHTTPD;

public class GameSetting extends NanoHTTPD {
    private final AssetManager Manager;

    private static int prot = findRushersPort();

    public static int findRushersPort() {
        ServerSocket serverSocket = null;
        try {
            serverSocket = new ServerSocket(0);
            int port = serverSocket.getLocalPort();
            return port;
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        } finally {
            if (serverSocket != null) {
                try {
                    serverSocket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    private String getGoldenTypeByExtension(String extension) {
        switch (extension) {
            case "html":
                return NanoHTTPD.MIME_HTML;
            case "css":
                return "text/css";
            case "js":
                return "application/javascript";
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            default:
                return NanoHTTPD.MIME_HTML;
        }
    }

    @Override
    public NanoHTTPD.Response serve(NanoHTTPD.IHTTPSession session) {
        String str = session.getUri();
        try {
            if (str.equals("/")) {
                str = "/index.html";
            }
            String name = str.substring(1);

            InputStream fileInputStream = Manager.open(name);
            if (fileInputStream == null) {
                return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, NanoHTTPD.MIME_PLAINTEXT, "Not found");
            }
            String mimeType = getGoldenType(name);
            return newChunkedResponse(NanoHTTPD.Response.Status.OK, mimeType, fileInputStream);
        } catch (IOException e) {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.INTERNAL_ERROR, NanoHTTPD.MIME_PLAINTEXT, "Internal Server Error");
        } catch (StringIndexOutOfBoundsException e) {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, NanoHTTPD.MIME_PLAINTEXT, "Not Found");
        }
    }

    private String getGoldenType(String fileName) {
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1);
        return getGoldenTypeByExtension(extension);
    }

    public GameSetting(Context context) throws IOException {
        super(prot);
        Manager = context.getAssets();
    }

    @Override
    public void start() throws IOException {
        super.start();
    }

    public int getProt() {
        return prot;
    }

    @Override
    public void stop() {
        super.stop();
    }

}
