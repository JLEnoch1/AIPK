package com.netease.nimlib.sdk.event.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EventSubscribeRequest {
    private int eventType;
    private long expiry;
    private List<String> publishers;
    private boolean syncCurrentValue;

    public int getEventType() {
        return this.eventType;
    }

    public long getExpiry() {
        return this.expiry;
    }

    public List<String> getPublishers() {
        return this.publishers;
    }

    public boolean isSyncCurrentValue() {
        return this.syncCurrentValue;
    }

    public void setEventType(int i) {
        this.eventType = i;
    }

    public void setExpiry(long j) {
        this.expiry = j;
    }

    public void setPublishers(List<String> list) {
        this.publishers = list;
    }

    public void setSyncCurrentValue(boolean z) {
        this.syncCurrentValue = z;
    }
}
