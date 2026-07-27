package com.beizi.ad.v2.c;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.beizi.ad.v2.a.a {
    public a(Context context, boolean z) {
        this.f7078a = new b(context);
    }

    public void a(com.beizi.ad.a aVar) {
        com.beizi.ad.v2.a.b bVar = this.f7078a;
        if (bVar != null && (bVar instanceof b)) {
            ((b) bVar).a(aVar);
        }
    }

    public void a(com.beizi.ad.b bVar) {
        com.beizi.ad.v2.a.b bVar2 = this.f7078a;
        if (bVar2 == null) {
            return;
        }
        bVar2.b();
    }

    public void a(Context context) {
        com.beizi.ad.v2.a.b bVar = this.f7078a;
        if (bVar != null && (bVar instanceof b)) {
            ((b) bVar).a(context);
        }
    }
}
