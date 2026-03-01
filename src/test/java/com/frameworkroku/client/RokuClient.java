package com.frameworkroku.client;

import java.net.HttpURLConnection;
import java.net.URL;

public class RokuClient {

    private final String ip;

    public RokuClient(String ip) {
        this.ip = ip;
    }

    public void press(String key, int times) {
        try {
            for (int i = 0; i < times; i++) {
                URL url = new URL("http://" + ip + ":8060/keypress/" + key);
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod("POST");
                con.getResponseCode();
                Thread.sleep(300);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
