package com.baidu.platform.comapi.util;

import com.baidu.vi.VIContext;

/* JADX INFO: loaded from: classes2.dex */
public class SysOSUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SysOSUtil f6012a = new SysOSUtil();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.baidu.platform.comapi.util.a.b f6013b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.baidu.platform.comapi.util.a.a f6014c = null;
    private boolean d = false;
    private String e = "";
    private String f = "";
    private String g = "";

    private SysOSUtil() {
    }

    public static SysOSUtil getInstance() {
        return f6012a;
    }

    public String getCompatibleSdcardPath() {
        com.baidu.platform.comapi.util.a.b bVar = this.f6013b;
        return bVar != null ? bVar.a() : "";
    }

    public float getDensity() {
        com.baidu.platform.comapi.util.a.a aVar = this.f6014c;
        if (aVar != null) {
            return aVar.a();
        }
        return 1.0f;
    }

    public int getDensityDPI() {
        com.baidu.platform.comapi.util.a.a aVar = this.f6014c;
        if (aVar != null) {
            return aVar.b();
        }
        return 1;
    }

    public String getExternalFilesDir() {
        com.baidu.platform.comapi.util.a.b bVar = this.f6013b;
        return bVar != null ? bVar.b() : "";
    }

    public String getGLRenderer() {
        return this.g;
    }

    public String getGLVersion() {
        return this.f;
    }

    public String getNetType() {
        return this.e;
    }

    public String getOutputCache() {
        com.baidu.platform.comapi.util.a.b bVar = this.f6013b;
        return bVar != null ? bVar.c() : "";
    }

    public String getOutputDirPath() {
        com.baidu.platform.comapi.util.a.b bVar = this.f6013b;
        return bVar != null ? bVar.d() : "";
    }

    public int getScreenHeight() {
        com.baidu.platform.comapi.util.a.a aVar = this.f6014c;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    public int getScreenWidth() {
        com.baidu.platform.comapi.util.a.a aVar = this.f6014c;
        if (aVar != null) {
            return aVar.d();
        }
        return 0;
    }

    public String getSdcardPath() {
        com.baidu.platform.comapi.util.a.b bVar = this.f6013b;
        return bVar != null ? bVar.e() : "";
    }

    public void init(com.baidu.platform.comapi.util.a.b bVar, com.baidu.platform.comapi.util.a.a aVar) {
        if (this.d) {
            return;
        }
        this.f6013b = bVar;
        this.f6014c = aVar;
        if (bVar == null) {
            this.f6013b = new com.baidu.platform.comapi.util.a.b();
        }
        if (this.f6014c == null) {
            this.f6014c = new com.baidu.platform.comapi.util.a.a();
        }
        this.f6013b.a(VIContext.getContext());
        this.f6014c.a(VIContext.getContext());
        try {
            NetworkUtil.registerNetwork(VIContext.getContext());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.d = true;
    }

    public void setGLInfo(String str, String str2) {
        if (this.g.equals(str2) && this.f.equals(str)) {
            return;
        }
        this.f = str;
        this.g = str2;
    }

    public void updateNetType(String str) {
        this.e = str;
    }
}
