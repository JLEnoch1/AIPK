package com.beizi.ad.internal.e;

import android.util.Log;
import com.beizi.ad.i;
import com.beizi.ad.internal.k;
import com.beizi.ad.internal.m;
import java.lang.ref.SoftReference;
import java.util.LinkedList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SoftReference<c> f6514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.beizi.ad.internal.e.a.a f6515b;

    public d(c cVar) {
        this.f6514a = new SoftReference<>(cVar);
    }

    @Override // com.beizi.ad.internal.f
    public void a() {
        c cVar = this.f6514a.get();
        if (cVar == null) {
            return;
        }
        g();
        try {
            cVar.a(this);
            cVar.executeOnExecutor(com.beizi.ad.lance.a.c.b().c(), new Void[0]);
        } catch (IllegalStateException e) {
            Log.d("lance", "ignored:" + e.getMessage());
        } catch (RejectedExecutionException unused) {
        }
    }

    @Override // com.beizi.ad.internal.f
    public com.beizi.ad.internal.e c() {
        c cVar = this.f6514a.get();
        if (cVar != null) {
            return cVar.d();
        }
        return null;
    }

    @Override // com.beizi.ad.internal.f
    public com.beizi.ad.b.a d() {
        return null;
    }

    @Override // com.beizi.ad.internal.m
    public void e() {
        c cVar = this.f6514a.get();
        if (cVar != null) {
            cVar.cancel(true);
        }
        a((LinkedList<com.beizi.ad.internal.d.a>) null);
        com.beizi.ad.internal.e.a.a aVar = this.f6515b;
        if (aVar != null) {
            aVar.a(true);
            this.f6515b = null;
        }
    }

    @Override // com.beizi.ad.internal.f
    public void a(int i) {
        h();
        c cVar = this.f6514a.get();
        if (cVar != null) {
            cVar.e().a(i);
        }
    }

    @Override // com.beizi.ad.internal.f
    public void a(final com.beizi.ad.internal.f.c cVar) {
        c cVar2 = this.f6514a.get();
        if (cVar2 != null) {
            boolean zH = cVar.h();
            boolean z = (b() == null || b().isEmpty()) ? false : true;
            Log.d("lance", zH + "=====" + z);
            if (!zH && !z) {
                cVar2.e().a(3);
                return;
            }
            if (zH) {
                a(cVar.g());
            }
            if (b() != null && !b().isEmpty()) {
                com.beizi.ad.internal.d.a aVarI = i();
                if (aVarI != null) {
                    aVarI.a(cVar.j());
                }
                this.f6515b = com.beizi.ad.internal.e.a.a.a(aVarI, this, cVar);
                return;
            }
            final a aVar = (a) cVar.a();
            aVar.a(cVar2.d().a());
            aVar.a(cVar2.a());
            aVar.b(cVar2.b());
            a(new com.beizi.ad.internal.f.b() { // from class: com.beizi.ad.internal.e.d.1
                @Override // com.beizi.ad.internal.f.b
                public k a() {
                    return k.NATIVE;
                }

                @Override // com.beizi.ad.internal.f.b
                public boolean b() {
                    return false;
                }

                @Override // com.beizi.ad.internal.f.b
                public com.beizi.ad.internal.view.c c() {
                    return null;
                }

                @Override // com.beizi.ad.internal.f.b
                public i d() {
                    return aVar;
                }

                @Override // com.beizi.ad.internal.f.b
                public String e() {
                    return "";
                }

                @Override // com.beizi.ad.internal.f.b
                public String f() {
                    return cVar.e();
                }

                @Override // com.beizi.ad.internal.f.b
                public String g() {
                    return cVar.f();
                }

                @Override // com.beizi.ad.internal.f.b
                public void h() {
                    aVar.h();
                }

                @Override // com.beizi.ad.internal.f.b
                public boolean i() {
                    return cVar.P();
                }

                @Override // com.beizi.ad.internal.f.b
                public com.beizi.ad.internal.f.c j() {
                    return cVar;
                }

                @Override // com.beizi.ad.internal.f.b
                public String k() {
                    com.beizi.ad.internal.f.c cVar3 = cVar;
                    if (cVar3 == null) {
                        return null;
                    }
                    return cVar3.W();
                }
            });
        }
    }

    public void a(com.beizi.ad.internal.f.b bVar) {
        h();
        if (this.f6515b != null) {
            this.f6515b = null;
        }
        c cVar = this.f6514a.get();
        if (cVar != null) {
            cVar.e().a(bVar);
        } else {
            bVar.h();
        }
    }
}
