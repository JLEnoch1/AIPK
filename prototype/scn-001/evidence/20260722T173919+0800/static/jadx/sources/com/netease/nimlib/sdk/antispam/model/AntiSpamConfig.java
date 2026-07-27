package com.netease.nimlib.sdk.antispam.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class AntiSpamConfig implements Serializable {
    private String antiSpamBusinessId;

    public AntiSpamConfig() {
    }

    public String getAntiSpamBusinessId() {
        return this.antiSpamBusinessId;
    }

    public void setAntiSpamBusinessId(String str) {
        this.antiSpamBusinessId = str;
    }

    public String toString() {
        return "AntiSpamConfig{antiSpamBusinessId='" + this.antiSpamBusinessId + "'}";
    }

    public AntiSpamConfig(String str) {
        this.antiSpamBusinessId = str;
    }
}
