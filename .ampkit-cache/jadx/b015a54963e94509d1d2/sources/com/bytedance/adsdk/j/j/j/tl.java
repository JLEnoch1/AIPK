package com.bytedance.adsdk.j.j.j;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.bytedance.adsdk.j.j.xt.ae;
import com.bytedance.adsdk.j.j.xt.m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tl<R extends com.bytedance.adsdk.j.j.xt.m, W extends com.bytedance.adsdk.j.j.xt.ae> {
    protected final R ae;
    public int g;
    public int oq;
    public int qv;
    public int tl;
    public int vl;
    protected final Rect jy = new Rect();
    protected final Rect ws = new Rect();

    public tl(R r) {
        this.ae = r;
    }

    public abstract Bitmap j(Canvas canvas, Paint paint, int i, Bitmap bitmap, W w);
}
