package com.baidu.location.indoor.a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f4427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f4428c;
    private c d;
    private c e;
    private a f;

    public void a(int i) {
        this.f4426a = i;
    }

    public void a(a aVar) {
        this.f = aVar;
    }

    public void a(c cVar) {
        this.f4428c = cVar;
    }

    public void a(e eVar) {
        this.f4427b = eVar;
    }

    public void b(c cVar) {
        this.d = cVar;
    }

    public void c(c cVar) {
        this.e = cVar;
    }

    public String toString() {
        return "BaiduBleDataModel{anchorId=" + this.f4426a + ", deviceBean=" + this.f4427b + ", firstUserModel=" + this.f4428c + ", secondUserModel=" + this.d + ", thirdUserModel=" + this.e + ", aoaDevice=" + this.f + '}';
    }
}
