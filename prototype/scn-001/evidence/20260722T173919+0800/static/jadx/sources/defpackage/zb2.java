package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public final class zb2 {
    public static final zb2 f = new zb2(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_STREAM_RECEIVED_WINDOW, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f28661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f28662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ac2 f28663c;
    private final ac2 d;
    private final int e;

    private zb2(int i, int i2) {
        this.e = i;
        this.f28661a = new int[i];
        this.f28662b = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f28661a[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f28662b[this.f28661a[i5]] = i5;
        }
        this.f28663c = new ac2(this, new int[]{0});
        this.d = new ac2(this, new int[]{1});
    }

    int a(int i, int i2) {
        return (i + i2) % this.e;
    }

    ac2 b(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f28663c;
        }
        int[] iArr = new int[i + 1];
        iArr[0] = i2;
        return new ac2(this, iArr);
    }

    int c(int i) {
        return this.f28661a[i];
    }

    ac2 d() {
        return this.d;
    }

    int e() {
        return this.e;
    }

    ac2 f() {
        return this.f28663c;
    }

    int g(int i) {
        if (i != 0) {
            return this.f28661a[(this.e - this.f28662b[i]) - 1];
        }
        throw new ArithmeticException();
    }

    int h(int i) {
        if (i != 0) {
            return this.f28662b[i];
        }
        throw new IllegalArgumentException();
    }

    int i(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f28661a;
        int[] iArr2 = this.f28662b;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.e - 1)];
    }

    int j(int i, int i2) {
        int i3 = this.e;
        return ((i + i3) - i2) % i3;
    }
}
