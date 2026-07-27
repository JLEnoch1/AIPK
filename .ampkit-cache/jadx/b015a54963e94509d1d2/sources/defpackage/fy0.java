package defpackage;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.v0;
import com.uc.crashsdk.export.LogType;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class fy0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21397c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;

    @Nullable
    public final a k;

    @Nullable
    private final Metadata l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f21398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f21399b;

        public a(long[] jArr, long[] jArr2) {
            this.f21398a = jArr;
            this.f21399b = jArr2;
        }
    }

    public fy0(byte[] bArr, int i) {
        bq2 bq2Var = new bq2(bArr);
        bq2Var.p(i * 8);
        this.f21395a = bq2Var.h(16);
        this.f21396b = bq2Var.h(16);
        this.f21397c = bq2Var.h(24);
        this.d = bq2Var.h(24);
        int iH = bq2Var.h(20);
        this.e = iH;
        this.f = j(iH);
        this.g = bq2Var.h(3) + 1;
        int iH2 = bq2Var.h(5) + 1;
        this.h = iH2;
        this.i = e(iH2);
        this.j = bq2Var.j(36);
        this.k = null;
        this.l = null;
    }

    private static int e(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int j(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case LogType.UNEXP_KNOWN_REASON /* 32000 */:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public fy0 a(List<PictureFrame> list) {
        return new fy0(this.f21395a, this.f21396b, this.f21397c, this.d, this.e, this.g, this.h, this.j, this.k, h(new Metadata(list)));
    }

    public fy0 b(@Nullable a aVar) {
        return new fy0(this.f21395a, this.f21396b, this.f21397c, this.d, this.e, this.g, this.h, this.j, aVar, this.l);
    }

    public fy0 c(List<String> list) {
        return new fy0(this.f21395a, this.f21396b, this.f21397c, this.d, this.e, this.g, this.h, this.j, this.k, h(ya4.c(list)));
    }

    public long d() {
        long j;
        long j2;
        int i = this.d;
        if (i > 0) {
            j = (((long) i) + ((long) this.f21397c)) / 2;
            j2 = 1;
        } else {
            int i2 = this.f21395a;
            j = ((((i2 != this.f21396b || i2 <= 0) ? 4096L : i2) * ((long) this.g)) * ((long) this.h)) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    public long f() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * C.MICROS_PER_SECOND) / ((long) this.e);
    }

    public v0 g(byte[] bArr, @Nullable Metadata metadata) {
        bArr[4] = -128;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        return new v0.b().g0("audio/flac").Y(i).J(this.g).h0(this.e).V(Collections.singletonList(bArr)).Z(h(metadata)).G();
    }

    @Nullable
    public Metadata h(@Nullable Metadata metadata) {
        Metadata metadata2 = this.l;
        return metadata2 == null ? metadata : metadata2.b(metadata);
    }

    public long i(long j) {
        return p54.r((j * ((long) this.e)) / C.MICROS_PER_SECOND, 0L, this.j - 1);
    }

    private fy0(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, @Nullable a aVar, @Nullable Metadata metadata) {
        this.f21395a = i;
        this.f21396b = i2;
        this.f21397c = i3;
        this.d = i4;
        this.e = i5;
        this.f = j(i5);
        this.g = i6;
        this.h = i7;
        this.i = e(i7);
        this.j = j;
        this.k = aVar;
        this.l = metadata;
    }
}
