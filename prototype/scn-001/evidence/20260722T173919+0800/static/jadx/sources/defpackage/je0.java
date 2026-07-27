package defpackage;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import androidx.core.util.Pools;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
@TargetApi(21)
public abstract class je0 implements sw2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f23041c = je0.class;
    private static final byte[] d = {-1, -39};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yn f23042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Pools.SynchronizedPool<ByteBuffer> f23043b;

    public je0(yn ynVar, int i, Pools.SynchronizedPool synchronizedPool) {
        this.f23042a = ynVar;
        this.f23043b = synchronizedPool;
        for (int i2 = 0; i2 < i; i2++) {
            this.f23043b.release(ByteBuffer.allocate(16384));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e A[Catch: all -> 0x00a5, RuntimeException -> 0x00a7, IllegalArgumentException -> 0x00ae, TryCatch #7 {IllegalArgumentException -> 0x00ae, RuntimeException -> 0x00a7, blocks: (B:14:0x004a, B:20:0x0061, B:35:0x0085, B:27:0x0076, B:31:0x007e, B:32:0x0081), top: B:63:0x004a, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085 A[Catch: all -> 0x00a5, RuntimeException -> 0x00a7, IllegalArgumentException -> 0x00ae, TRY_LEAVE, TryCatch #7 {IllegalArgumentException -> 0x00ae, RuntimeException -> 0x00a7, blocks: (B:14:0x004a, B:20:0x0061, B:35:0x0085, B:27:0x0076, B:31:0x007e, B:32:0x0081), top: B:63:0x004a, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private defpackage.yx<android.graphics.Bitmap> c(java.io.InputStream r8, android.graphics.BitmapFactory.Options r9, @javax.annotation.Nullable android.graphics.Rect r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je0.c(java.io.InputStream, android.graphics.BitmapFactory$Options, android.graphics.Rect, boolean):yx");
    }

    private static BitmapFactory.Options e(io0 io0Var, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = io0Var.J();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(io0Var.getInputStream(), null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            throw new IllegalArgumentException();
        }
        options.inJustDecodeBounds = false;
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inMutable = true;
        return options;
    }

    @Override // defpackage.sw2
    public yx<Bitmap> a(io0 io0Var, Bitmap.Config config, @Nullable Rect rect, int i, boolean z) {
        boolean zP = io0Var.P(i);
        BitmapFactory.Options optionsE = e(io0Var, config);
        InputStream inputStream = io0Var.getInputStream();
        kz2.g(inputStream);
        if (io0Var.M() > i) {
            inputStream = new ru1(inputStream, i);
        }
        if (!zP) {
            inputStream = new hs3(inputStream, d);
        }
        boolean z2 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return c(inputStream, optionsE, rect, z);
        } catch (RuntimeException e) {
            if (z2) {
                return a(io0Var, Bitmap.Config.ARGB_8888, rect, i, z);
            }
            throw e;
        }
    }

    @Override // defpackage.sw2
    public yx<Bitmap> b(io0 io0Var, Bitmap.Config config, @Nullable Rect rect, boolean z) {
        BitmapFactory.Options optionsE = e(io0Var, config);
        boolean z2 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return c(io0Var.getInputStream(), optionsE, rect, z);
        } catch (RuntimeException e) {
            if (z2) {
                return b(io0Var, Bitmap.Config.ARGB_8888, rect, z);
            }
            throw e;
        }
    }

    public abstract int d(int i, int i2, BitmapFactory.Options options);
}
