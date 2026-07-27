package com.bytedance.sdk.component.m.cw.j.xt;

import com.bytedance.sdk.component.m.mi;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements mi {
    private com.bytedance.sdk.component.m.cw.j.cw<String, byte[]> cw;
    private int j;
    private int xt;

    public cw(int i, int i2) {
        this.xt = i;
        this.j = i2;
        this.cw = new com.bytedance.sdk.component.m.cw.j.cw<String, byte[]>(i) { // from class: com.bytedance.sdk.component.m.cw.j.xt.cw.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.m.cw.j.cw
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public int xt(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.bytedance.sdk.component.m.j
    public boolean xt(String str) {
        return this.cw.j(str) != null;
    }

    @Override // com.bytedance.sdk.component.m.j
    public boolean j(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.cw.j(str, bArr);
        return true;
    }

    @Override // com.bytedance.sdk.component.m.j
    public byte[] j(String str) {
        return this.cw.j(str);
    }

    @Override // com.bytedance.sdk.component.m.j
    public void j(double d) {
        this.cw.j((int) (((double) this.xt) * d));
    }
}
