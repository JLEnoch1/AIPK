package com.bykv.vk.component.ttvideo;

/* JADX INFO: loaded from: classes2.dex */
public class PreloaderURLItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8021c;
    private final long d;
    private String[] e;
    private IPreLoaderItemCallBackListener f;

    public PreloaderURLItem(String str, String str2, long j, String[] strArr) {
        this.f8020b = null;
        this.f = null;
        this.f8019a = str;
        this.f8021c = str2;
        this.d = j;
        this.e = strArr;
    }

    public PreloaderURLItem(String str, String str2, long j, String[] strArr, String str3) {
        this.f = null;
        this.f8019a = str;
        this.f8020b = str3;
        this.f8021c = str2;
        this.d = j;
        this.e = strArr;
    }

    public IPreLoaderItemCallBackListener getCallBackListener() {
        return this.f;
    }

    public String getFilePath() {
        return this.f8020b;
    }

    public String getKey() {
        return this.f8019a;
    }

    public long getPreloadSize() {
        return this.d;
    }

    public String[] getUrls() {
        return this.e;
    }

    public String getVideoId() {
        return this.f8021c;
    }

    public void setCallBackListener(IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
        this.f = iPreLoaderItemCallBackListener;
    }

    public void setKey(String str) {
        this.f8019a = str;
    }
}
