package com.bytedance.sdk.component.m.r;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements g {
    private byte[] j;
    private com.bytedance.sdk.component.m.m xt;

    public xt(byte[] bArr, com.bytedance.sdk.component.m.m mVar) {
        this.j = bArr;
        this.xt = mVar;
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "image_type";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
        g upVar;
        int iJy = cwVar.jy();
        cwVar.j(this.j.length);
        if (iJy == 2) {
            upVar = com.bytedance.sdk.component.m.cw.cw.j.j(this.j) ? new up(this.j, this.xt) : this.xt == null ? new qv() : new tl(1001, "not image format", null);
        } else if (iJy != 3) {
            boolean zXt = com.bytedance.sdk.component.m.cw.cw.j.xt(this.j);
            if (zXt) {
                byte[] bArr = this.j;
                upVar = new jy(bArr, bArr, this.xt, zXt);
            } else if (com.bytedance.sdk.component.m.cw.cw.j.j(this.j)) {
                upVar = new up(this.j, this.xt);
            } else {
                byte[] bArr2 = this.j;
                upVar = new jy(bArr2, bArr2, this.xt, zXt);
            }
        } else {
            byte[] bArr3 = this.j;
            upVar = new jy(bArr3, bArr3, this.xt, com.bytedance.sdk.component.m.cw.cw.j.xt(bArr3));
        }
        cwVar.j(upVar);
    }
}
