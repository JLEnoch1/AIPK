package defpackage;

import com.ss.android.socialbase.appdownloader.m.j.tl;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
class ha5 implements vq4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private tf5 f21807a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private wc5 f21809c;
    private int[] d;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int[] k;
    private int l;
    private int m;
    private int n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21808b = false;
    private a e = new a();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f21810a = new int[32];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f21812c;

        private void c(int i) {
            int[] iArr = this.f21810a;
            int length = iArr.length;
            int i2 = this.f21811b;
            int i3 = length - i2;
            if (i3 <= i) {
                int[] iArr2 = new int[(iArr.length + i3) * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i2);
                this.f21810a = iArr2;
            }
        }

        public final boolean a() {
            int i;
            int[] iArr;
            int i2;
            int i3 = this.f21811b;
            if (i3 == 0 || (i2 = (iArr = this.f21810a)[i3 - 1]) == 0) {
                return false;
            }
            int i4 = i2 - 1;
            int i5 = i - 2;
            iArr[i5] = i4;
            iArr[i5 - ((i4 * 2) + 1)] = i4;
            this.f21811b = i3 - 2;
            return true;
        }

        public final void b() {
            this.f21811b = 0;
            this.f21812c = 0;
        }

        public final void d(int i, int i2) {
            if (this.f21812c == 0) {
                g();
            }
            c(2);
            int i3 = this.f21811b;
            int i4 = i3 - 1;
            int[] iArr = this.f21810a;
            int i5 = iArr[i4];
            int i6 = (i4 - 1) - (i5 * 2);
            int i7 = i5 + 1;
            iArr[i6] = i7;
            iArr[i4] = i;
            iArr[i4 + 1] = i2;
            iArr[i4 + 2] = i7;
            this.f21811b = i3 + 2;
        }

        public final void e() {
            int i = this.f21811b;
            if (i != 0) {
                int i2 = i - 1;
                int i3 = this.f21810a[i2] * 2;
                if ((i2 - 1) - i3 != 0) {
                    this.f21811b = i - (i3 + 2);
                    this.f21812c--;
                }
            }
        }

        public final int f() {
            return this.f21812c;
        }

        public final void g() {
            c(2);
            int i = this.f21811b;
            int[] iArr = this.f21810a;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.f21811b = i + 2;
            this.f21812c++;
        }

        public final int h() {
            int i = this.f21811b;
            if (i == 0) {
                return 0;
            }
            return this.f21810a[i - 1];
        }
    }

    public ha5() {
        a();
    }

    private final void a() {
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = null;
        this.l = -1;
        this.m = -1;
        this.n = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r2 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0182, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r5 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void g() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha5.g():void");
    }

    private final int i(int i) {
        if (this.g != 2) {
            throw new IndexOutOfBoundsException("Current event is not START_TAG.");
        }
        int i2 = i * 5;
        if (i2 < this.k.length) {
            return i2;
        }
        throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
    }

    public int b(int i) {
        return this.k[i(i) + 4];
    }

    public String c(int i) {
        int i2 = this.k[i(i) + 1];
        return i2 == -1 ? "" : this.f21809c.b(i2);
    }

    @Override // defpackage.vq4
    public int cw() {
        return this.h;
    }

    public void d() {
        if (this.f21808b) {
            this.f21808b = false;
            this.f21807a.d();
            this.f21807a = null;
            this.f21809c = null;
            this.d = null;
            this.e.b();
            a();
        }
    }

    public void e(InputStream inputStream) {
        d();
        if (inputStream != null) {
            this.f21807a = new tf5(inputStream, false);
        }
    }

    public String f(int i) {
        int i2 = i(i);
        int[] iArr = this.k;
        if (iArr[i2 + 3] != 3) {
            return "";
        }
        return this.f21809c.b(iArr[i2 + 2]);
    }

    public int h() {
        if (this.g != 2) {
            return -1;
        }
        return this.k.length / 5;
    }

    public int j() throws tl, IOException {
        if (this.f21807a == null) {
            throw new tl("Parser is not opened.", this, null);
        }
        try {
            g();
            return this.g;
        } catch (IOException e) {
            d();
            throw e;
        }
    }

    public int k(int i) {
        return this.k[i(i) + 3];
    }

    @Override // defpackage.vq4
    public int m() {
        return -1;
    }

    @Override // defpackage.vq4
    public String r() {
        return "XML line #" + cw();
    }
}
