package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
class mx3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f24428a = mx3.class;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f24429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24431c;

        private b() {
        }
    }

    mx3() {
    }

    public static int a(int i) {
        if (i == 3) {
            return 180;
        }
        if (i != 6) {
            return i != 8 ? 0 : 270;
        }
        return 90;
    }

    private static int b(InputStream inputStream, int i, boolean z) throws IOException {
        if (i < 10 || zp3.a(inputStream, 2, z) != 3 || zp3.a(inputStream, 4, z) != 1) {
            return 0;
        }
        int iA = zp3.a(inputStream, 2, z);
        zp3.a(inputStream, 2, z);
        return iA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int c(java.io.InputStream r6, int r7, boolean r8, int r9) throws java.io.IOException {
        /*
            r0 = 14
            r1 = 0
            if (r7 >= r0) goto L6
            return r1
        L6:
            r0 = 2
            int r2 = defpackage.zp3.a(r6, r0, r8)
            int r7 = r7 + (-2)
        Ld:
            int r3 = r2 + (-1)
            if (r2 <= 0) goto L27
            r2 = 12
            if (r7 < r2) goto L27
            int r2 = defpackage.zp3.a(r6, r0, r8)
            int r7 = r7 + (-2)
            if (r2 != r9) goto L1e
            return r7
        L1e:
            r4 = 10
            r6.skip(r4)
            int r7 = r7 + (-10)
            r2 = r3
            goto Ld
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mx3.c(java.io.InputStream, int, boolean, int):int");
    }

    public static int d(InputStream inputStream, int i) throws IOException {
        b bVar = new b();
        int iE = e(inputStream, i, bVar);
        int i2 = bVar.f24431c - 8;
        if (iE == 0 || i2 > iE) {
            return 0;
        }
        inputStream.skip(i2);
        return b(inputStream, c(inputStream, iE - i2, bVar.f24429a, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME), bVar.f24429a);
    }

    private static int e(InputStream inputStream, int i, b bVar) throws IOException {
        if (i <= 8) {
            return 0;
        }
        int iA = zp3.a(inputStream, 4, false);
        bVar.f24430b = iA;
        int i2 = i - 4;
        if (iA != 1229531648 && iA != 1296891946) {
            su0.d(f24428a, "Invalid TIFF header");
            return 0;
        }
        boolean z = iA == 1229531648;
        bVar.f24429a = z;
        int iA2 = zp3.a(inputStream, 4, z);
        bVar.f24431c = iA2;
        int i3 = i2 - 4;
        if (iA2 >= 8 && iA2 - 8 <= i3) {
            return i3;
        }
        su0.d(f24428a, "Invalid offset");
        return 0;
    }
}
