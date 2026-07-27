package com.beizi.ad.internal;

import android.util.Log;
import com.beizi.ad.internal.f.a;
import java.util.LinkedList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.beizi.ad.internal.f.a f6722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f6723b = new e(h.a().e(), com.beizi.ad.internal.h.o.a());

    l() {
    }

    @Override // com.beizi.ad.internal.f
    public void a() {
        this.f6722a = new com.beizi.ad.internal.f.a(new a.C0131a());
        g();
        try {
            this.f6722a.a(this);
            this.f6722a.executeOnExecutor(com.beizi.ad.lance.a.c.b().c(), new Void[0]);
        } catch (IllegalStateException e) {
            Log.d("lance", "ignored:" + e.getMessage());
        } catch (RejectedExecutionException unused) {
        }
    }

    @Override // com.beizi.ad.internal.f
    public void a(int i) {
    }

    @Override // com.beizi.ad.internal.f
    public void a(com.beizi.ad.internal.f.c cVar) {
    }

    @Override // com.beizi.ad.internal.f
    public e c() {
        return this.f6723b;
    }

    @Override // com.beizi.ad.internal.f
    public com.beizi.ad.b.a d() {
        return null;
    }

    @Override // com.beizi.ad.internal.m
    public void e() {
        com.beizi.ad.internal.f.a aVar = this.f6722a;
        if (aVar != null) {
            aVar.cancel(true);
            this.f6722a = null;
        }
        a((LinkedList<com.beizi.ad.internal.d.a>) null);
    }
}
