package u3;

import okio.Segment;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f14018h = new a(4201, _BufferKt.SEGMENTING_THRESHOLD, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f14019i = new a(1033, Segment.SHARE_MINIMUM, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f14020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f14021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f14022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f14023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f14024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f14025o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f14026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f14027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f14028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f14029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f14030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f14031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f14032g;

    static {
        a aVar = new a(67, 64, 1);
        f14020j = aVar;
        f14021k = new a(19, 16, 1);
        f14022l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f14023m = aVar2;
        f14024n = aVar2;
        f14025o = aVar;
    }

    public a(int i6, int i7, int i8) {
        this.f14031f = i6;
        this.f14030e = i7;
        this.f14032g = i8;
        this.f14026a = new int[i7];
        this.f14027b = new int[i7];
        int i9 = 1;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f14026a[i10] = i9;
            i9 <<= 1;
            if (i9 >= i7) {
                i9 = (i9 ^ i6) & (i7 - 1);
            }
        }
        for (int i11 = 0; i11 < i7 - 1; i11++) {
            this.f14027b[this.f14026a[i11]] = i11;
        }
        this.f14028c = new b(this, new int[]{0});
        this.f14029d = new b(this, new int[]{1});
    }

    static int a(int i6, int i7) {
        return i6 ^ i7;
    }

    b b(int i6, int i7) {
        if (i6 < 0) {
            throw new IllegalArgumentException();
        }
        if (i7 == 0) {
            return this.f14028c;
        }
        int[] iArr = new int[i6 + 1];
        iArr[0] = i7;
        return new b(this, iArr);
    }

    int c(int i6) {
        return this.f14026a[i6];
    }

    public int d() {
        return this.f14032g;
    }

    b e() {
        return this.f14029d;
    }

    public int f() {
        return this.f14030e;
    }

    b g() {
        return this.f14028c;
    }

    int h(int i6) {
        if (i6 != 0) {
            return this.f14026a[(this.f14030e - this.f14027b[i6]) - 1];
        }
        throw new ArithmeticException();
    }

    int i(int i6) {
        if (i6 != 0) {
            return this.f14027b[i6];
        }
        throw new IllegalArgumentException();
    }

    int j(int i6, int i7) {
        if (i6 == 0 || i7 == 0) {
            return 0;
        }
        int[] iArr = this.f14026a;
        int[] iArr2 = this.f14027b;
        return iArr[(iArr2[i6] + iArr2[i7]) % (this.f14030e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f14031f) + ',' + this.f14030e + ')';
    }
}
