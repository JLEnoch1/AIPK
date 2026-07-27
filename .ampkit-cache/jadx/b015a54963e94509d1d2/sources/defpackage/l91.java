package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes4.dex */
public final class l91 {
    public static final l91 h = new l91(TTAdConstant.INIT_FAILED_CREATE_INITIALIZER_FAILED, 4096, 1);
    public static final l91 i = new l91(1033, 1024, 1);
    public static final l91 j;
    public static final l91 k;
    public static final l91 l;
    public static final l91 m;
    public static final l91 n;
    public static final l91 o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f23850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f23851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m91 f23852c;
    private final m91 d;
    private final int e;
    private final int f;
    private final int g;

    static {
        l91 l91Var = new l91(67, 64, 1);
        j = l91Var;
        k = new l91(19, 16, 1);
        l = new l91(MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 256, 0);
        l91 l91Var2 = new l91(301, 256, 1);
        m = l91Var2;
        n = l91Var2;
        o = l91Var;
    }

    public l91(int i2, int i3, int i4) {
        this.f = i2;
        this.e = i3;
        this.g = i4;
        this.f23850a = new int[i3];
        this.f23851b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.f23850a[i6] = i5;
            i5 <<= 1;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.f23851b[this.f23850a[i7]] = i7;
        }
        this.f23852c = new m91(this, new int[]{0});
        this.d = new m91(this, new int[]{1});
    }

    static int a(int i2, int i3) {
        return i2 ^ i3;
    }

    m91 b(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        if (i3 == 0) {
            return this.f23852c;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new m91(this, iArr);
    }

    int c(int i2) {
        return this.f23850a[i2];
    }

    public int d() {
        return this.g;
    }

    m91 e() {
        return this.d;
    }

    public int f() {
        return this.e;
    }

    m91 g() {
        return this.f23852c;
    }

    int h(int i2) {
        if (i2 != 0) {
            return this.f23850a[(this.e - this.f23851b[i2]) - 1];
        }
        throw new ArithmeticException();
    }

    int i(int i2) {
        if (i2 != 0) {
            return this.f23851b[i2];
        }
        throw new IllegalArgumentException();
    }

    int j(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.f23850a;
        int[] iArr2 = this.f23851b;
        return iArr[(iArr2[i2] + iArr2[i3]) % (this.e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + this.e + ')';
    }
}
