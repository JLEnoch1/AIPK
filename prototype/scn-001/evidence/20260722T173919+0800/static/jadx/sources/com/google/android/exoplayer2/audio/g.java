package com.google.android.exoplayer2.audio;

import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.map.NodeType;
import com.bykv.vk.component.ttvideo.player.C;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.common.primitives.Ints;
import defpackage.p54;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
public class g implements DefaultAudioSink.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f9321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f9322c;
    protected final int d;
    protected final int e;
    protected final int f;
    public final int g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9323a = 250000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9324b = 750000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9325c = 4;
        private int d = 250000;
        private int e = 50000000;
        private int f = 2;

        public g g() {
            return new g(this);
        }
    }

    protected g(a aVar) {
        this.f9321b = aVar.f9323a;
        this.f9322c = aVar.f9324b;
        this.d = aVar.f9325c;
        this.e = aVar.d;
        this.f = aVar.e;
        this.g = aVar.f;
    }

    protected static int b(int i, int i2, int i3) {
        return Ints.d(((((long) i) * ((long) i2)) * ((long) i3)) / C.MICROS_PER_SECOND);
    }

    protected static int d(int i) {
        switch (i) {
            case 5:
                return MediationConstant.ErrorCode.ADN_INIT_FAIL;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return ComplexPt.TEN_THOUSAND;
            case 11:
                return 16000;
            case 12:
                return NodeType.E_PARTICLE;
            case 13:
            case 19:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
            case 20:
                return 63750;
        }
    }

    @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.e
    public int a(int i, int i2, int i3, int i4, int i5, int i6, double d) {
        return (((Math.max(i, (int) (((double) c(i, i2, i3, i4, i5, i6)) * d)) + i4) - 1) / i4) * i4;
    }

    protected int c(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 == 0) {
            return g(i, i5, i4);
        }
        if (i3 == 1) {
            return e(i2);
        }
        if (i3 == 2) {
            return f(i2, i6);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i) {
        return Ints.d((((long) this.f) * ((long) d(i))) / C.MICROS_PER_SECOND);
    }

    protected int f(int i, int i2) {
        int i3 = this.e;
        if (i == 5) {
            i3 *= this.g;
        }
        return Ints.d((((long) i3) * ((long) (i2 != -1 ? com.google.common.math.c.c(i2, 8, RoundingMode.CEILING) : d(i)))) / C.MICROS_PER_SECOND);
    }

    protected int g(int i, int i2, int i3) {
        return p54.q(i * this.d, b(this.f9321b, i2, i3), b(this.f9322c, i2, i3));
    }
}
