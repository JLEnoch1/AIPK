package cn.sharesdk.framework.authorize;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected d f2670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f2671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected SSOListener f2672c;

    public e(d dVar) {
        this.f2670a = dVar;
        this.f2672c = dVar.a().getSSOListener();
    }

    public abstract void a();

    public void a(int i) {
        this.f2671b = i;
    }

    public void a(int i, int i2, Intent intent) {
    }

    protected void a(Intent intent) {
    }
}
