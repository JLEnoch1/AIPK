package com.bytedance.sdk.component.m.cw.j.xt;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.m.w;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements w {
    private com.bytedance.sdk.component.m.cw.j.cw<String, Bitmap> cw;
    private int j;
    private int xt;

    public xt(int i, int i2) {
        this.xt = i;
        this.j = i2;
        this.cw = new com.bytedance.sdk.component.m.cw.j.cw<String, Bitmap>(i) { // from class: com.bytedance.sdk.component.m.cw.j.xt.xt.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.m.cw.j.cw
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public int xt(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return xt.j(bitmap);
            }
        };
    }

    @Override // com.bytedance.sdk.component.m.j
    public boolean xt(String str) {
        return this.cw.j(str) != null;
    }

    @Override // com.bytedance.sdk.component.m.j
    public boolean j(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.cw.j(str, bitmap);
        return true;
    }

    @Override // com.bytedance.sdk.component.m.j
    public Bitmap j(String str) {
        return this.cw.j(str);
    }

    @Override // com.bytedance.sdk.component.m.j
    public void j(double d) {
        this.cw.j((int) (((double) this.xt) * d));
    }

    public static int j(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
