package cn.sharesdk.framework.utils.QRCodeUtil;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.sharesdk.framework.Service;
import cn.sharesdk.framework.utils.SSDKLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class QRCodeService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static QRCodeListener f2810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f2811b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f2812c;

    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<j> f2814a;

        public a(j jVar) {
            super(Looper.getMainLooper());
            this.f2814a = new WeakReference<>(jVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                Bitmap bitmapA = this.f2814a.get().a();
                if (bitmapA != null) {
                    QRCodeService.f2810a.onSuccess(bitmapA);
                } else {
                    QRCodeService.f2810a.onError(new Exception("bitmap gernerate error!!!"));
                }
            }
        }
    }

    public Bitmap generate() throws Throwable {
        b();
        return this.f2811b.b();
    }

    public void generateAsync(QRCodeListener qRCodeListener) {
        f2810a = qRCodeListener;
        generateAsync();
    }

    @Override // cn.sharesdk.framework.Service
    protected int getServiceVersionInt() {
        return 1;
    }

    @Override // cn.sharesdk.framework.Service
    public String getServiceVersionName() {
        return "QRCodeService";
    }

    @Override // cn.sharesdk.framework.Service
    public void onBind() {
        b();
    }

    public void setBackground(int i) {
        b();
        this.f2811b.a(i);
    }

    public void setBackgroundBitmap(Bitmap bitmap) {
        b();
        this.f2811b.a(bitmap, false);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        b();
        this.f2811b.a(drawable, false);
    }

    public void setBackgroundPath(String str) {
        b();
        this.f2811b.a(str, false);
    }

    public void setBackgroundUrl(String str) {
        b();
        this.f2811b.b(str, false);
    }

    public void setCodeColor(int i) {
        b();
        this.f2811b.c(i);
    }

    public void setContent(String str) {
        b();
        this.f2811b.b(str);
    }

    public void setListener(QRCodeListener qRCodeListener) {
        f2810a = qRCodeListener;
    }

    public void setLogo(int i) {
        b();
        this.f2811b.b(i);
    }

    public void setLogoBitmap(Bitmap bitmap) {
        b();
        this.f2811b.b(bitmap, false);
    }

    public void setLogoDrawable(Drawable drawable) {
        b();
        this.f2811b.b(drawable, false);
    }

    public void setLogoPath(String str) {
        b();
        this.f2811b.c(str, false);
    }

    public void setLogoUrl(String str) {
        b();
        this.f2811b.d(str, false);
    }

    public void setPoints(int i, int i2, int i3, int i4) {
        b();
        this.f2811b.a(i, i2, i3, i4);
    }

    public void setSize(int i, int i2) {
        b();
        this.f2811b.a(i, i2);
    }

    public void setUrl(String str) {
        b();
        this.f2811b.a(str);
    }

    private void b() {
        if (this.f2811b == null) {
            this.f2811b = new j();
        }
        if (this.f2812c == null) {
            this.f2812c = new a(this.f2811b);
        }
    }

    public void generateAsync() {
        b();
        if (f2810a == null) {
            SSDKLog.b().d("listener can not be null when you generate bitmap in Async method", new Object[0]);
        } else {
            new Thread(new Runnable() { // from class: cn.sharesdk.framework.utils.QRCodeUtil.QRCodeService.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        QRCodeService.this.f2811b.b();
                        QRCodeService.this.f2812c.sendEmptyMessage(1);
                    } catch (Throwable th) {
                        QRCodeService.f2810a.onError(th);
                    }
                }
            }).start();
        }
    }

    public void setBackgroundBitmap(Bitmap bitmap, boolean z) {
        b();
        this.f2811b.a(bitmap, z);
    }

    public void setBackgroundDrawable(Drawable drawable, boolean z) {
        b();
        this.f2811b.a(drawable, z);
    }

    public void setBackgroundPath(String str, boolean z) {
        b();
        this.f2811b.a(str, z);
    }

    public void setBackgroundUrl(String str, boolean z) {
        b();
        this.f2811b.b(str, z);
    }

    public void setLogoBitmap(Bitmap bitmap, boolean z) {
        b();
        this.f2811b.b(bitmap, z);
    }

    public void setLogoDrawable(Drawable drawable, boolean z) {
        b();
        this.f2811b.b(drawable, z);
    }

    public void setLogoPath(String str, boolean z) {
        b();
        this.f2811b.c(str, z);
    }

    public void setLogoUrl(String str, boolean z) {
        b();
        this.f2811b.b(str, z);
    }
}
