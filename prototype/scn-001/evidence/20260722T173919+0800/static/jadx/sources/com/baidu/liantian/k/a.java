package com.baidu.liantian.k;

import android.content.Context;
import android.content.ServiceConnection;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f3991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f3992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ServiceConnection f3993c;
    private com.baidu.liantian.j.c d;

    public a(Context context, com.baidu.liantian.j.c cVar) {
        this.f3991a = context;
        this.d = cVar;
    }

    public final String a() {
        try {
            c cVar = this.f3992b;
            if (cVar != null) {
                return cVar.a();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
