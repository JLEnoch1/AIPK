package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public class dj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile dj f19382a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private di f381a;

    public static dj a() {
        if (f19382a == null) {
            synchronized (dj.class) {
                if (f19382a == null) {
                    f19382a = new dj();
                }
            }
        }
        return f19382a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public di m326a() {
        return this.f381a;
    }

    public void a(di diVar) {
        this.f381a = diVar;
    }
}
