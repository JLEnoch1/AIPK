package com.google.zxing.datamatrix.decoder;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.zxing.FormatException;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final d[] h = a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11824c;
    private final int d;
    private final int e;
    private final c f;
    private final int g;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11826b;

        int a() {
            return this.f11825a;
        }

        int b() {
            return this.f11826b;
        }

        private b(int i, int i2) {
            this.f11825a = i;
            this.f11826b = i2;
        }
    }

    private d(int i, int i2, int i3, int i4, int i5, c cVar) {
        this.f11822a = i;
        this.f11823b = i2;
        this.f11824c = i3;
        this.d = i4;
        this.e = i5;
        this.f = cVar;
        int iB = cVar.b();
        int iA = 0;
        for (b bVar : cVar.a()) {
            iA += bVar.a() * (bVar.b() + iB);
        }
        this.g = iA;
    }

    private static d[] a() {
        int i = 8;
        int i2 = 1;
        int i3 = 5;
        d dVar = new d(3, 14, 14, 12, 12, new c(10, new b(i2, i)));
        int i4 = 2;
        int i5 = 12;
        int i6 = 18;
        d dVar2 = new d(7, 22, 22, 20, 20, new c(20, new b(i2, 30)));
        int i7 = 6;
        int i8 = 36;
        int i9 = 62;
        int i10 = 56;
        int i11 = 68;
        b bVar = new b(i2, 5);
        b bVar2 = new b(i2, 10);
        b bVar3 = new b(i2, 16);
        return new d[]{new d(1, 10, 10, 8, 8, new c(i3, new b(i2, 3))), new d(2, 12, 12, 10, 10, new c(7, new b(i2, i3))), dVar, new d(4, 16, 16, 14, 14, new c(i5, new b(i2, i5))), new d(5, 18, 18, 16, 16, new c(14, new b(i2, i6))), new d(6, 20, 20, 18, 18, new c(i6, new b(i2, 22))), dVar2, new d(8, 24, 24, 22, 22, new c(24, new b(i2, i8))), new d(9, 26, 26, 24, 24, new c(28, new b(i2, 44))), new d(10, 32, 32, 14, 14, new c(i8, new b(i2, i9))), new d(11, 36, 36, 16, 16, new c(42, new b(i2, 86))), new d(12, 40, 40, 18, 18, new c(48, new b(i2, 114))), new d(13, 44, 44, 20, 20, new c(i10, new b(i2, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE))), new d(14, 48, 48, 22, 22, new c(i11, new b(i2, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE))), new d(15, 52, 52, 24, 24, new c(42, new b(i4, 102))), new d(16, 64, 64, 14, 14, new c(i10, new b(i4, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID))), new d(17, 72, 72, 16, 16, new c(i8, new b(4, 92))), new d(18, 80, 80, 18, 18, new c(48, new b(4, 114))), new d(19, 88, 88, 20, 20, new c(i10, new b(4, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE))), new d(20, 96, 96, 22, 22, new c(i11, new b(4, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE))), new d(21, 104, 104, 24, 24, new c(i10, new b(i7, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH))), new d(22, 120, 120, 18, 18, new c(i11, new b(i7, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_PLAY_SPEED))), new d(23, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, 20, 20, new c(i9, new b(i, 163))), new d(24, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE, 22, 22, new c(i9, new b(i, 156), new b(i4, 155))), new d(25, 8, 18, 6, 16, new c(7, bVar)), new d(26, 8, 32, 6, 14, new c(11, bVar2)), new d(27, 12, 26, 10, 24, new c(14, bVar3)), new d(28, 12, 36, 10, 16, new c(i6, new b(i2, 22))), new d(29, 16, 36, 14, 16, new c(24, new b(i2, 32))), new d(30, 16, 48, 14, 22, new c(28, new b(i2, 49)))};
    }

    public static d h(int i, int i2) throws FormatException {
        if ((i & 1) != 0 || (i2 & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        for (d dVar : h) {
            if (dVar.f11823b == i && dVar.f11824c == i2) {
                return dVar;
            }
        }
        throw FormatException.getFormatInstance();
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.d;
    }

    c d() {
        return this.f;
    }

    public int e() {
        return this.f11824c;
    }

    public int f() {
        return this.f11823b;
    }

    public int g() {
        return this.g;
    }

    public int i() {
        return this.f11822a;
    }

    public String toString() {
        return String.valueOf(this.f11822a);
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b[] f11828b;

        b[] a() {
            return this.f11828b;
        }

        int b() {
            return this.f11827a;
        }

        private c(int i, b bVar) {
            this.f11827a = i;
            this.f11828b = new b[]{bVar};
        }

        private c(int i, b bVar, b bVar2) {
            this.f11827a = i;
            this.f11828b = new b[]{bVar, bVar2};
        }
    }
}
