package cn.sharesdk.framework.utils.QRCodeUtil;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f2845a = new g(TTAdConstant.INIT_FAILED_CREATE_INITIALIZER_FAILED, 4096, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f2846b = new g(1033, 1024, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f2847c;
    public static final g d;
    public static final g e;
    public static final g f;
    public static final g g;
    public static final g h;
    private final int[] i;
    private final int[] j;
    private final h k;
    private final h l;
    private final int m;
    private final int n;
    private final int o;

    static {
        g gVar = new g(67, 64, 1);
        f2847c = gVar;
        d = new g(19, 16, 1);
        e = new g(MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 256, 0);
        g gVar2 = new g(301, 256, 1);
        f = gVar2;
        g = gVar2;
        h = gVar;
    }

    public g(int i, int i2, int i3) {
        this.n = i;
        this.m = i2;
        this.o = i3;
        this.i = new int[i2];
        this.j = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.i[i5] = i4;
            i4 *= 2;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.j[this.i[i6]] = i6;
        }
        this.k = new h(this, new int[]{0});
        this.l = new h(this, new int[]{1});
    }

    static int b(int i, int i2) {
        return i ^ i2;
    }

    h a() {
        return this.k;
    }

    int b(int i) {
        if (i != 0) {
            return this.j[i];
        }
        throw new IllegalArgumentException();
    }

    int c(int i) {
        if (i != 0) {
            return this.i[(this.m - this.j[i]) - 1];
        }
        throw new ArithmeticException();
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.n) + ',' + this.m + ')';
    }

    h a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.k;
        }
        int[] iArr = new int[i + 1];
        iArr[0] = i2;
        return new h(this, iArr);
    }

    public int b() {
        return this.o;
    }

    int c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.i;
        int[] iArr2 = this.j;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.m - 1)];
    }

    int a(int i) {
        return this.i[i];
    }
}
