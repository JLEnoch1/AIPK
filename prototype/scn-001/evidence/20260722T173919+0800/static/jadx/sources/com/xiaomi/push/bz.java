package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.cg;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class bz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19327a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private WeakReference<Context> f312a;

    public bz(String str, WeakReference<Context> weakReference) {
        this.f19327a = str;
        this.f312a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f312a;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        if (cm.a(this.f19327a) <= by.f310a) {
            com.xiaomi.channel.commonutils.logger.b.b("=====> do not need clean db");
            return;
        }
        cc ccVarA = cc.a(this.f19327a);
        cb cbVarA = cb.a(this.f19327a);
        ccVarA.a(cbVarA);
        cbVarA.a(ca.a(context, this.f19327a, 1000));
        cg.a(context).a((cg.a) ccVarA);
    }
}
