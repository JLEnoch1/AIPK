package com.bytedance.sdk.component.m.r;

/* JADX INFO: loaded from: classes2.dex */
public class qv extends j {
    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "net_request";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(final com.bytedance.sdk.component.m.cw.cw cwVar) {
        final com.bytedance.sdk.component.m.cw.m mVarKt = cwVar.kt();
        com.bytedance.sdk.component.m.r rVarR = mVarKt.r();
        cwVar.j(false);
        try {
            com.bytedance.sdk.component.m.m mVarCall = rVarR.call(new com.bytedance.sdk.component.m.xt.cw(cwVar.xt(), cwVar.ws(), cwVar.az(), cwVar.v()));
            int iXt = mVarCall.xt();
            cwVar.j(mVarCall.j());
            if (mVarCall.xt() != 200) {
                mVarKt.tl();
                String.valueOf(mVarCall);
                Object objCw = mVarCall.cw();
                j(iXt, mVarCall.r(), objCw instanceof Throwable ? (Throwable) objCw : null, cwVar);
                return;
            }
            final byte[] bArr = (byte[]) mVarCall.cw();
            cwVar.j(new xt(bArr, mVarCall));
            final String strM = cwVar.m();
            final com.bytedance.sdk.component.m.xt xtVarTj = cwVar.tj();
            if (xtVarTj.ae()) {
                mVarKt.xt(cwVar.tj()).j(strM, bArr);
            }
            mVarKt.m().submit(new Runnable() { // from class: com.bytedance.sdk.component.m.r.qv.1
                @Override // java.lang.Runnable
                public void run() {
                    if (xtVarTj.r()) {
                        mVarKt.cw(cwVar.tj()).j(strM, bArr);
                    }
                }
            });
        } catch (Throwable th) {
            j(1004, "net request failed!", th, cwVar);
        }
    }

    private void j(int i, String str, Throwable th, com.bytedance.sdk.component.m.cw.cw cwVar) {
        cwVar.j(new tl(i, str, th));
    }
}
