package com.netease.nimlib.sdk.event.model;

/* JADX INFO: loaded from: classes4.dex */
public class EventSubscribeResult {
    protected int eventType;
    protected long expiry;
    protected String publisherAccount;
    protected long time;

    public int getEventType() {
        return this.eventType;
    }

    public long getExpiry() {
        return this.expiry;
    }

    public String getPublisherAccount() {
        return this.publisherAccount;
    }

    public long getTime() {
        return this.time;
    }
}
