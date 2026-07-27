package com.cntrust.securecore.bean;

/* JADX INFO: loaded from: classes3.dex */
public class ServerInfo {
    private String mIP;
    private int mPort;

    public ServerInfo(String str, int i) {
        this.mIP = str;
        this.mPort = i;
    }

    public final String getIP() {
        return this.mIP;
    }

    public final int getPort() {
        return this.mPort;
    }

    public final void setIP(String str) {
        this.mIP = str;
    }

    public final void setPort(int i) {
        this.mPort = i;
    }

    public ServerInfo() {
        this.mIP = "";
        this.mPort = 0;
    }
}
