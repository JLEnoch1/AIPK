package com.bytedance.adsdk.j.j.j;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.netease.nimlib.sdk.ResponseCode;
import com.umeng.analytics.pro.ei;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends tl<com.bytedance.adsdk.j.j.xt.j, com.bytedance.adsdk.j.j.xt.xt> {
    static final /* synthetic */ boolean m = true;
    byte[] cw;
    public final byte j;
    List<up> r;
    List<up> up;
    public final byte xt;
    private static final byte[] az = {-119, 80, 78, 71, ei.k, 10, 26, 10};
    private static final byte[] av = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    private static final ThreadLocal<CRC32> i = new ThreadLocal<>();

    public cw(com.bytedance.adsdk.j.j.xt.j jVar, m mVar) {
        super(jVar);
        this.r = new ArrayList();
        this.up = new ArrayList();
        this.j = mVar.ws;
        this.xt = mVar.jy;
        int i2 = mVar.qv * ResponseCode.RES_EXCEPTION;
        short s = mVar.vl;
        int i3 = i2 / (s == 0 ? (short) 100 : s);
        this.vl = i3;
        if (i3 < 10) {
            this.vl = 100;
        }
        this.tl = mVar.cw;
        this.g = mVar.tl;
        this.oq = mVar.g;
        this.qv = mVar.oq;
    }

    private CRC32 j() {
        ThreadLocal<CRC32> threadLocal = i;
        CRC32 crc32 = threadLocal.get();
        if (crc32 != null) {
            return crc32;
        }
        CRC32 crc322 = new CRC32();
        threadLocal.set(crc322);
        return crc322;
    }

    private int j(com.bytedance.adsdk.j.j.xt.xt xtVar) throws IOException {
        int i2;
        Iterator<up> it = this.up.iterator();
        int i3 = 33;
        while (it.hasNext()) {
            i3 += it.next().r + 12;
        }
        for (up upVar : this.r) {
            if (upVar instanceof oq) {
                i2 = upVar.r + 12;
            } else if (upVar instanceof ae) {
                i2 = upVar.r + 8;
            }
            i3 += i2;
        }
        int length = i3 + av.length;
        xtVar.cw(length);
        xtVar.j(az);
        xtVar.xt(13);
        int iJ = xtVar.j();
        xtVar.j(vl.j);
        xtVar.xt(this.tl);
        xtVar.xt(this.g);
        xtVar.j(this.cw);
        CRC32 crc32J = j();
        crc32J.reset();
        crc32J.update(xtVar.xt(), iJ, 17);
        xtVar.xt((int) crc32J.getValue());
        for (up upVar2 : this.up) {
            if (!(upVar2 instanceof qv)) {
                ((com.bytedance.adsdk.j.j.xt.j) this.ae).d_();
                ((com.bytedance.adsdk.j.j.xt.j) this.ae).j(upVar2.ae);
                ((com.bytedance.adsdk.j.j.xt.j) this.ae).j(xtVar.xt(), xtVar.j(), upVar2.r + 12);
                xtVar.r(upVar2.r + 12);
            }
        }
        for (up upVar3 : this.r) {
            if (upVar3 instanceof oq) {
                ((com.bytedance.adsdk.j.j.xt.j) this.ae).d_();
                ((com.bytedance.adsdk.j.j.xt.j) this.ae).j(upVar3.ae);
                ((com.bytedance.adsdk.j.j.xt.j) this.ae).j(xtVar.xt(), xtVar.j(), upVar3.r + 12);
                xtVar.r(upVar3.r + 12);
            } else if (upVar3 instanceof ae) {
                xtVar.xt(upVar3.r - 4);
                int iJ2 = xtVar.j();
                xtVar.j(oq.j);
                ((com.bytedance.adsdk.j.j.xt.j) this.ae).d_();
                ((com.bytedance.adsdk.j.j.xt.j) this.ae).j(upVar3.ae + 4 + 4 + 4);
                ((com.bytedance.adsdk.j.j.xt.j) this.ae).j(xtVar.xt(), xtVar.j(), upVar3.r - 4);
                xtVar.r(upVar3.r - 4);
                crc32J.reset();
                crc32J.update(xtVar.xt(), iJ2, upVar3.r);
                xtVar.xt((int) crc32J.getValue());
            }
        }
        xtVar.j(av);
        return length;
    }

    @Override // com.bytedance.adsdk.j.j.j.tl
    public Bitmap j(Canvas canvas, Paint paint, int i2, Bitmap bitmap, com.bytedance.adsdk.j.j.xt.xt xtVar) {
        Bitmap bitmapDecodeByteArray;
        try {
            int iJ = j(xtVar);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = i2;
            options.inMutable = true;
            options.inBitmap = bitmap;
            byte[] bArrXt = xtVar.xt();
            try {
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrXt, 0, iJ, options);
            } catch (IllegalArgumentException unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = false;
                options2.inSampleSize = i2;
                options2.inMutable = true;
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrXt, 0, iJ, options2);
            }
            if (!m && bitmapDecodeByteArray == null) {
                throw new AssertionError();
            }
            Rect rect = this.jy;
            rect.left = 0;
            rect.top = 0;
            rect.right = bitmapDecodeByteArray.getWidth();
            this.jy.bottom = bitmapDecodeByteArray.getHeight();
            Rect rect2 = this.ws;
            int i3 = this.oq;
            float f = i2;
            rect2.left = (int) (i3 / f);
            rect2.top = (int) (this.qv / f);
            rect2.right = (int) ((i3 / f) + bitmapDecodeByteArray.getWidth());
            this.ws.bottom = (int) ((this.qv / f) + bitmapDecodeByteArray.getHeight());
            canvas.drawBitmap(bitmapDecodeByteArray, this.jy, this.ws, paint);
            return bitmapDecodeByteArray;
        } catch (IOException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }
}
