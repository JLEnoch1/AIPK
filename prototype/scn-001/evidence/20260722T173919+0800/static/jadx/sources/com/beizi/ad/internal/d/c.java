package com.beizi.ad.internal.d;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class c extends b {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private c(android.content.Context r9, com.beizi.ad.internal.f r10, com.beizi.ad.internal.d.a r11, com.beizi.ad.internal.c r12, com.beizi.ad.internal.f.c r13) {
        /*
            r8 = this;
            com.beizi.ad.internal.k r4 = com.beizi.ad.internal.k.BANNER
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Class<com.beizi.ad.internal.d.d> r10 = com.beizi.ad.internal.d.d.class
            boolean r10 = r8.a(r10)
            if (r10 != 0) goto L13
            return
        L13:
            r8.e()
            r8.g()
            r10 = -1
            r11 = 0
            if (r9 == 0) goto L52
            boolean r12 = r8.d()     // Catch: java.lang.Throwable -> L51
            if (r12 != 0) goto L52
            com.beizi.ad.b.b r12 = r8.f6463b     // Catch: java.lang.Throwable -> L51
            r0 = r12
            com.beizi.ad.internal.d.d r0 = (com.beizi.ad.internal.d.d) r0     // Catch: java.lang.Throwable -> L51
            com.beizi.ad.internal.d.a r12 = r8.f6464c     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = r12.b()     // Catch: java.lang.Throwable -> L51
            com.beizi.ad.internal.d.a r12 = r8.f6464c     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = r12.e()     // Catch: java.lang.Throwable -> L51
            com.beizi.ad.internal.d.a r12 = r8.f6464c     // Catch: java.lang.Throwable -> L51
            int r5 = r12.c()     // Catch: java.lang.Throwable -> L51
            com.beizi.ad.internal.d.a r12 = r8.f6464c     // Catch: java.lang.Throwable -> L51
            int r6 = r12.d()     // Catch: java.lang.Throwable -> L51
            com.beizi.ad.b.a r7 = r8.a()     // Catch: java.lang.Throwable -> L51
            r1 = r8
            r2 = r9
            android.view.View r9 = r0.a(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L51
            com.beizi.ad.internal.d.e r12 = r8.e     // Catch: java.lang.Throwable -> L51
            r12.a(r9)     // Catch: java.lang.Throwable -> L51
            r9 = -1
            goto L53
        L51:
        L52:
            r9 = 0
        L53:
            if (r9 != r10) goto L5e
            com.beizi.ad.internal.d.e r12 = r8.e
            android.view.View r12 = r12.getView()
            if (r12 != 0) goto L5e
            goto L5f
        L5e:
            r11 = r9
        L5f:
            if (r11 == r10) goto L64
            r8.a(r11)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beizi.ad.internal.d.c.<init>(android.content.Context, com.beizi.ad.internal.f, com.beizi.ad.internal.d.a, com.beizi.ad.internal.c, com.beizi.ad.internal.f.c):void");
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
