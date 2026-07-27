package defpackage;

import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.C;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.umeng.analytics.pro.ei;
import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.collections.j;
import okio.ByteString;
import okio.SegmentedByteString;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public final class xp implements hq, gq, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xd3 f27826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f27827b;

    public static final class b extends OutputStream {
        b() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return xp.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            xp.this.writeByte(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            pn1.f(bArr, "data");
            xp.this.write(bArr, i, i2);
        }
    }

    public static final class c implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public xp f27830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f27831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private xd3 f27832c;
        public byte[] e;
        public long d = -1;
        public int f = -1;
        public int g = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!(this.f27830a != null)) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            this.f27830a = null;
            this.f27832c = null;
            this.d = -1L;
            this.e = null;
            this.f = -1;
            this.g = -1;
        }

        public final int h() {
            long j = this.d;
            xp xpVar = this.f27830a;
            pn1.c(xpVar);
            if (!(j != xpVar.size())) {
                throw new IllegalStateException("no more bytes".toString());
            }
            long j2 = this.d;
            return m(j2 == -1 ? 0L : j2 + ((long) (this.g - this.f)));
        }

        public final int m(long j) {
            xd3 xd3VarC;
            xp xpVar = this.f27830a;
            if (xpVar == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (j < -1 || j > xpVar.size()) {
                fq3 fq3Var = fq3.f20885a;
                String str = String.format("offset=%s > size=%s", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(xpVar.size())}, 2));
                pn1.e(str, "java.lang.String.format(format, *args)");
                throw new ArrayIndexOutOfBoundsException(str);
            }
            if (j == -1 || j == xpVar.size()) {
                this.f27832c = null;
                this.d = j;
                this.e = null;
                this.f = -1;
                this.g = -1;
                return -1;
            }
            long size = xpVar.size();
            xd3 xd3Var = xpVar.f27826a;
            xd3 xd3Var2 = this.f27832c;
            long j2 = 0;
            if (xd3Var2 != null) {
                long j3 = this.d;
                int i = this.f;
                pn1.c(xd3Var2);
                long j4 = j3 - ((long) (i - xd3Var2.f27733b));
                if (j4 > j) {
                    xd3VarC = xd3Var;
                    xd3Var = this.f27832c;
                    size = j4;
                } else {
                    xd3VarC = this.f27832c;
                    j2 = j4;
                }
            } else {
                xd3VarC = xd3Var;
            }
            if (size - j > j - j2) {
                while (true) {
                    pn1.c(xd3VarC);
                    int i2 = xd3VarC.f27734c;
                    int i3 = xd3VarC.f27733b;
                    if (j < ((long) (i2 - i3)) + j2) {
                        break;
                    }
                    j2 += (long) (i2 - i3);
                    xd3VarC = xd3VarC.f;
                }
            } else {
                while (size > j) {
                    pn1.c(xd3Var);
                    xd3Var = xd3Var.g;
                    pn1.c(xd3Var);
                    size -= (long) (xd3Var.f27734c - xd3Var.f27733b);
                }
                j2 = size;
                xd3VarC = xd3Var;
            }
            if (this.f27831b) {
                pn1.c(xd3VarC);
                if (xd3VarC.d) {
                    xd3 xd3VarF = xd3VarC.f();
                    if (xpVar.f27826a == xd3VarC) {
                        xpVar.f27826a = xd3VarF;
                    }
                    xd3VarC = xd3VarC.c(xd3VarF);
                    xd3 xd3Var3 = xd3VarC.g;
                    pn1.c(xd3Var3);
                    xd3Var3.b();
                }
            }
            this.f27832c = xd3VarC;
            this.d = j;
            pn1.c(xd3VarC);
            this.e = xd3VarC.f27732a;
            int i4 = xd3VarC.f27733b + ((int) (j - j2));
            this.f = i4;
            int i5 = xd3VarC.f27734c;
            this.g = i5;
            return i5 - i4;
        }
    }

    public final xp A() {
        xp xpVar = new xp();
        if (size() != 0) {
            xd3 xd3Var = this.f27826a;
            pn1.c(xd3Var);
            xd3 xd3VarD = xd3Var.d();
            xpVar.f27826a = xd3VarD;
            xd3VarD.g = xd3VarD;
            xd3VarD.f = xd3VarD;
            for (xd3 xd3Var2 = xd3Var.f; xd3Var2 != xd3Var; xd3Var2 = xd3Var2.f) {
                xd3 xd3Var3 = xd3VarD.g;
                pn1.c(xd3Var3);
                pn1.c(xd3Var2);
                xd3Var3.c(xd3Var2.d());
            }
            xpVar.C0(size());
        }
        return xpVar;
    }

    public int A0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (size() == 0) {
            throw new EOFException();
        }
        byte bH = H(0L);
        if ((bH & 128) == 0) {
            i = bH & 127;
            i2 = 1;
            i3 = 0;
        } else if ((bH & 224) == 192) {
            i = bH & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bH & 240) == 224) {
            i = bH & ei.m;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bH & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bH & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (size() < j) {
            throw new EOFException("size < " + i2 + ": " + size() + " (to read code point prefixed 0x" + d.e(bH) + ')');
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bH2 = H(j2);
            if ((bH2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bH2 & 63);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 <= i && 57343 >= i) || i < i3) {
            return 65533;
        }
        return i;
    }

    @Override // defpackage.hq
    public String B() throws EOFException {
        return i(LocationRequestCompat.PASSIVE_INTERVAL);
    }

    public final void C0(long j) {
        this.f27827b = j;
    }

    public final xp D(xp xpVar, long j, long j2) {
        pn1.f(xpVar, "out");
        d.b(size(), j, j2);
        if (j2 != 0) {
            xpVar.C0(xpVar.size() + j2);
            xd3 xd3Var = this.f27826a;
            while (true) {
                pn1.c(xd3Var);
                int i = xd3Var.f27734c;
                int i2 = xd3Var.f27733b;
                if (j < i - i2) {
                    break;
                }
                j -= (long) (i - i2);
                xd3Var = xd3Var.f;
            }
            while (j2 > 0) {
                pn1.c(xd3Var);
                xd3 xd3VarD = xd3Var.d();
                int i3 = xd3VarD.f27733b + ((int) j);
                xd3VarD.f27733b = i3;
                xd3VarD.f27734c = Math.min(i3 + ((int) j2), xd3VarD.f27734c);
                xd3 xd3Var2 = xpVar.f27826a;
                if (xd3Var2 == null) {
                    xd3VarD.g = xd3VarD;
                    xd3VarD.f = xd3VarD;
                    xpVar.f27826a = xd3VarD;
                } else {
                    pn1.c(xd3Var2);
                    xd3 xd3Var3 = xd3Var2.g;
                    pn1.c(xd3Var3);
                    xd3Var3.c(xd3VarD);
                }
                j2 -= (long) (xd3VarD.f27734c - xd3VarD.f27733b);
                xd3Var = xd3Var.f;
                j = 0;
            }
        }
        return this;
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public xp s() {
        return this;
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public xp u() {
        return this;
    }

    public final ByteString F0() {
        if (size() <= ((long) Integer.MAX_VALUE)) {
            return I0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    @Override // defpackage.hq
    public byte[] G(long j) throws EOFException {
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (size() < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae A[EDGE_INSN: B:43:0x00ae->B:37:0x00ae BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // defpackage.hq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long G0() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.size()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lb8
            r0 = 0
            r4 = r2
            r1 = 0
        Ld:
            xd3 r6 = r15.f27826a
            defpackage.pn1.c(r6)
            byte[] r7 = r6.f27732a
            int r8 = r6.f27733b
            int r9 = r6.f27734c
        L18:
            if (r8 >= r9) goto L9a
            r10 = r7[r8]
            r11 = 48
            byte r11 = (byte) r11
            if (r10 < r11) goto L29
            r12 = 57
            byte r12 = (byte) r12
            if (r10 > r12) goto L29
            int r11 = r10 - r11
            goto L43
        L29:
            r11 = 97
            byte r11 = (byte) r11
            if (r10 < r11) goto L38
            r12 = 102(0x66, float:1.43E-43)
            byte r12 = (byte) r12
            if (r10 > r12) goto L38
        L33:
            int r11 = r10 - r11
            int r11 = r11 + 10
            goto L43
        L38:
            r11 = 65
            byte r11 = (byte) r11
            if (r10 < r11) goto L7b
            r12 = 70
            byte r12 = (byte) r12
            if (r10 > r12) goto L7b
            goto L33
        L43:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L53
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L53:
            xp r0 = new xp
            r0.<init>()
            xp r0 = r0.q0(r4)
            xp r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.v0()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L7b:
            if (r0 == 0) goto L7f
            r1 = 1
            goto L9a
        L7f:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = defpackage.d.e(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L9a:
            if (r8 != r9) goto La6
            xd3 r7 = r6.b()
            r15.f27826a = r7
            defpackage.be3.b(r6)
            goto La8
        La6:
            r6.f27733b = r8
        La8:
            if (r1 != 0) goto Lae
            xd3 r6 = r15.f27826a
            if (r6 != 0) goto Ld
        Lae:
            long r1 = r15.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.C0(r1)
            return r4
        Lb8:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp.G0():long");
    }

    public final byte H(long j) {
        d.b(size(), j, 1L);
        xd3 xd3Var = this.f27826a;
        if (xd3Var == null) {
            pn1.c(null);
            throw null;
        }
        if (size() - j < j) {
            long size = size();
            while (size > j) {
                xd3Var = xd3Var.g;
                pn1.c(xd3Var);
                size -= (long) (xd3Var.f27734c - xd3Var.f27733b);
            }
            pn1.c(xd3Var);
            return xd3Var.f27732a[(int) ((((long) xd3Var.f27733b) + j) - size)];
        }
        long j2 = 0;
        while (true) {
            long j3 = ((long) (xd3Var.f27734c - xd3Var.f27733b)) + j2;
            if (j3 > j) {
                pn1.c(xd3Var);
                return xd3Var.f27732a[(int) ((((long) xd3Var.f27733b) + j) - j2)];
            }
            xd3Var = xd3Var.f;
            pn1.c(xd3Var);
            j2 = j3;
        }
    }

    @Override // defpackage.hq
    public InputStream H0() {
        return new a();
    }

    public long I(byte b2, long j, long j2) {
        xd3 xd3Var;
        int i;
        long size = 0;
        if (!(0 <= j && j2 >= j)) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        if (j2 > size()) {
            j2 = size();
        }
        if (j == j2 || (xd3Var = this.f27826a) == null) {
            return -1L;
        }
        if (size() - j < j) {
            size = size();
            while (size > j) {
                xd3Var = xd3Var.g;
                pn1.c(xd3Var);
                size -= (long) (xd3Var.f27734c - xd3Var.f27733b);
            }
            while (size < j2) {
                byte[] bArr = xd3Var.f27732a;
                int iMin = (int) Math.min(xd3Var.f27734c, (((long) xd3Var.f27733b) + j2) - size);
                i = (int) ((((long) xd3Var.f27733b) + j) - size);
                while (i < iMin) {
                    if (bArr[i] != b2) {
                        i++;
                    }
                }
                size += (long) (xd3Var.f27734c - xd3Var.f27733b);
                xd3Var = xd3Var.f;
                pn1.c(xd3Var);
                j = size;
            }
            return -1L;
        }
        while (true) {
            long j3 = ((long) (xd3Var.f27734c - xd3Var.f27733b)) + size;
            if (j3 > j) {
                break;
            }
            xd3Var = xd3Var.f;
            pn1.c(xd3Var);
            size = j3;
        }
        while (size < j2) {
            byte[] bArr2 = xd3Var.f27732a;
            int iMin2 = (int) Math.min(xd3Var.f27734c, (((long) xd3Var.f27733b) + j2) - size);
            i = (int) ((((long) xd3Var.f27733b) + j) - size);
            while (i < iMin2) {
                if (bArr2[i] != b2) {
                    i++;
                }
            }
            size += (long) (xd3Var.f27734c - xd3Var.f27733b);
            xd3Var = xd3Var.f;
            pn1.c(xd3Var);
            j = size;
        }
        return -1L;
        return ((long) (i - xd3Var.f27733b)) + size;
    }

    public final ByteString I0(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        d.b(size(), 0L, i);
        xd3 xd3Var = this.f27826a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            pn1.c(xd3Var);
            int i5 = xd3Var.f27734c;
            int i6 = xd3Var.f27733b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            xd3Var = xd3Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        xd3 xd3Var2 = this.f27826a;
        int i7 = 0;
        while (i2 < i) {
            pn1.c(xd3Var2);
            bArr[i7] = xd3Var2.f27732a;
            i2 += xd3Var2.f27734c - xd3Var2.f27733b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = xd3Var2.f27733b;
            xd3Var2.d = true;
            i7++;
            xd3Var2 = xd3Var2.f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    public long J(ByteString byteString) {
        pn1.f(byteString, "targetBytes");
        return M(byteString, 0L);
    }

    public final xd3 J0(int i) {
        if (!(i >= 1 && i <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        xd3 xd3Var = this.f27826a;
        if (xd3Var != null) {
            pn1.c(xd3Var);
            xd3 xd3Var2 = xd3Var.g;
            pn1.c(xd3Var2);
            return (xd3Var2.f27734c + i > 8192 || !xd3Var2.e) ? xd3Var2.c(be3.c()) : xd3Var2;
        }
        xd3 xd3VarC = be3.c();
        this.f27826a = xd3VarC;
        xd3VarC.g = xd3VarC;
        xd3VarC.f = xd3VarC;
        return xd3VarC;
    }

    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public xp O0(in3 in3Var, long j) throws IOException {
        pn1.f(in3Var, "source");
        while (j > 0) {
            long j2 = in3Var.read(this, j);
            if (j2 == -1) {
                throw new EOFException();
            }
            j -= j2;
        }
        return this;
    }

    @Override // defpackage.hq
    public void L(long j) throws EOFException {
        if (this.f27827b < j) {
            throw new EOFException();
        }
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public xp z0(ByteString byteString) {
        pn1.f(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    public long M(ByteString byteString, long j) {
        int i;
        int i2;
        pn1.f(byteString, "targetBytes");
        long size = 0;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j).toString());
        }
        xd3 xd3Var = this.f27826a;
        if (xd3Var == null) {
            return -1L;
        }
        if (size() - j < j) {
            size = size();
            while (size > j) {
                xd3Var = xd3Var.g;
                pn1.c(xd3Var);
                size -= (long) (xd3Var.f27734c - xd3Var.f27733b);
            }
            if (byteString.size() == 2) {
                byte b2 = byteString.getByte(0);
                byte b3 = byteString.getByte(1);
                while (size < size()) {
                    byte[] bArr = xd3Var.f27732a;
                    i = (int) ((((long) xd3Var.f27733b) + j) - size);
                    int i3 = xd3Var.f27734c;
                    while (i < i3) {
                        byte b4 = bArr[i];
                        if (b4 == b2 || b4 == b3) {
                            i2 = xd3Var.f27733b;
                        } else {
                            i++;
                        }
                    }
                    size += (long) (xd3Var.f27734c - xd3Var.f27733b);
                    xd3Var = xd3Var.f;
                    pn1.c(xd3Var);
                    j = size;
                }
                return -1L;
            }
            byte[] bArrInternalArray$okio = byteString.internalArray$okio();
            while (size < size()) {
                byte[] bArr2 = xd3Var.f27732a;
                i = (int) ((((long) xd3Var.f27733b) + j) - size);
                int i4 = xd3Var.f27734c;
                while (i < i4) {
                    byte b5 = bArr2[i];
                    for (byte b6 : bArrInternalArray$okio) {
                        if (b5 == b6) {
                            i2 = xd3Var.f27733b;
                        }
                    }
                    i++;
                }
                size += (long) (xd3Var.f27734c - xd3Var.f27733b);
                xd3Var = xd3Var.f;
                pn1.c(xd3Var);
                j = size;
            }
            return -1L;
        }
        while (true) {
            long j2 = ((long) (xd3Var.f27734c - xd3Var.f27733b)) + size;
            if (j2 > j) {
                break;
            }
            xd3Var = xd3Var.f;
            pn1.c(xd3Var);
            size = j2;
        }
        if (byteString.size() == 2) {
            byte b7 = byteString.getByte(0);
            byte b8 = byteString.getByte(1);
            while (size < size()) {
                byte[] bArr3 = xd3Var.f27732a;
                i = (int) ((((long) xd3Var.f27733b) + j) - size);
                int i5 = xd3Var.f27734c;
                while (i < i5) {
                    byte b9 = bArr3[i];
                    if (b9 == b7 || b9 == b8) {
                        i2 = xd3Var.f27733b;
                    } else {
                        i++;
                    }
                }
                size += (long) (xd3Var.f27734c - xd3Var.f27733b);
                xd3Var = xd3Var.f;
                pn1.c(xd3Var);
                j = size;
            }
            return -1L;
        }
        byte[] bArrInternalArray$okio2 = byteString.internalArray$okio();
        while (size < size()) {
            byte[] bArr4 = xd3Var.f27732a;
            i = (int) ((((long) xd3Var.f27733b) + j) - size);
            int i6 = xd3Var.f27734c;
            while (i < i6) {
                byte b10 = bArr4[i];
                for (byte b11 : bArrInternalArray$okio2) {
                    if (b10 == b11) {
                        i2 = xd3Var.f27733b;
                    }
                }
                i++;
            }
            size += (long) (xd3Var.f27734c - xd3Var.f27733b);
            xd3Var = xd3Var.f;
            pn1.c(xd3Var);
            j = size;
        }
        return -1L;
        return ((long) (i - i2)) + size;
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public xp write(byte[] bArr) {
        pn1.f(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public xp write(byte[] bArr, int i, int i2) {
        pn1.f(bArr, "source");
        long j = i2;
        d.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            xd3 xd3VarJ0 = J0(1);
            int iMin = Math.min(i3 - i, 8192 - xd3VarJ0.f27734c);
            int i4 = i + iMin;
            j.d(bArr, xd3VarJ0.f27732a, xd3VarJ0.f27734c, i, i4);
            xd3VarJ0.f27734c += iMin;
            i = i4;
        }
        C0(size() + j);
        return this;
    }

    @Override // defpackage.hq
    public void O(xp xpVar, long j) throws EOFException {
        pn1.f(xpVar, "sink");
        if (size() >= j) {
            xpVar.write(this, j);
        } else {
            xpVar.write(this, size());
            throw new EOFException();
        }
    }

    public OutputStream P() {
        return new b();
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public xp writeByte(int i) {
        xd3 xd3VarJ0 = J0(1);
        byte[] bArr = xd3VarJ0.f27732a;
        int i2 = xd3VarJ0.f27734c;
        xd3VarJ0.f27734c = i2 + 1;
        bArr[i2] = (byte) i;
        C0(size() + 1);
        return this;
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public xp N(long j) {
        boolean z;
        if (j == 0) {
            return writeByte(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return x("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < C.NANOS_PER_SECOND ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
            i = j < C.MICROS_PER_SECOND ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        xd3 xd3VarJ0 = J0(i);
        byte[] bArr = xd3VarJ0.f27732a;
        int i2 = xd3VarJ0.f27734c + i;
        while (j != 0) {
            long j2 = 10;
            i2--;
            bArr[i2] = dq.a()[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i2 - 1] = (byte) 45;
        }
        xd3VarJ0.f27734c += i;
        C0(size() + ((long) i));
        return this;
    }

    @Override // defpackage.hq
    public ByteString R(long j) throws EOFException {
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (size() < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ByteString(G(j));
        }
        ByteString byteStringI0 = I0((int) j);
        skip(j);
        return byteStringI0;
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public xp q0(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        xd3 xd3VarJ0 = J0(i);
        byte[] bArr = xd3VarJ0.f27732a;
        int i2 = xd3VarJ0.f27734c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = dq.a()[(int) (15 & j)];
            j >>>= 4;
        }
        xd3VarJ0.f27734c += i;
        C0(size() + ((long) i));
        return this;
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public xp writeInt(int i) {
        xd3 xd3VarJ0 = J0(4);
        byte[] bArr = xd3VarJ0.f27732a;
        int i2 = xd3VarJ0.f27734c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        xd3VarJ0.f27734c = i5 + 1;
        C0(size() + 4);
        return this;
    }

    public xp T0(long j) {
        xd3 xd3VarJ0 = J0(8);
        byte[] bArr = xd3VarJ0.f27732a;
        int i = xd3VarJ0.f27734c;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        xd3VarJ0.f27734c = i8 + 1;
        C0(size() + 8);
        return this;
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public xp writeShort(int i) {
        xd3 xd3VarJ0 = J0(2);
        byte[] bArr = xd3VarJ0.f27732a;
        int i2 = xd3VarJ0.f27734c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        xd3VarJ0.f27734c = i3 + 1;
        C0(size() + 2);
        return this;
    }

    public xp V0(String str, int i, int i2, Charset charset) {
        pn1.f(str, ResIdentify.RES_TYPE_STRING);
        pn1.f(charset, "charset");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (!(i2 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        if (pn1.a(charset, hw.f22010b)) {
            return Y0(str, i, i2);
        }
        String strSubstring = str.substring(i, i2);
        pn1.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (strSubstring == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strSubstring.getBytes(charset);
        pn1.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return write(bytes, 0, bytes.length);
    }

    public xp W0(String str, Charset charset) {
        pn1.f(str, ResIdentify.RES_TYPE_STRING);
        pn1.f(charset, "charset");
        return V0(str, 0, str.length(), charset);
    }

    @Override // defpackage.gq
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public xp x(String str) {
        pn1.f(str, ResIdentify.RES_TYPE_STRING);
        return Y0(str, 0, str.length());
    }

    public xp Y0(String str, int i, int i2) {
        pn1.f(str, ResIdentify.RES_TYPE_STRING);
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (!(i2 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                xd3 xd3VarJ0 = J0(1);
                byte[] bArr = xd3VarJ0.f27732a;
                int i3 = xd3VarJ0.f27734c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = xd3VarJ0.f27734c;
                int i6 = (i3 + i4) - i5;
                xd3VarJ0.f27734c = i5 + i6;
                C0(size() + ((long) i6));
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    xd3 xd3VarJ02 = J0(2);
                    byte[] bArr2 = xd3VarJ02.f27732a;
                    int i7 = xd3VarJ02.f27734c;
                    bArr2[i7] = (byte) ((cCharAt >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt & '?') | 128);
                    xd3VarJ02.f27734c = i7 + 2;
                    C0(size() + 2);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    xd3 xd3VarJ03 = J0(3);
                    byte[] bArr3 = xd3VarJ03.f27732a;
                    int i8 = xd3VarJ03.f27734c;
                    bArr3[i8] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt & '?') | 128);
                    xd3VarJ03.f27734c = i8 + 3;
                    C0(size() + 3);
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        writeByte(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        xd3 xd3VarJ04 = J0(4);
                        byte[] bArr4 = xd3VarJ04.f27732a;
                        int i11 = xd3VarJ04.f27734c;
                        bArr4[i11] = (byte) ((i10 >> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        xd3VarJ04.f27734c = i11 + 4;
                        C0(size() + 4);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    @Override // defpackage.hq
    public byte[] Z() {
        return G(size());
    }

    public xp Z0(int i) {
        if (i < 128) {
            writeByte(i);
        } else if (i < 2048) {
            xd3 xd3VarJ0 = J0(2);
            byte[] bArr = xd3VarJ0.f27732a;
            int i2 = xd3VarJ0.f27734c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            xd3VarJ0.f27734c = i2 + 2;
            C0(size() + 2);
        } else if (55296 <= i && 57343 >= i) {
            writeByte(63);
        } else if (i < 65536) {
            xd3 xd3VarJ02 = J0(3);
            byte[] bArr2 = xd3VarJ02.f27732a;
            int i3 = xd3VarJ02.f27734c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            xd3VarJ02.f27734c = i3 + 3;
            C0(size() + 3);
        } else {
            if (i > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + d.f(i));
            }
            xd3 xd3VarJ03 = J0(4);
            byte[] bArr3 = xd3VarJ03.f27732a;
            int i4 = xd3VarJ03.f27734c;
            bArr3[i4] = (byte) ((i >> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
            bArr3[i4 + 3] = (byte) ((i & 63) | 128);
            xd3VarJ03.f27734c = i4 + 4;
            C0(size() + 4);
        }
        return this;
    }

    @Override // defpackage.hq
    public boolean c0() {
        return this.f27827b == 0;
    }

    @Override // defpackage.in3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // defpackage.hq
    public int d0(oo2 oo2Var) throws EOFException {
        pn1.f(oo2Var, "options");
        int iD = dq.d(this, oo2Var, false, 2, null);
        if (iD == -1) {
            return -1;
        }
        skip(oo2Var.f()[iD].size());
        return iD;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xp) {
            xp xpVar = (xp) obj;
            if (size() == xpVar.size()) {
                if (size() == 0) {
                    return true;
                }
                xd3 xd3Var = this.f27826a;
                pn1.c(xd3Var);
                xd3 xd3Var2 = xpVar.f27826a;
                pn1.c(xd3Var2);
                int i = xd3Var.f27733b;
                int i2 = xd3Var2.f27733b;
                long j = 0;
                while (j < size()) {
                    long jMin = Math.min(xd3Var.f27734c - i, xd3Var2.f27734c - i2);
                    long j2 = 0;
                    while (j2 < jMin) {
                        int i3 = i + 1;
                        int i4 = i2 + 1;
                        if (xd3Var.f27732a[i] == xd3Var2.f27732a[i2]) {
                            j2++;
                            i = i3;
                            i2 = i4;
                        }
                    }
                    if (i == xd3Var.f27734c) {
                        xd3Var = xd3Var.f;
                        pn1.c(xd3Var);
                        i = xd3Var.f27733b;
                    }
                    if (i2 == xd3Var2.f27734c) {
                        xd3Var2 = xd3Var2.f;
                        pn1.c(xd3Var2);
                        i2 = xd3Var2.f27733b;
                    }
                    j += jMin;
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.gq, defpackage.im3, java.io.Flushable
    public void flush() {
    }

    @Override // defpackage.hq
    public xp getBuffer() {
        return this;
    }

    public final void h() throws EOFException {
        skip(size());
    }

    @Override // defpackage.gq
    public long h0(in3 in3Var) throws IOException {
        pn1.f(in3Var, "source");
        long j = 0;
        while (true) {
            long j2 = in3Var.read(this, 8192);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    public int hashCode() {
        xd3 xd3Var = this.f27826a;
        if (xd3Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = xd3Var.f27734c;
            for (int i3 = xd3Var.f27733b; i3 < i2; i3++) {
                i = (i * 31) + xd3Var.f27732a[i3];
            }
            xd3Var = xd3Var.f;
            pn1.c(xd3Var);
        } while (xd3Var != this.f27826a);
        return i;
    }

    @Override // defpackage.hq
    public String i(long j) throws EOFException {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = LocationRequestCompat.PASSIVE_INTERVAL;
        if (j != LocationRequestCompat.PASSIVE_INTERVAL) {
            j2 = j + 1;
        }
        byte b2 = (byte) 10;
        long jI = I(b2, 0L, j2);
        if (jI != -1) {
            return dq.b(this, jI);
        }
        if (j2 < size() && H(j2 - 1) == ((byte) 13) && H(j2) == b2) {
            return dq.b(this, j2);
        }
        xp xpVar = new xp();
        D(xpVar, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + xpVar.l0().hex() + (char) 8230);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6 A[EDGE_INSN: B:48:0x00b6->B:38:0x00b6 BREAK  A[LOOP:0: B:5:0x0013->B:50:?], SYNTHETIC] */
    @Override // defpackage.hq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long i0() throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp.i0():long");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final c k0(c cVar) {
        pn1.f(cVar, "unsafeCursor");
        if (!(cVar.f27830a == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        cVar.f27830a = this;
        cVar.f27831b = true;
        return cVar;
    }

    public ByteString l0() {
        return R(size());
    }

    @Override // defpackage.hq
    public long m0(im3 im3Var) throws IOException {
        pn1.f(im3Var, "sink");
        long size = size();
        if (size > 0) {
            im3Var.write(this, size);
        }
        return size;
    }

    @Override // defpackage.hq
    public String n0(Charset charset) {
        pn1.f(charset, "charset");
        return t0(this.f27827b, charset);
    }

    public int o0() throws EOFException {
        return d.c(readInt());
    }

    @Override // defpackage.hq
    public xp p() {
        return this;
    }

    public short p0() throws EOFException {
        return d.d(readShort());
    }

    @Override // defpackage.hq
    public hq peek() {
        return am2.d(new nr2(this));
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public xp clone() {
        return A();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        pn1.f(byteBuffer, "sink");
        xd3 xd3Var = this.f27826a;
        if (xd3Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), xd3Var.f27734c - xd3Var.f27733b);
        byteBuffer.put(xd3Var.f27732a, xd3Var.f27733b, iMin);
        int i = xd3Var.f27733b + iMin;
        xd3Var.f27733b = i;
        this.f27827b -= (long) iMin;
        if (i == xd3Var.f27734c) {
            this.f27826a = xd3Var.b();
            be3.b(xd3Var);
        }
        return iMin;
    }

    @Override // defpackage.hq
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        xd3 xd3Var = this.f27826a;
        pn1.c(xd3Var);
        int i = xd3Var.f27733b;
        int i2 = xd3Var.f27734c;
        int i3 = i + 1;
        byte b2 = xd3Var.f27732a[i];
        C0(size() - 1);
        if (i3 == i2) {
            this.f27826a = xd3Var.b();
            be3.b(xd3Var);
        } else {
            xd3Var.f27733b = i3;
        }
        return b2;
    }

    @Override // defpackage.hq
    public void readFully(byte[] bArr) throws EOFException {
        pn1.f(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // defpackage.hq
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        xd3 xd3Var = this.f27826a;
        pn1.c(xd3Var);
        int i = xd3Var.f27733b;
        int i2 = xd3Var.f27734c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = xd3Var.f27732a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        C0(size() - 4);
        if (i8 == i2) {
            this.f27826a = xd3Var.b();
            be3.b(xd3Var);
        } else {
            xd3Var.f27733b = i8;
        }
        return i9;
    }

    @Override // defpackage.hq
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        xd3 xd3Var = this.f27826a;
        pn1.c(xd3Var);
        int i = xd3Var.f27733b;
        int i2 = xd3Var.f27734c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & KeyboardMap.kValueMask) << 32) | (KeyboardMap.kValueMask & ((long) readInt()));
        }
        byte[] bArr = xd3Var.f27732a;
        int i3 = i + 1;
        long j = (((long) bArr[i]) & 255) << 56;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i3]) & 255) << 48);
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i5 + 1;
        long j4 = ((((long) bArr[i5]) & 255) << 32) | j3;
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i7 + 1;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i8 + 1;
        long j7 = j6 | ((((long) bArr[i8]) & 255) << 8);
        int i10 = i9 + 1;
        long j8 = j7 | (((long) bArr[i9]) & 255);
        C0(size() - 8);
        if (i10 == i2) {
            this.f27826a = xd3Var.b();
            be3.b(xd3Var);
        } else {
            xd3Var.f27733b = i10;
        }
        return j8;
    }

    @Override // defpackage.hq
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        xd3 xd3Var = this.f27826a;
        pn1.c(xd3Var);
        int i = xd3Var.f27733b;
        int i2 = xd3Var.f27734c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = xd3Var.f27732a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        C0(size() - 2);
        if (i4 == i2) {
            this.f27826a = xd3Var.b();
            be3.b(xd3Var);
        } else {
            xd3Var.f27733b = i4;
        }
        return (short) i5;
    }

    @Override // defpackage.hq
    public boolean request(long j) {
        return this.f27827b >= j;
    }

    public final long size() {
        return this.f27827b;
    }

    @Override // defpackage.hq
    public void skip(long j) throws EOFException {
        while (j > 0) {
            xd3 xd3Var = this.f27826a;
            if (xd3Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, xd3Var.f27734c - xd3Var.f27733b);
            long j2 = iMin;
            C0(size() - j2);
            j -= j2;
            int i = xd3Var.f27733b + iMin;
            xd3Var.f27733b = i;
            if (i == xd3Var.f27734c) {
                this.f27826a = xd3Var.b();
                be3.b(xd3Var);
            }
        }
    }

    public String t0(long j, Charset charset) throws EOFException {
        pn1.f(charset, "charset");
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.f27827b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        xd3 xd3Var = this.f27826a;
        pn1.c(xd3Var);
        int i = xd3Var.f27733b;
        if (((long) i) + j > xd3Var.f27734c) {
            return new String(G(j), charset);
        }
        int i2 = (int) j;
        String str = new String(xd3Var.f27732a, i, i2, charset);
        int i3 = xd3Var.f27733b + i2;
        xd3Var.f27733b = i3;
        this.f27827b -= j;
        if (i3 == xd3Var.f27734c) {
            this.f27826a = xd3Var.b();
            be3.b(xd3Var);
        }
        return str;
    }

    @Override // defpackage.in3
    public okio.b timeout() {
        return okio.b.NONE;
    }

    public String toString() {
        return F0().toString();
    }

    public String v0() {
        return t0(this.f27827b, hw.f22010b);
    }

    public final long w() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        xd3 xd3Var = this.f27826a;
        pn1.c(xd3Var);
        xd3 xd3Var2 = xd3Var.g;
        pn1.c(xd3Var2);
        int i = xd3Var2.f27734c;
        if (i < 8192 && xd3Var2.e) {
            size -= (long) (i - xd3Var2.f27733b);
        }
        return size;
    }

    public String y0(long j) throws EOFException {
        return t0(j, hw.f22010b);
    }

    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(xp.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (xp.this.size() > 0) {
                return xp.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return xp.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            pn1.f(bArr, "sink");
            return xp.this.read(bArr, i, i2);
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        pn1.f(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            xd3 xd3VarJ0 = J0(1);
            int iMin = Math.min(i, 8192 - xd3VarJ0.f27734c);
            byteBuffer.get(xd3VarJ0.f27732a, xd3VarJ0.f27734c, iMin);
            i -= iMin;
            xd3VarJ0.f27734c += iMin;
        }
        this.f27827b += (long) iRemaining;
        return iRemaining;
    }

    public int read(byte[] bArr, int i, int i2) {
        pn1.f(bArr, "sink");
        d.b(bArr.length, i, i2);
        xd3 xd3Var = this.f27826a;
        if (xd3Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, xd3Var.f27734c - xd3Var.f27733b);
        byte[] bArr2 = xd3Var.f27732a;
        int i3 = xd3Var.f27733b;
        j.d(bArr2, bArr, i, i3, i3 + iMin);
        xd3Var.f27733b += iMin;
        C0(size() - ((long) iMin));
        if (xd3Var.f27733b != xd3Var.f27734c) {
            return iMin;
        }
        this.f27826a = xd3Var.b();
        be3.b(xd3Var);
        return iMin;
    }

    @Override // defpackage.im3
    public void write(xp xpVar, long j) {
        xd3 xd3Var;
        pn1.f(xpVar, "source");
        if (xpVar != this) {
            d.b(xpVar.size(), 0L, j);
            while (j > 0) {
                xd3 xd3Var2 = xpVar.f27826a;
                pn1.c(xd3Var2);
                int i = xd3Var2.f27734c;
                pn1.c(xpVar.f27826a);
                if (j < i - r2.f27733b) {
                    xd3 xd3Var3 = this.f27826a;
                    if (xd3Var3 != null) {
                        pn1.c(xd3Var3);
                        xd3Var = xd3Var3.g;
                    } else {
                        xd3Var = null;
                    }
                    if (xd3Var != null && xd3Var.e) {
                        if ((((long) xd3Var.f27734c) + j) - ((long) (xd3Var.d ? 0 : xd3Var.f27733b)) <= 8192) {
                            xd3 xd3Var4 = xpVar.f27826a;
                            pn1.c(xd3Var4);
                            xd3Var4.g(xd3Var, (int) j);
                            xpVar.C0(xpVar.size() - j);
                            C0(size() + j);
                            return;
                        }
                    }
                    xd3 xd3Var5 = xpVar.f27826a;
                    pn1.c(xd3Var5);
                    xpVar.f27826a = xd3Var5.e((int) j);
                }
                xd3 xd3Var6 = xpVar.f27826a;
                pn1.c(xd3Var6);
                long j2 = xd3Var6.f27734c - xd3Var6.f27733b;
                xpVar.f27826a = xd3Var6.b();
                xd3 xd3Var7 = this.f27826a;
                if (xd3Var7 == null) {
                    this.f27826a = xd3Var6;
                    xd3Var6.g = xd3Var6;
                    xd3Var6.f = xd3Var6;
                } else {
                    pn1.c(xd3Var7);
                    xd3 xd3Var8 = xd3Var7.g;
                    pn1.c(xd3Var8);
                    xd3Var8.c(xd3Var6).a();
                }
                xpVar.C0(xpVar.size() - j2);
                C0(size() + j2);
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // defpackage.in3
    public long read(xp xpVar, long j) {
        pn1.f(xpVar, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j > size()) {
            j = size();
        }
        xpVar.write(this, j);
        return j;
    }
}
