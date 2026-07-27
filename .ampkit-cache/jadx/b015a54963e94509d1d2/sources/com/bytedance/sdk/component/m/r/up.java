package com.bytedance.sdk.component.m.r;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.m.ws;

/* JADX INFO: loaded from: classes2.dex */
public class up extends j {
    private byte[] j;
    private com.bytedance.sdk.component.m.m xt;

    public up(byte[] bArr, com.bytedance.sdk.component.m.m mVar) {
        this.j = bArr;
        this.xt = mVar;
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "decode";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
        com.bytedance.sdk.component.m.cw.m mVarKt = cwVar.kt();
        com.bytedance.sdk.component.m.cw.xt.j jVarJ = mVarKt.j(cwVar);
        try {
            ws wsVarV = cwVar.v();
            if (wsVarV != null) {
                wsVarV.j(10, null);
            }
            Bitmap bitmapJ = jVarJ.j(this.j);
            if (bitmapJ != null) {
                cwVar.j(new jy(bitmapJ, this.j, this.xt, false));
                mVarKt.j(cwVar.tj()).j(cwVar.ae(), bitmapJ);
            } else {
                j(1002, "decode failed bitmap null", null, cwVar);
            }
            if (wsVarV != null) {
                wsVarV.j(11, bitmapJ);
            }
        } catch (Throwable th) {
            j(1002, "decode failed:" + th.getMessage(), th, cwVar);
        }
    }

    private void j(int i, String str, Throwable th, com.bytedance.sdk.component.m.cw.cw cwVar) {
        if (this.xt == null) {
            cwVar.j(new qv());
        } else {
            cwVar.j(new tl(i, str, th));
        }
    }
}
