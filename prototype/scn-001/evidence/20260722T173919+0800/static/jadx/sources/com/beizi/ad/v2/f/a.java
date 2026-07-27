package com.beizi.ad.v2.f;

import android.content.Context;
import com.beizi.ad.j;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.beizi.ad.v2.a.a {
    public a(Context context) {
        this.f7078a = new b(context);
    }

    public void a(com.beizi.ad.b bVar) {
        com.beizi.ad.v2.a.b bVar2 = this.f7078a;
        if (bVar2 == null) {
            return;
        }
        bVar2.b();
    }

    public void a(j jVar) {
        com.beizi.ad.v2.a.b bVar = this.f7078a;
        if (bVar != null && (bVar instanceof b)) {
            ((b) bVar).a(jVar);
        }
    }

    public void a(Context context) {
        com.beizi.ad.v2.a.b bVar = this.f7078a;
        if (bVar != null && (bVar instanceof b)) {
            ((b) bVar).a(context);
        }
    }
}
