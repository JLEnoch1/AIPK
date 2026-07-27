package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.ByteBuffer;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public class kl1 implements p02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private volatile Bitmap f23398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private volatile ByteBuffer f23399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23400c;
    private final int d;
    private final int e;
    private final int f;

    @Nullable
    private final Matrix g;

    private kl1(@NonNull Bitmap bitmap, int i) {
        this.f23398a = (Bitmap) mz2.k(bitmap);
        this.f23400c = bitmap.getWidth();
        this.d = bitmap.getHeight();
        l(i);
        this.e = i;
        this.f = -1;
        this.g = null;
    }

    @NonNull
    public static kl1 a(@NonNull byte[] bArr, int i, int i2, int i3, int i4) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        kl1 kl1Var = new kl1(ByteBuffer.wrap((byte[]) mz2.k(bArr)), i, i2, i3, i4);
        m(i4, 2, jElapsedRealtime, i2, i, bArr.length, i3);
        return kl1Var;
    }

    @NonNull
    public static kl1 b(@NonNull Context context, @NonNull Uri uri) throws IOException {
        mz2.l(context, "Please provide a valid Context");
        mz2.l(uri, "Please provide a valid imageUri");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmapE = gk1.b().e(context.getContentResolver(), uri);
        kl1 kl1Var = new kl1(bitmapE, 0);
        m(-1, 4, jElapsedRealtime, bitmapE.getHeight(), bitmapE.getWidth(), bitmapE.getAllocationByteCount(), 0);
        return kl1Var;
    }

    private static int l(int i) {
        boolean z = true;
        if (i != 0 && i != 90 && i != 180) {
            if (i == 270) {
                i = 270;
            } else {
                z = false;
            }
        }
        mz2.b(z, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i;
    }

    private static void m(int i, int i2, long j, int i3, int i4, int i5, int i6) {
        bj6.a(xi6.b("vision-common"), i, i2, j, i3, i4, i5, i6);
    }

    @Nullable
    public Bitmap c() {
        return this.f23398a;
    }

    @Nullable
    public ByteBuffer d() {
        return this.f23399b;
    }

    @Nullable
    public Matrix e() {
        return this.g;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.d;
    }

    @Nullable
    public Image h() {
        return null;
    }

    @Nullable
    public Image.Plane[] i() {
        return null;
    }

    public int j() {
        return this.e;
    }

    public int k() {
        return this.f23400c;
    }

    private kl1(@NonNull ByteBuffer byteBuffer, int i, int i2, int i3, int i4) {
        boolean z;
        if (i4 == 842094169) {
            z = true;
        } else if (i4 == 17) {
            i4 = 17;
            z = true;
        } else {
            z = false;
        }
        mz2.a(z);
        this.f23399b = (ByteBuffer) mz2.k(byteBuffer);
        mz2.b(byteBuffer.limit() > i * i2, "Image dimension, ByteBuffer size and format don't match. Please check if the ByteBuffer is in the decalred format.");
        byteBuffer.rewind();
        this.f23400c = i;
        this.d = i2;
        l(i3);
        this.e = i3;
        this.f = i4;
        this.g = null;
    }
}
