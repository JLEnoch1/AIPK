package com.bytedance.sdk.component.m.r;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.m.w;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class oq extends j {
    private Bitmap cw(com.bytedance.sdk.component.m.cw.cw cwVar) {
        return cwVar.kt().j(cwVar.tj()).j(cwVar.ae());
    }

    private Bitmap xt(com.bytedance.sdk.component.m.cw.cw cwVar) {
        Collection<w> collectionJ = cwVar.kt().j();
        Bitmap bitmapJ = null;
        if (collectionJ == null) {
            return null;
        }
        Iterator<w> it = collectionJ.iterator();
        while (it.hasNext() && (bitmapJ = it.next().j(cwVar.ae())) == null) {
        }
        return bitmapJ;
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "memory_cache";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
        int iJy = cwVar.jy();
        Bitmap bitmapXt = (iJy == 2 || iJy == 1) ? (cwVar.f() || cwVar.tj().m()) ? xt(cwVar) : cw(cwVar) : null;
        if (bitmapXt != null) {
            cwVar.j(new jy(bitmapXt, null, null, false));
        } else if (cwVar.tj().ae()) {
            cwVar.j(new vl());
        } else {
            cwVar.j(new m());
        }
    }
}
