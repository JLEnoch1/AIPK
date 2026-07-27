package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class jn3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g43 f23125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23127c;
    private Rect d;
    private int e = 1;
    private boolean f;

    public jn3(byte[] bArr, int i, int i2, int i3, int i4) {
        this.f23125a = new g43(bArr, i, i2);
        this.f23127c = i4;
        this.f23126b = i3;
        if (i * i2 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i + "x" + i2 + " > " + bArr.length);
    }

    public mw2 a() {
        g43 g43VarA = this.f23125a.h(this.f23127c).a(this.d, this.e);
        return new mw2(g43VarA.b(), g43VarA.d(), g43VarA.c(), 0, 0, g43VarA.d(), g43VarA.c(), false);
    }

    public Bitmap b(Rect rect, int i) {
        if (rect == null) {
            rect = new Rect(0, 0, this.f23125a.d(), this.f23125a.c());
        } else if (c()) {
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        }
        YuvImage yuvImage = new YuvImage(this.f23125a.b(), this.f23126b, this.f23125a.d(), this.f23125a.c(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        if (this.f23127c == 0) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(this.f23127c);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
    }

    public boolean c() {
        return this.f23127c % 180 != 0;
    }

    public void d(Rect rect) {
        this.d = rect;
    }

    public void e(boolean z) {
        this.f = z;
    }

    public q83 f(q83 q83Var) {
        float fC = (q83Var.c() * this.e) + this.d.left;
        float fD = (q83Var.d() * this.e) + this.d.top;
        if (this.f) {
            fC = this.f23125a.d() - fC;
        }
        return new q83(fC, fD);
    }
}
