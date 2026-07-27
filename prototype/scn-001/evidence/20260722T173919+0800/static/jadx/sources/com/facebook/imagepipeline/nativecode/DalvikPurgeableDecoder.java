package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.common.TooManyBitmapsException;
import defpackage.fk0;
import defpackage.gn;
import defpackage.go;
import defpackage.hn;
import defpackage.io0;
import defpackage.kz2;
import defpackage.sw2;
import defpackage.xj1;
import defpackage.yx;
import defpackage.zw3;
import java.util.Locale;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@fk0
public abstract class DalvikPurgeableDecoder implements sw2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final byte[] f9091b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gn f9092a = hn.a();

    static {
        xj1.a();
        f9091b = new byte[]{-1, -39};
    }

    protected DalvikPurgeableDecoder() {
    }

    public static BitmapFactory.Options e(int i, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i;
        options.inMutable = true;
        return options;
    }

    @fk0
    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // defpackage.sw2
    public yx<Bitmap> a(io0 io0Var, Bitmap.Config config, @Nullable Rect rect, int i, boolean z) {
        BitmapFactory.Options optionsE = e(io0Var.J(), config);
        yx<PooledByteBuffer> yxVarW = io0Var.w();
        kz2.g(yxVarW);
        try {
            return f(d(yxVarW, i, optionsE));
        } finally {
            yx.w(yxVarW);
        }
    }

    @Override // defpackage.sw2
    public yx<Bitmap> b(io0 io0Var, Bitmap.Config config, @Nullable Rect rect, boolean z) {
        BitmapFactory.Options optionsE = e(io0Var.J(), config);
        yx<PooledByteBuffer> yxVarW = io0Var.w();
        kz2.g(yxVarW);
        try {
            return f(c(yxVarW, optionsE));
        } finally {
            yx.w(yxVarW);
        }
    }

    protected abstract Bitmap c(yx<PooledByteBuffer> yxVar, BitmapFactory.Options options);

    protected abstract Bitmap d(yx<PooledByteBuffer> yxVar, int i, BitmapFactory.Options options);

    public yx<Bitmap> f(Bitmap bitmap) {
        kz2.g(bitmap);
        try {
            nativePinBitmap(bitmap);
            if (this.f9092a.g(bitmap)) {
                return yx.I(bitmap, this.f9092a.e());
            }
            int iE = go.e(bitmap);
            bitmap.recycle();
            throw new TooManyBitmapsException(String.format(Locale.US, "Attempted to pin a bitmap of size %d bytes. The current pool count is %d, the current pool size is %d bytes. The current pool max count is %d, the current pool max size is %d bytes.", Integer.valueOf(iE), Integer.valueOf(this.f9092a.b()), Long.valueOf(this.f9092a.f()), Integer.valueOf(this.f9092a.c()), Integer.valueOf(this.f9092a.d())));
        } catch (Exception e) {
            bitmap.recycle();
            throw zw3.a(e);
        }
    }
}
