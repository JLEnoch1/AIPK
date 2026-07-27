package com.netease.nimlib.sdk.msg.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class BroadcastMessage implements Serializable {
    private String content;
    private String fromAccount;
    private long id;
    private long time;

    public String getContent() {
        return this.content;
    }

    public String getFromAccount() {
        return this.fromAccount;
    }

    public long getId() {
        return this.id;
    }

    public long getTime() {
        return this.time;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setFromAccount(String str) {
        this.fromAccount = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setTime(long j) {
        this.time = j;
    }
}
