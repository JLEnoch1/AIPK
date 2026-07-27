package com.beizi.ad.internal.d;

import android.content.Context;
import com.beizi.ad.internal.k;

/* JADX INFO: loaded from: classes2.dex */
public class c extends b {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c(Context context, com.beizi.ad.internal.f fVar, a aVar, com.beizi.ad.internal.c cVar, com.beizi.ad.internal.f.c cVar2) {
        int i;
        super(fVar, aVar, cVar, k.BANNER, cVar2);
        if (a(d.class)) {
            e();
            g();
            if (context != null) {
                if (d()) {
                    i = 0;
                } else {
                    this.e.a(((d) this.f6463b).a(this, context, this.f6464c.b(), this.f6464c.e(), this.f6464c.c(), this.f6464c.d(), a()));
                    i = -1;
                }
            }
            int i2 = (i == -1 && this.e.getView() == null) ? 0 : i;
            if (i2 != -1) {
                a(i2);
            }
        }
    }

    public static c a(Context context, com.beizi.ad.internal.f fVar, a aVar, com.beizi.ad.internal.c cVar, com.beizi.ad.internal.f.c cVar2) {
        c cVar3 = new c(context, fVar, aVar, cVar, cVar2);
        if (cVar3.g) {
            return null;
        }
        return cVar3;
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
