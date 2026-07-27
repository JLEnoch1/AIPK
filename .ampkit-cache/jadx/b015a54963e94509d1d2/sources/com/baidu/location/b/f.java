package com.baidu.location.b;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f4062a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f4063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4064c = -1;

    public static f a() {
        f fVar;
        synchronized (f4062a) {
            if (f4063b == null) {
                f4063b = new f();
            }
            fVar = f4063b;
        }
        return fVar;
    }

    public void a(int i, int i2, String str) {
        if (i2 != this.f4064c) {
            this.f4064c = i2;
            Bundle bundle = new Bundle();
            bundle.putInt("loctype", i);
            bundle.putInt("diagtype", i2);
            bundle.putByteArray("diagmessage", str.getBytes());
            b.a().a(bundle, 303);
        }
    }

    public void b() {
        this.f4064c = -1;
    }
}
