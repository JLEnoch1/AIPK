package defpackage;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes5.dex */
public class pl3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f25272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f25273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f25274c;
    public int d;
    protected int[] e;
    protected int[] f;
    protected int g;
    protected int h;
    protected boolean i;
    protected boolean j;
    protected Reader k;
    protected char[] l;
    protected int m;
    protected int n;
    protected int o;
    protected boolean p;

    public pl3(Reader reader, int i, int i2, int i3) {
        this.d = -1;
        this.i = false;
        this.j = false;
        this.m = 0;
        this.n = 0;
        this.o = 1;
        this.p = true;
        this.k = reader;
        this.h = i;
        this.g = i2 - 1;
        this.f25272a = i3;
        this.f25273b = i3;
        this.l = new char[i3];
        this.e = new int[i3];
        this.f = new int[i3];
    }

    public char a() throws IOException {
        this.f25274c = -1;
        char cL = l();
        this.f25274c = this.d;
        return cL;
    }

    protected void b(boolean z) {
        int i = this.f25272a;
        char[] cArr = new char[i + 2048];
        int[] iArr = new int[i + 2048];
        int[] iArr2 = new int[i + 2048];
        try {
            if (z) {
                char[] cArr2 = this.l;
                int i2 = this.f25274c;
                System.arraycopy(cArr2, i2, cArr, 0, i - i2);
                System.arraycopy(this.l, 0, cArr, this.f25272a - this.f25274c, this.d);
                this.l = cArr;
                int[] iArr3 = this.e;
                int i3 = this.f25274c;
                System.arraycopy(iArr3, i3, iArr, 0, this.f25272a - i3);
                System.arraycopy(this.e, 0, iArr, this.f25272a - this.f25274c, this.d);
                this.e = iArr;
                int[] iArr4 = this.f;
                int i4 = this.f25274c;
                System.arraycopy(iArr4, i4, iArr2, 0, this.f25272a - i4);
                System.arraycopy(this.f, 0, iArr2, this.f25272a - this.f25274c, this.d);
                this.f = iArr2;
                int i5 = this.d + (this.f25272a - this.f25274c);
                this.d = i5;
                this.m = i5;
            } else {
                char[] cArr3 = this.l;
                int i6 = this.f25274c;
                System.arraycopy(cArr3, i6, cArr, 0, i - i6);
                this.l = cArr;
                int[] iArr5 = this.e;
                int i7 = this.f25274c;
                System.arraycopy(iArr5, i7, iArr, 0, this.f25272a - i7);
                this.e = iArr;
                int[] iArr6 = this.f;
                int i8 = this.f25274c;
                System.arraycopy(iArr6, i8, iArr2, 0, this.f25272a - i8);
                this.f = iArr2;
                int i9 = this.d - this.f25274c;
                this.d = i9;
                this.m = i9;
            }
            int i10 = this.f25272a + 2048;
            this.f25272a = i10;
            this.f25273b = i10;
            this.f25274c = 0;
        } catch (Throwable th) {
            throw new Error(th.getMessage());
        }
    }

    protected void c() throws IOException {
        int i = this.m;
        int i2 = this.f25273b;
        if (i == i2) {
            int i3 = this.f25272a;
            if (i2 == i3) {
                int i4 = this.f25274c;
                if (i4 > 2048) {
                    this.m = 0;
                    this.d = 0;
                    this.f25273b = i4;
                } else if (i4 < 0) {
                    this.m = 0;
                    this.d = 0;
                } else {
                    b(false);
                }
            } else {
                int i5 = this.f25274c;
                if (i2 > i5) {
                    this.f25273b = i3;
                } else if (i5 - i2 < 2048) {
                    b(true);
                } else {
                    this.f25273b = i5;
                }
            }
        }
        try {
            Reader reader = this.k;
            char[] cArr = this.l;
            int i6 = this.m;
            int i7 = reader.read(cArr, i6, this.f25273b - i6);
            if (i7 != -1) {
                this.m += i7;
            } else {
                this.k.close();
                throw new IOException();
            }
        } catch (IOException e) {
            this.d--;
            g(0);
            if (this.f25274c == -1) {
                this.f25274c = this.d;
            }
            throw e;
        }
    }

    public String d() {
        int i = this.d;
        int i2 = this.f25274c;
        if (i >= i2) {
            return new String(this.l, i2, (i - i2) + 1);
        }
        StringBuilder sb = new StringBuilder();
        char[] cArr = this.l;
        int i3 = this.f25274c;
        sb.append(new String(cArr, i3, this.f25272a - i3));
        sb.append(new String(this.l, 0, this.d + 1));
        return sb.toString();
    }

    public char[] e(int i) {
        char[] cArr = new char[i];
        int i2 = this.d;
        if (i2 + 1 >= i) {
            System.arraycopy(this.l, (i2 - i) + 1, cArr, 0, i);
        } else {
            System.arraycopy(this.l, this.f25272a - ((i - i2) - 1), cArr, 0, (i - i2) - 1);
            System.arraycopy(this.l, 0, cArr, (i - r2) - 1, this.d + 1);
        }
        return cArr;
    }

    protected void f(char c2) {
        this.g++;
        if (this.j) {
            this.j = false;
            int i = this.h;
            this.g = 1;
            this.h = i + 1;
        } else if (this.i) {
            this.i = false;
            if (c2 == '\n') {
                this.j = true;
            } else {
                int i2 = this.h;
                this.g = 1;
                this.h = i2 + 1;
            }
        }
        if (c2 == '\t') {
            int i3 = this.g - 1;
            this.g = i3;
            int i4 = this.o;
            this.g = i3 + (i4 - (i3 % i4));
        } else if (c2 == '\n') {
            this.j = true;
        } else if (c2 == '\r') {
            this.i = true;
        }
        int[] iArr = this.e;
        int i5 = this.d;
        iArr[i5] = this.h;
        this.f[i5] = this.g;
    }

    public void g(int i) {
        this.n += i;
        int i2 = this.d - i;
        this.d = i2;
        if (i2 < 0) {
            this.d = i2 + this.f25272a;
        }
    }

    public int h() {
        return this.f[this.f25274c];
    }

    public int i() {
        return this.e[this.f25274c];
    }

    public int j() {
        return this.f[this.d];
    }

    public int k() {
        return this.e[this.d];
    }

    public char l() throws IOException {
        int i = this.n;
        if (i > 0) {
            this.n = i - 1;
            int i2 = this.d + 1;
            this.d = i2;
            if (i2 == this.f25272a) {
                this.d = 0;
            }
            return this.l[this.d];
        }
        int i3 = this.d + 1;
        this.d = i3;
        if (i3 >= this.m) {
            c();
        }
        char c2 = this.l[this.d];
        f(c2);
        return c2;
    }

    public void m(int i) {
        this.o = i;
    }

    public pl3(Reader reader, int i, int i2) {
        this(reader, i, i2, 4096);
    }
}
