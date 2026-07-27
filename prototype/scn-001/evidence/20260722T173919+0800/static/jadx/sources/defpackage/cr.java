package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import defpackage.da1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class cr implements j73<ByteBuffer, GifDrawable> {
    private static final a f = new a();
    private static final b g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f19912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f19913c;
    private final a d;
    private final ca1 e;

    @VisibleForTesting
    static class a {
        a() {
        }

        da1 a(da1.a aVar, ka1 ka1Var, ByteBuffer byteBuffer, int i) {
            return new bp3(aVar, ka1Var, byteBuffer, i);
        }
    }

    @VisibleForTesting
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<la1> f19914a = o54.f(0);

        b() {
        }

        synchronized la1 a(ByteBuffer byteBuffer) {
            la1 la1VarPoll;
            la1VarPoll = this.f19914a.poll();
            if (la1VarPoll == null) {
                la1VarPoll = new la1();
            }
            return la1VarPoll.p(byteBuffer);
        }

        synchronized void b(la1 la1Var) {
            la1Var.a();
            this.f19914a.offer(la1Var);
        }
    }

    public cr(Context context, List<ImageHeaderParser> list, zn znVar, ef efVar) {
        this(context, list, znVar, efVar, g, f);
    }

    @Nullable
    private ga1 c(ByteBuffer byteBuffer, int i, int i2, la1 la1Var, po2 po2Var) {
        long jB = nz1.b();
        try {
            ka1 ka1VarC = la1Var.c();
            if (ka1VarC.b() > 0 && ka1VarC.c() == 0) {
                Bitmap.Config config = po2Var.c(ma1.f24141a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                da1 da1VarA = this.d.a(this.e, ka1VarC, byteBuffer, e(ka1VarC, i, i2));
                da1VarA.d(config);
                da1VarA.b();
                Bitmap bitmapA = da1VarA.a();
                if (bitmapA == null) {
                    return null;
                }
                ga1 ga1Var = new ga1(new GifDrawable(this.f19911a, da1VarA, p34.c(), i, i2, bitmapA));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + nz1.a(jB));
                }
                return ga1Var;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + nz1.a(jB));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + nz1.a(jB));
            }
        }
    }

    private static int e(ka1 ka1Var, int i, int i2) {
        int iMin = Math.min(ka1Var.a() / i2, ka1Var.d() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + ka1Var.d() + "x" + ka1Var.a() + "]");
        }
        return iMax;
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ga1 b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull po2 po2Var) {
        la1 la1VarA = this.f19913c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, la1VarA, po2Var);
        } finally {
            this.f19913c.b(la1VarA);
        }
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull po2 po2Var) throws IOException {
        return !((Boolean) po2Var.c(ma1.f24142b)).booleanValue() && com.bumptech.glide.load.a.getType(this.f19912b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    @VisibleForTesting
    cr(Context context, List<ImageHeaderParser> list, zn znVar, ef efVar, b bVar, a aVar) {
        this.f19911a = context.getApplicationContext();
        this.f19912b = list;
        this.d = aVar;
        this.e = new ca1(znVar, efVar);
        this.f19913c = bVar;
    }
}
