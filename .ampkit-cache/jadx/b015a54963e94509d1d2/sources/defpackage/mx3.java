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
    */
    private static int c(InputStream inputStream, int i, boolean z, int i2) throws IOException {
        if (i < 14) {
            return 0;
        }
        int iA = zp3.a(inputStream, 2, z);
        int i3 = i - 2;
        while (true) {
            int i4 = iA - 1;
            if (iA <= 0 || i3 < 12) {
                break;
            }
            int i5 = i3 - 2;
            if (zp3.a(inputStream, 2, z) == i2) {
                return i5;
            }
            inputStream.skip(10L);
            i3 = i5 - 10;
            iA = i4;
        }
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
