package com.netease.mobsec.grow;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14137a;

    public l(Context context) {
        this.f14137a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m.a(this.f14137a);
        } catch (Exception unused) {
        }
    }
}
