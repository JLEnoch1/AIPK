package com.bytedance.adsdk.j.j;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.j.j.j.g;
import com.bytedance.sdk.component.utils.vl;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cw<Decoder extends g<?, ?>> extends Drawable implements g.j, xt {
    private static final String j = "cw";
    private Bitmap ae;
    private final Decoder cw;
    private final Runnable g;
    private final Set<Object> m;
    private boolean oq;
    private final Set<WeakReference<Drawable.Callback>> qv;
    private final DrawFilter r;
    private final Handler tl;
    private final Matrix up;
    private boolean vl;
    private final Paint xt;

    public cw(com.bytedance.adsdk.j.j.cw.xt xtVar) {
        Paint paint = new Paint();
        this.xt = paint;
        this.r = new PaintFlagsDrawFilter(0, 3);
        this.up = new Matrix();
        this.m = new HashSet();
        this.tl = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.adsdk.j.j.cw.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    Iterator it = new ArrayList(cw.this.m).iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                } else {
                    if (i != 2) {
                        return;
                    }
                    Iterator it2 = new ArrayList(cw.this.m).iterator();
                    while (it2.hasNext()) {
                        it2.next();
                    }
                }
            }
        };
        this.g = new Runnable() { // from class: com.bytedance.adsdk.j.j.cw.2
            @Override // java.lang.Runnable
            public void run() {
                cw.this.invalidateSelf();
            }
        };
        this.oq = true;
        this.qv = new HashSet();
        this.vl = false;
        paint.setAntiAlias(true);
        this.cw = (Decoder) xt(xtVar, this);
    }

    private void cw() {
        this.cw.j(this);
        if (this.oq) {
            this.cw.tl();
        } else {
            if (this.cw.oq()) {
                return;
            }
            this.cw.tl();
        }
    }

    private void r() {
        this.cw.xt(this);
        if (this.oq) {
            this.cw.g();
        } else {
            this.cw.up();
        }
    }

    private void up() {
        ArrayList arrayList = new ArrayList();
        Drawable.Callback callback = getCallback();
        boolean z = false;
        for (WeakReference weakReference : new HashSet(this.qv)) {
            Drawable.Callback callback2 = (Drawable.Callback) weakReference.get();
            if (callback2 == null) {
                arrayList.add(weakReference);
            } else if (callback2 == callback) {
                z = true;
            } else {
                callback2.invalidateDrawable(this);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.qv.remove((WeakReference) it.next());
        }
        if (z) {
            return;
        }
        this.qv.add(new WeakReference<>(callback));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.ae;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.r);
        canvas.drawBitmap(this.ae, this.up, this.xt);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return super.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.vl) {
            return -1;
        }
        try {
            return this.cw.m().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.vl) {
            return -1;
        }
        try {
            return this.cw.m().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        Iterator it = new HashSet(this.qv).iterator();
        while (it.hasNext()) {
            Drawable.Callback callback = (Drawable.Callback) ((WeakReference) it.next()).get();
            if (callback != null && callback != getCallback()) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.cw.oq();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.xt.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        boolean zXt = this.cw.xt(getBounds().width(), getBounds().height());
        this.up.setScale(((getBounds().width() * 1.0f) * this.cw.vl()) / this.cw.m().width(), ((getBounds().height() * 1.0f) * this.cw.vl()) / this.cw.m().height());
        if (zXt) {
            this.ae = Bitmap.createBitmap(this.cw.m().width() / this.cw.vl(), this.cw.m().height() / this.cw.vl(), Bitmap.Config.ARGB_4444);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.xt.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        up();
        if (this.oq) {
            if (z) {
                if (!isRunning()) {
                    cw();
                }
            } else if (isRunning()) {
                r();
            }
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.cw.oq()) {
            this.cw.g();
        }
        this.cw.qv();
        cw();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        r();
    }

    protected abstract Decoder xt(com.bytedance.adsdk.j.j.cw.xt xtVar, g.j jVar);

    @Override // com.bytedance.adsdk.j.j.j.g.j
    public void xt(ByteBuffer byteBuffer) {
        if (isRunning()) {
            Bitmap bitmap = this.ae;
            if (bitmap == null || bitmap.isRecycled()) {
                this.ae = Bitmap.createBitmap(this.cw.m().width() / this.cw.vl(), this.cw.m().height() / this.cw.vl(), Bitmap.Config.ARGB_4444);
            }
            byteBuffer.rewind();
            if (byteBuffer.remaining() < this.ae.getByteCount()) {
                vl.r(j, "onRender:Buffer not large enough for pixels");
            } else {
                this.ae.copyPixelsFromBuffer(byteBuffer);
                this.tl.post(this.g);
            }
        }
    }

    @Override // com.bytedance.adsdk.j.j.j.g.j
    public void j() {
        Message.obtain(this.tl, 1).sendToTarget();
    }

    @Override // com.bytedance.adsdk.j.j.j.g.j
    public void xt() {
        Message.obtain(this.tl, 2).sendToTarget();
    }
}
