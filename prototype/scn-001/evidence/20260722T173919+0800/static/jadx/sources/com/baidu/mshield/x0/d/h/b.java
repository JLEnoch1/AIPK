package com.baidu.mshield.x0.d.h;

import android.annotation.TargetApi;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(9)
public abstract class b implements a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5617a;

    public b() {
        this(5);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        try {
            return bVar.f5617a - this.f5617a;
        } catch (Throwable th) {
            com.baidu.mshield.x0.d.d.a(th);
            return 0;
        }
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public b(int i) {
        this.f5617a = i;
    }
}
