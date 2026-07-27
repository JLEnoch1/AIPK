package com.bytedance.sdk.component.adexpress.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.r.up;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.m;
import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class GifView extends ImageView {
    private boolean ae;
    private boolean az;
    private long cw;
    private float g;
    private int j;
    private volatile boolean jy;
    private boolean m;
    private float oq;
    private int qv;
    private int r;
    private float tl;
    private AnimatedImageDrawable up;
    private int vl;
    private boolean ws;
    private Movie xt;

    interface j {
        void j(Drawable drawable);
    }

    public GifView(Context context) {
        super(context);
        this.m = Build.VERSION.SDK_INT >= 28;
        this.ae = false;
        this.ws = true;
        this.az = true;
        j();
    }

    private void cw() {
        if (this.xt == null || this.m || !this.ws) {
            return;
        }
        postInvalidateOnAnimation();
    }

    private void r() {
        if (this.xt == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.cw == 0) {
            this.cw = jUptimeMillis;
        }
        int iDuration = this.xt.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (this.az || Math.abs(iDuration - this.r) >= 60) {
            this.r = (int) ((jUptimeMillis - this.cw) % ((long) iDuration));
        } else {
            this.r = iDuration;
            this.jy = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && (drawable instanceof AnimatedImageDrawable)) {
            AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) drawable;
            this.up = animatedImageDrawable;
            if (!this.jy) {
                animatedImageDrawable.start();
            }
            if (!this.az) {
                animatedImageDrawable.setRepeatCount(0);
            }
        }
        cw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImageDecoder.Source xt(byte[] bArr) {
        FileOutputStream fileOutputStream;
        try {
            File fileJ = j(getContext(), com.bytedance.sdk.component.adexpress.j.j.j.j().cw().vl() ? "GIF_AD_CACHE/" : "/GIF_CACHE/", "TT_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileJ);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(fileJ);
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return sourceCreateSource;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    vl.cw("GifView", "GifView  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                    }
                    return null;
                } catch (Throwable th2) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.close();
        } catch (Throwable unused3) {
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.xt == null || this.m) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (this.jy) {
                j(canvas);
                return;
            }
            r();
            j(canvas);
            cw();
        } catch (Throwable th) {
            vl.cw("GifView", "onDraw->Throwable->", th);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.xt != null && !this.m) {
            this.tl = (getWidth() - this.qv) / 2.0f;
            this.g = (getHeight() - this.vl) / 2.0f;
        }
        this.ws = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (this.m || (movie = this.xt) == null) {
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.xt.height();
        float fMax = 1.0f / Math.max((View.MeasureSpec.getMode(i) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(i))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(i2) == 0 || iHeight <= (size = View.MeasureSpec.getSize(i2))) ? 1.0f : iHeight / size);
        this.oq = fMax;
        int i3 = (int) (iWidth * fMax);
        this.qv = i3;
        int i4 = (int) (iHeight * fMax);
        this.vl = i4;
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.xt != null) {
            this.ws = i == 1;
            cw();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (this.xt != null) {
            this.ws = i == 0;
            cw();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.xt != null) {
            this.ws = i == 0;
            cw();
        }
    }

    public void setRepeatConfig(boolean z) {
        AnimatedImageDrawable animatedImageDrawable;
        this.az = z;
        if (z) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.up) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception e) {
            vl.cw("GifView", "setRepeatConfig error", e);
        }
    }

    void j() {
        if (this.m) {
            return;
        }
        setLayerType(1, null);
    }

    public void j(int i, boolean z) {
        this.jy = z;
        this.j = i;
        if (i == -1) {
            return;
        }
        if (!this.m) {
            this.xt = j(i);
        } else {
            j(i, new j() { // from class: com.bytedance.sdk.component.adexpress.widget.GifView.1
                @Override // com.bytedance.sdk.component.adexpress.widget.GifView.j
                public void j(final Drawable drawable) {
                    GifView.this.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.GifView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GifView.this.setDrawable(drawable);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImageDecoder.Source xt(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return ImageDecoder.createSource(kt.j(getContext()), i);
        }
        return null;
    }

    public void j(byte[] bArr, boolean z) {
        this.jy = z;
        if (bArr == null) {
            return;
        }
        if (!this.m) {
            this.xt = j(bArr);
        } else {
            j(bArr, new j() { // from class: com.bytedance.sdk.component.adexpress.widget.GifView.2
                @Override // com.bytedance.sdk.component.adexpress.widget.GifView.j
                public void j(final Drawable drawable) {
                    GifView.this.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.GifView.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GifView.this.setDrawable(drawable);
                        }
                    });
                }
            });
        }
    }

    public void xt() {
        if (this.xt == null || !this.jy) {
            return;
        }
        this.jy = false;
        if (!this.m) {
            this.cw = SystemClock.uptimeMillis() - ((long) this.r);
            invalidate();
            return;
        }
        AnimatedImageDrawable animatedImageDrawable = this.up;
        if (animatedImageDrawable == null || animatedImageDrawable.isRunning()) {
            return;
        }
        this.up.start();
    }

    private Movie j(int i) {
        try {
            return Movie.decodeStream(kt.j(getContext()).openRawResource(i));
        } catch (Throwable unused) {
            return null;
        }
    }

    private Movie j(byte[] bArr) {
        try {
            return Movie.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void j(final int i, final j jVar) {
        if (i == -1) {
            return;
        }
        up.j(new g("createGifApi28WithByteArrayBySafely") { // from class: com.bytedance.sdk.component.adexpress.widget.GifView.3
            @Override // java.lang.Runnable
            public void run() {
                j jVar2 = jVar;
                if (jVar2 != null) {
                    GifView gifView = GifView.this;
                    jVar2.j(gifView.j(gifView.xt(i)));
                }
            }
        }, 5);
    }

    private void j(final byte[] bArr, final j jVar) {
        if (bArr == null) {
            return;
        }
        up.j(new g("createGifApi28WithByteArrayBySafely") { // from class: com.bytedance.sdk.component.adexpress.widget.GifView.4
            @Override // java.lang.Runnable
            public void run() {
                j jVar2 = jVar;
                if (jVar2 != null) {
                    GifView gifView = GifView.this;
                    jVar2.j(gifView.j(gifView.xt(bArr)));
                }
            }
        }, 5);
    }

    public static File j(Context context, String str, String str2) {
        int iQv = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().qv();
        boolean zVl = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().vl();
        if (iQv == 1) {
            vl.r("splashLoadAd", "视频存储使用内部存储");
            return m.xt(context, zVl, str, str2);
        }
        vl.r("splashLoadAd", "视频存储使用外存储");
        return m.j(context, zVl, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable j(ImageDecoder.Source source) {
        try {
            if (Build.VERSION.SDK_INT < 28) {
                return null;
            }
            return ImageDecoder.decodeDrawable(source);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void j(Canvas canvas) {
        Movie movie = this.xt;
        if (movie == null) {
            return;
        }
        movie.setTime(this.r);
        float f = this.oq;
        if (f == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.xt.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f, f);
            Movie movie2 = this.xt;
            float f2 = this.tl;
            float f3 = this.oq;
            movie2.draw(canvas, f2 / f3, this.g / f3);
        }
        canvas.restore();
    }
}
