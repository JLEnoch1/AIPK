package com.beizi.ad.internal.d;

import android.content.Context;
import com.beizi.ad.internal.k;

/* JADX INFO: loaded from: classes2.dex */
public class f extends b {
    private f(Context context, com.beizi.ad.internal.f fVar, a aVar, com.beizi.ad.internal.c cVar, com.beizi.ad.internal.f.c cVar2) {
        super(fVar, aVar, cVar, k.INTERSTITIAL, cVar2);
        if (a(g.class)) {
            e();
            g();
            int i = 0;
            if (context != null) {
                try {
                    ((g) this.f6463b).a(this, context, this.f6464c.b(), this.f6464c.e(), a());
                    i = -1;
                } catch (Error | Exception unused) {
                }
            }
            if (i != -1) {
                a(i);
            }
        }
    }

    public static f a(Context context, com.beizi.ad.internal.f fVar, a aVar, com.beizi.ad.internal.c cVar, com.beizi.ad.internal.f.c cVar2) {
        f fVar2 = new f(context, fVar, aVar, cVar, cVar2);
        if (fVar2.g) {
            return null;
        }
        return fVar2;
    }

    @Override // com.beizi.ad.internal.d.b
    public void c() {
        if (this.f6463b == null || d()) {
            return;
        }
        ((g) this.f6463b).a();
    }

    @Override // com.beizi.ad.internal.d.b
    public void i() {
        this.i = true;
        com.beizi.ad.b.b bVar = this.f6463b;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // com.beizi.ad.internal.d.b
    public void j() {
        com.beizi.ad.b.b bVar = this.f6463b;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // com.beizi.ad.internal.d.b
    public void k() {
        com.beizi.ad.b.b bVar = this.f6463b;
        if (bVar != null) {
            bVar.d();
        }
    }
}
