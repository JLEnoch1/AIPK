package com.beizi.ad.internal.splash;

/* JADX INFO: loaded from: classes2.dex */
public class SplashUnifiedAdResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6735c;
    private String d;
    private String e;
    private boolean f;
    private String g;
    private boolean h;

    public String getElements() {
        return this.e;
    }

    public String getIconUrl() {
        return this.f6734b;
    }

    public String getImageUrl() {
        return this.f6733a;
    }

    public String getPrice() {
        return this.d;
    }

    public String getTextUrl() {
        return this.f6735c;
    }

    public String getVideoUrl() {
        return this.g;
    }

    public boolean isDownloadApp() {
        return this.f;
    }

    public boolean isVideo() {
        return this.h;
    }

    public void setDownloadApp(boolean z) {
        this.f = z;
    }

    public void setElements(String str) {
        this.e = str;
    }

    public void setIconUrl(String str) {
        this.f6734b = str;
    }

    public void setImageUrl(String str) {
        this.f6733a = str;
    }

    public void setPrice(String str) {
        this.d = str;
    }

    public void setTextUrl(String str) {
        this.f6735c = str;
    }

    public void setVideo(boolean z) {
        this.h = z;
    }

    public void setVideoUrl(String str) {
        this.g = str;
    }
}
