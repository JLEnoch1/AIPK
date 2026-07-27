package defpackage;

import anetwork.channel.util.RequestConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class xr1 implements Closeable, Flushable {
    private static final String[] j = new String[128];
    private static final String[] k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Writer f27843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f27844b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27845c = 0;
    private String d;
    private String e;
    private boolean f;
    private boolean g;
    private String h;
    private boolean i;

    static {
        for (int i = 0; i <= 31; i++) {
            j[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = j;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        k = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public xr1(Writer writer) {
        T(6);
        this.e = Constants.COLON_SEPARATOR;
        this.i = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f27843a = writer;
    }

    private xr1 D(int i, int i2, char c2) throws IOException {
        int iS = S();
        if (iS != i2 && iS != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.h != null) {
            throw new IllegalStateException("Dangling name: " + this.h);
        }
        this.f27845c--;
        if (iS == i2) {
            J();
        }
        this.f27843a.write(c2);
        return this;
    }

    private void J() throws IOException {
        if (this.d == null) {
            return;
        }
        this.f27843a.write(10);
        int i = this.f27845c;
        for (int i2 = 1; i2 < i; i2++) {
            this.f27843a.write(this.d);
        }
    }

    private xr1 P(int i, char c2) throws IOException {
        q();
        T(i);
        this.f27843a.write(c2);
        return this;
    }

    private int S() {
        int i = this.f27845c;
        if (i != 0) {
            return this.f27844b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void T(int i) {
        int i2 = this.f27845c;
        int[] iArr = this.f27844b;
        if (i2 == iArr.length) {
            this.f27844b = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.f27844b;
        int i3 = this.f27845c;
        this.f27845c = i3 + 1;
        iArr2[i3] = i;
    }

    private void U(int i) {
        this.f27844b[this.f27845c - 1] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b0(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.g
            if (r0 == 0) goto L7
            java.lang.String[] r0 = defpackage.xr1.k
            goto L9
        L7:
            java.lang.String[] r0 = defpackage.xr1.j
        L9:
            java.io.Writer r1 = r8.f27843a
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f27843a
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f27843a
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f27843a
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f27843a
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xr1.b0(java.lang.String):void");
    }

    private void h() throws IOException {
        int iS = S();
        if (iS == 5) {
            this.f27843a.write(44);
        } else if (iS != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        J();
        U(4);
    }

    private void q() throws IOException {
        int iS = S();
        if (iS == 1) {
            U(2);
            J();
            return;
        }
        if (iS == 2) {
            this.f27843a.append(',');
            J();
        } else {
            if (iS == 4) {
                this.f27843a.append((CharSequence) this.e);
                U(5);
                return;
            }
            if (iS != 6) {
                if (iS != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            U(7);
        }
    }

    private void y0() throws IOException {
        if (this.h != null) {
            h();
            b0(this.h);
            this.h = null;
        }
    }

    public xr1 A() throws IOException {
        y0();
        return P(3, '{');
    }

    public xr1 E() throws IOException {
        return D(1, 2, ']');
    }

    public xr1 F() throws IOException {
        return D(3, 5, '}');
    }

    public xr1 H(String str) throws IOException {
        if (str == null) {
            return M();
        }
        y0();
        q();
        this.f27843a.append((CharSequence) str);
        return this;
    }

    public xr1 I(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.h != null) {
            throw new IllegalStateException();
        }
        if (this.f27845c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.h = str;
        return this;
    }

    public xr1 M() throws IOException {
        if (this.h != null) {
            if (!this.i) {
                this.h = null;
                return this;
            }
            y0();
        }
        q();
        this.f27843a.write("null");
        return this;
    }

    public final void V(String str) {
        if (str.length() == 0) {
            this.d = null;
            this.e = Constants.COLON_SEPARATOR;
        } else {
            this.d = str;
            this.e = ": ";
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f27843a.close();
        int i = this.f27845c;
        if (i > 1 || (i == 1 && this.f27844b[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f27845c = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f27845c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f27843a.flush();
    }

    public xr1 k0(double d) throws IOException {
        y0();
        if (this.f || !(Double.isNaN(d) || Double.isInfinite(d))) {
            q();
            this.f27843a.append((CharSequence) Double.toString(d));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
    }

    public xr1 l0(long j2) throws IOException {
        y0();
        q();
        this.f27843a.write(Long.toString(j2));
        return this;
    }

    public xr1 o0(Boolean bool) throws IOException {
        if (bool == null) {
            return M();
        }
        y0();
        q();
        this.f27843a.write(bool.booleanValue() ? RequestConstant.TRUE : RequestConstant.FALSE);
        return this;
    }

    public xr1 p0(Number number) throws IOException {
        if (number == null) {
            return M();
        }
        y0();
        String string = number.toString();
        if (this.f || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            q();
            this.f27843a.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public final void setLenient(boolean z) {
        this.f = z;
    }

    public xr1 t0(String str) throws IOException {
        if (str == null) {
            return M();
        }
        y0();
        q();
        b0(str);
        return this;
    }

    public xr1 v0(boolean z) throws IOException {
        y0();
        q();
        this.f27843a.write(z ? RequestConstant.TRUE : RequestConstant.FALSE);
        return this;
    }

    public xr1 w() throws IOException {
        y0();
        return P(1, '[');
    }
}
