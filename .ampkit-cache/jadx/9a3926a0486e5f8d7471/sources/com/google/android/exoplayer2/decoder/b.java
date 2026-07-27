package com.google.android.exoplayer2.decoder;

import android.media.MediaCodec;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f3704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f3705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f3707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f3712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C0038b f3713j;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.decoder.b$b, reason: collision with other inner class name */
    private static final class C0038b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f3714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f3715b;

        private C0038b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f3714a = cryptoInfo;
            f.a();
            this.f3715b = e.a(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i6, int i7) {
            this.f3715b.set(i6, i7);
            this.f3714a.setPattern(this.f3715b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f3712i = cryptoInfo;
        this.f3713j = s0.f4801a >= 24 ? new C0038b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo a() {
        return this.f3712i;
    }

    public void b(int i6) {
        if (i6 == 0) {
            return;
        }
        if (this.f3707d == null) {
            int[] iArr = new int[1];
            this.f3707d = iArr;
            this.f3712i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f3707d;
        iArr2[0] = iArr2[0] + i6;
    }

    public void c(int i6, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i7, int i8, int i9) {
        this.f3709f = i6;
        this.f3707d = iArr;
        this.f3708e = iArr2;
        this.f3705b = bArr;
        this.f3704a = bArr2;
        this.f3706c = i7;
        this.f3710g = i8;
        this.f3711h = i9;
        MediaCodec.CryptoInfo cryptoInfo = this.f3712i;
        cryptoInfo.numSubSamples = i6;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i7;
        if (s0.f4801a >= 24) {
            ((C0038b) com.google.android.exoplayer2.util.a.e(this.f3713j)).b(i8, i9);
        }
    }
}
