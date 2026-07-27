package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class i extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f5241c;

    public i(int i, InputStream inputStream) {
        this(inputStream, i, false);
    }

    public i(InputStream inputStream, int i, boolean z) {
        super(inputStream);
        this.f5239a = i;
        this.f5240b = z;
        this.f5241c = new byte[11][];
    }

    public i(byte[] bArr) {
        this(bArr.length, new ByteArrayInputStream(bArr));
    }

    public i(byte[] bArr, int i) {
        this(new ByteArrayInputStream(bArr), bArr.length, true);
    }

    public static int a(int i, InputStream inputStream) throws IOException {
        int i2 = inputStream.read();
        if (i2 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (i2 == 128) {
            return -1;
        }
        if (i2 <= 127) {
            return i2;
        }
        int i3 = i2 & 127;
        if (i3 > 4) {
            throw new IOException("DER length more than 4 bytes: " + i3);
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = inputStream.read();
            if (i6 < 0) {
                throw new EOFException("EOF found reading length");
            }
            i4 = (i4 << 8) + i6;
        }
        if (i4 < 0) {
            throw new IOException("corrupted stream - negative length found");
        }
        if (i4 < i) {
            return i4;
        }
        throw new IOException("corrupted stream - out of bounds length found");
    }

    public static e a(o1 o1Var) throws IOException {
        i iVar = new i(o1Var, u1.a(o1Var), false);
        e eVar = new e();
        while (true) {
            r rVarA = iVar.a();
            if (rVarA == null) {
                return eVar;
            }
            eVar.f5228a.addElement(rVarA);
        }
    }

    public static int b(int i, InputStream inputStream) throws IOException {
        int i2 = i & 31;
        if (i2 != 31) {
            return i2;
        }
        int i3 = inputStream.read();
        if ((i3 & 127) == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        int i4 = 0;
        while (i3 >= 0 && (i3 & 128) != 0) {
            i4 = ((i3 & 127) | i4) << 7;
            i3 = inputStream.read();
        }
        if (i3 >= 0) {
            return (i3 & 127) | i4;
        }
        throw new EOFException("EOF found inside tag value.");
    }

    public final r a(int i, int i2, int i3) throws IOException {
        boolean z = (i & 32) != 0;
        o1 o1Var = new o1(i3, this);
        if ((i & 64) != 0) {
            return new k0(z, i2, o1Var.c());
        }
        if ((i & 128) != 0) {
            return new v(u1.a(o1Var), o1Var).a(z, i2);
        }
        if (!z) {
            return a(i2, o1Var, this.f5241c);
        }
        if (i2 == 4) {
            e eVarA = a(o1Var);
            int size = eVarA.f5228a.size();
            n[] nVarArr = new n[size];
            for (int i4 = 0; i4 != size; i4++) {
                nVarArr[i4] = (n) eVarA.a(i4);
            }
            return new b0(nVarArr);
        }
        if (i2 == 8) {
            return new n0(a(o1Var));
        }
        if (i2 == 16) {
            if (this.f5240b) {
                return new s1(o1Var.c());
            }
            e eVarA2 = a(o1Var);
            return eVarA2.f5228a.size() < 1 ? p0.f5266a : new l1(eVarA2);
        }
        if (i2 == 17) {
            e eVarA3 = a(o1Var);
            z0 z0Var = p0.f5266a;
            return eVarA3.f5228a.size() < 1 ? p0.f5267b : new m1(eVarA3);
        }
        throw new IOException("unknown tag " + i2 + " encountered");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.baidu.mapauto.auth.org.spongycastle.asn1.r a(int r7, com.baidu.mapauto.auth.org.spongycastle.asn1.o1 r8, byte[][] r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapauto.auth.org.spongycastle.asn1.i.a(int, com.baidu.mapauto.auth.org.spongycastle.asn1.o1, byte[][]):com.baidu.mapauto.auth.org.spongycastle.asn1.r");
    }

    public final r a() throws IOException {
        int i = read();
        if (i <= 0) {
            if (i != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iB = b(i, this);
        boolean z = (i & 32) != 0;
        int iA = a(this.f5239a, this);
        if (iA >= 0) {
            try {
                return a(i, iB, iA);
            } catch (IllegalArgumentException e) {
                throw new g("corrupted stream detected", e);
            }
        }
        if (z) {
            v vVar = new v(this.f5239a, new q1(this.f5239a, this));
            if ((i & 64) != 0) {
                return new y(iB, vVar.b());
            }
            if ((i & 128) != 0) {
                return vVar.a(true, iB);
            }
            if (iB != 4) {
                if (iB == 8) {
                    try {
                        return new n0(vVar.b());
                    } catch (IllegalArgumentException e2) {
                        throw new g(e2.getMessage(), e2);
                    }
                }
                if (iB == 16) {
                    return new d0(vVar.b());
                }
                if (iB == 17) {
                    return new f0(vVar.b());
                }
                throw new IOException("unknown BER object encountered");
            }
            j0 j0Var = new j0(vVar);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i2 = j0Var.read(bArr, 0, 4096);
                if (i2 < 0) {
                    return new b0(byteArrayOutputStream.toByteArray());
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } else {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
    }
}
