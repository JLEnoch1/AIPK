package com.bytedance.sdk.openadsdk.core.v.j;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.utils.r;
import com.bytedance.sdk.component.utils.vl;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private Bitmap cw;
    int j;
    private List<Object> r;
    private Map<String, String> up;
    private byte[] xt;

    public xt(byte[] bArr, int i) {
        this.cw = null;
        this.r = null;
        this.up = null;
        this.xt = bArr;
        this.j = i;
    }

    public byte[] cw() {
        try {
            if (this.xt == null) {
                this.xt = r.xt(this.cw);
            }
        } catch (OutOfMemoryError e) {
            vl.j(e);
        }
        return this.xt;
    }

    public Bitmap j() {
        return this.cw;
    }

    public boolean r() {
        if (this.cw != null) {
            return true;
        }
        byte[] bArr = this.xt;
        return bArr != null && bArr.length > 0;
    }

    public boolean up() {
        byte[] bArr = this.xt;
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }

    public int xt() {
        return this.j;
    }

    public xt(Bitmap bitmap, int i) {
        this.xt = null;
        this.r = null;
        this.up = null;
        this.cw = bitmap;
        this.j = i;
    }
}
