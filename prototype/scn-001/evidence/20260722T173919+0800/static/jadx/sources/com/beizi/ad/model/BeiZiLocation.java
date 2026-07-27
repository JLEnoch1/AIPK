package com.beizi.ad.model;

/* JADX INFO: loaded from: classes2.dex */
public class BeiZiLocation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6964c;
    private long d;

    public BeiZiLocation() {
    }

    public String getLatitude() {
        return this.f6963b;
    }

    public String getLongitude() {
        return this.f6962a;
    }

    public long getTime() {
        return this.d;
    }

    public String getType() {
        return this.f6964c;
    }

    public void setLatitude(String str) {
        this.f6963b = str;
    }

    public void setLongitude(String str) {
        this.f6962a = str;
    }

    public void setTime(long j) {
        this.d = j;
    }

    public void setType(String str) {
        this.f6964c = str;
    }

    public BeiZiLocation(String str, String str2, String str3, long j) {
        this.f6962a = str;
        this.f6963b = str2;
        this.f6964c = str3;
        this.d = j;
    }
}
