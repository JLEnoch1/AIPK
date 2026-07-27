package com.vivo.push.c;

import android.content.Context;
import com.vivo.push.util.ContextDelegate;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static volatile d d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f19035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f19036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f19037c;

    private d(Context context) {
        if (this.f19035a == null) {
            this.f19037c = ContextDelegate.getContext(context.getApplicationContext());
            this.f19035a = new e(this.f19037c);
        }
        if (this.f19036b == null) {
            this.f19036b = new a();
        }
    }

    public static d a(Context context) {
        if (d == null) {
            synchronized (d.class) {
                if (d == null && context != null) {
                    d = new d(context);
                }
            }
        }
        return d;
    }

    public final b a() {
        return this.f19035a;
    }
}
