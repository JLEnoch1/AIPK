package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
final class pe0 implements in0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f25220a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<b> f25221b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i64 f25222c = new i64();
    private hn0 d;
    private int e;
    private int f;
    private long g;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f25224b;

        private b(int i, long j) {
            this.f25223a = i;
            this.f25224b = j;
        }
    }

    @RequiresNonNull({"processor"})
    private long c(os0 os0Var) throws IOException {
        os0Var.e();
        while (true) {
            os0Var.o(this.f25220a, 0, 4);
            int iC = i64.c(this.f25220a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) i64.a(this.f25220a, iC, false);
                if (this.d.f(iA)) {
                    os0Var.m(iC);
                    return iA;
                }
            }
            os0Var.m(1);
        }
    }

    private double d(os0 os0Var, int i) throws IOException {
        return i == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(e(os0Var, i));
    }

    private long e(os0 os0Var, int i) throws IOException {
        os0Var.readFully(this.f25220a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.f25220a[i2] & 255));
        }
        return j;
    }

    private static String f(os0 os0Var, int i) throws IOException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        os0Var.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // defpackage.in0
    public boolean a(os0 os0Var) throws IOException {
        mf.i(this.d);
        while (true) {
            b bVarPeek = this.f25221b.peek();
            if (bVarPeek != null && os0Var.getPosition() >= bVarPeek.f25224b) {
                this.d.a(this.f25221b.pop().f25223a);
                return true;
            }
            if (this.e == 0) {
                long jD = this.f25222c.d(os0Var, true, false, 4);
                if (jD == -2) {
                    jD = c(os0Var);
                }
                if (jD == -1) {
                    return false;
                }
                this.f = (int) jD;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.f25222c.d(os0Var, false, true, 8);
                this.e = 2;
            }
            int iE = this.d.e(this.f);
            if (iE != 0) {
                if (iE == 1) {
                    long position = os0Var.getPosition();
                    this.f25221b.push(new b(this.f, this.g + position));
                    this.d.h(this.f, position, this.g);
                    this.e = 0;
                    return true;
                }
                if (iE == 2) {
                    long j = this.g;
                    if (j <= 8) {
                        this.d.d(this.f, e(os0Var, (int) j));
                        this.e = 0;
                        return true;
                    }
                    throw ParserException.createForMalformedContainer("Invalid integer size: " + this.g, null);
                }
                if (iE == 3) {
                    long j2 = this.g;
                    if (j2 <= 2147483647L) {
                        this.d.g(this.f, f(os0Var, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    throw ParserException.createForMalformedContainer("String element size: " + this.g, null);
                }
                if (iE == 4) {
                    this.d.c(this.f, (int) this.g, os0Var);
                    this.e = 0;
                    return true;
                }
                if (iE != 5) {
                    throw ParserException.createForMalformedContainer("Invalid element type " + iE, null);
                }
                long j3 = this.g;
                if (j3 == 4 || j3 == 8) {
                    this.d.b(this.f, d(os0Var, (int) j3));
                    this.e = 0;
                    return true;
                }
                throw ParserException.createForMalformedContainer("Invalid float size: " + this.g, null);
            }
            os0Var.m((int) this.g);
            this.e = 0;
        }
    }

    @Override // defpackage.in0
    public void b(hn0 hn0Var) {
        this.d = hn0Var;
    }

    @Override // defpackage.in0
    public void reset() {
        this.e = 0;
        this.f25221b.clear();
        this.f25222c.e();
    }
}
