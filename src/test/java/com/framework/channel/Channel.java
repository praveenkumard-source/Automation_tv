package com.framework.channel;

public enum Channel {

    KWTX("com.quickplay.app.graymedia.kwtx"),
    WANF("com.quickplay.app.graymedia.wanf");

    private final String pkg;

    Channel(String pkg) {
        this.pkg = pkg;
    }

    public String pkg() {
        return pkg;
    }
}
