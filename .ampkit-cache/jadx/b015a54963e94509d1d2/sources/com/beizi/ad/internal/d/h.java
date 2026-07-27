package com.beizi.ad.internal.d;

import android.content.Context;
import android.view.ViewGroup;
import com.beizi.ad.internal.k;

/* JADX INFO: loaded from: classes2.dex */
public class h extends b {
    private h(Context context, com.beizi.ad.internal.f fVar, a aVar, com.beizi.ad.internal.c cVar, ViewGroup viewGroup, com.beizi.ad.internal.f.c cVar2) {
        super(fVar, aVar, cVar, k.SPLASH, cVar2);
        if (a(i.class)) {
            e();
            g();
            int i = 0;
            if (context != null) {
                try {
                    if (!d()) {
                        ((i) this.f6463b).a(this, context, this.f6464c.b(), this.f6464c.e(), this.f6464c.c(), this.f6464c.d(), a(), viewGroup);
                        i = -1;
                    }
                } catch (Error | Exception unused) {
                }
            }
            if (i != -1) {
                a(i);
            }
        }
    }

    public static h a(Context context, com.beizi.ad.internal.f fVar, a aVar, com.beizi.ad.internal.c cVar, ViewGroup viewGroup, com.beizi.ad.internal.f.c cVar2) {
        h hVar = new h(context, fVar, aVar, cVar, viewGroup, cVar2);
        if (hVar.g) {
            return null;
        }
        return hVar;
    }

    @Override // com.beizi.ad.internal.d.b
    public void c() {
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
