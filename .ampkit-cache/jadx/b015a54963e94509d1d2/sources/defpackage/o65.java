package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1Exception;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class o65 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f24749c;

    public o65(InputStream inputStream, int i) {
        this(inputStream, i, false);
    }

    public o65(InputStream inputStream, int i, boolean z) {
        super(inputStream);
        this.f24747a = i;
        this.f24748b = z;
        this.f24749c = new byte[11][];
    }

    public o65(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public o65(byte[] bArr, boolean z) {
        this(new ByteArrayInputStream(bArr), bArr.length, z);
    }

    public static int b(InputStream inputStream, int i) throws IOException {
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
            throw new IOException(xo4.a("DER length more than 4 bytes: ", i3));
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

    public static vd5 q(int i, jb5 jb5Var, byte[][] bArr) throws IOException {
        int i2;
        switch (i) {
            case 1:
                byte[] bArrR = r(jb5Var, bArr);
                byte[] bArr2 = dq4.f20245b;
                if (bArrR.length != 1) {
                    throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
                }
                byte b2 = bArrR[0];
                return b2 == 0 ? dq4.d : (b2 & 255) == 255 ? dq4.e : new dq4(bArrR);
            case 2:
                return new h75(jb5Var.q(), false);
            case 3:
                int i3 = jb5Var.d;
                if (i3 < 1) {
                    throw new IllegalArgumentException("truncated BIT STRING detected");
                }
                int i4 = jb5Var.read();
                int i5 = i3 - 1;
                byte[] bArr3 = new byte[i5];
                if (i5 == 0 || np4.a(jb5Var, bArr3) == i5) {
                    return new zb5(bArr3, i4);
                }
                throw new EOFException("EOF encountered in middle of BIT STRING");
            case 4:
                return new xg5(jb5Var.q());
            case 5:
                return mf5.f24219a;
            case 6:
                return lb5.q(r(jb5Var, bArr));
            case 7:
            case 8:
            case 9:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 21:
            case 25:
            case 29:
            default:
                throw new IOException("unknown tag " + i + " encountered");
            case 10:
                byte[] bArrR2 = r(jb5Var, bArr);
                if (bArrR2.length > 1) {
                    return new t35(ip4.c(bArrR2));
                }
                if (bArrR2.length == 0) {
                    throw new IllegalArgumentException("ENUMERATED has zero length");
                }
                int i6 = bArrR2[0] & 255;
                t35[] t35VarArr = t35.f26377b;
                if (i6 >= t35VarArr.length) {
                    return new t35(ip4.c(bArrR2));
                }
                t35 t35Var = t35VarArr[i6];
                if (t35Var == null) {
                    t35Var = new t35(ip4.c(bArrR2));
                    t35VarArr[i6] = t35Var;
                }
                return t35Var;
            case 12:
                return new p25(jb5Var.q());
            case 18:
                return new pg5(jb5Var.q());
            case 19:
                return new pj5(jb5Var.q());
            case 20:
                return new jt4(jb5Var.q());
            case 22:
                return new se5(jb5Var.q());
            case 23:
                return new uj5(jb5Var.q());
            case 24:
                return new g55(jb5Var.q());
            case 26:
                return new f55(jb5Var.q());
            case 27:
                return new ke5(jb5Var.q());
            case 28:
                return new s35(jb5Var.q());
            case 30:
                int i7 = jb5Var.d / 2;
                char[] cArr = new char[i7];
                for (int i8 = 0; i8 < i7; i8++) {
                    int i9 = jb5Var.read();
                    if (i9 < 0 || (i2 = jb5Var.read()) < 0) {
                        return new gb5(cArr);
                    }
                    cArr[i8] = (char) ((i9 << 8) | (i2 & 255));
                }
                return new gb5(cArr);
        }
    }

    public static byte[] r(jb5 jb5Var, byte[][] bArr) throws IOException {
        int i = jb5Var.d;
        if (i >= bArr.length) {
            return jb5Var.q();
        }
        byte[] bArr2 = bArr[i];
        if (bArr2 == null) {
            bArr2 = new byte[i];
            bArr[i] = bArr2;
        }
        np4.a(jb5Var, bArr2);
        return bArr2;
    }

    public static int w(InputStream inputStream, int i) throws IOException {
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
            return i4 | (i3 & 127);
        }
        throw new EOFException("EOF found inside tag value.");
    }

    public q25 d(jb5 jb5Var) throws IOException {
        o65 o65Var = new o65(jb5Var, ue5.b(jb5Var), false);
        q25 q25Var = new q25();
        while (true) {
            vd5 vd5VarH = o65Var.h();
            if (vd5VarH == null) {
                return q25Var;
            }
            q25Var.f25443a.addElement(vd5VarH);
        }
    }

    public vd5 h() throws IOException {
        int i = read();
        if (i <= 0) {
            if (i != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iW = w(this, i);
        boolean z = (i & 32) != 0;
        int iB = b(this, this.f24747a);
        if (iB >= 0) {
            try {
                return m(i, iW, iB);
            } catch (IllegalArgumentException e) {
                throw new ASN1Exception("corrupted stream detected", e);
            }
        }
        if (!z) {
            throw new IOException("indefinite length primitive encoding encountered");
        }
        ch5 ch5Var = new ch5(new zc5(this, this.f24747a), this.f24747a);
        if ((i & 64) != 0) {
            return new fk5(iW, ch5Var.c());
        }
        if ((i & 128) != 0) {
            return ch5Var.b(true, iW);
        }
        if (iW != 4) {
            if (iW == 8) {
                try {
                    return new oc5(ch5Var.c());
                } catch (IllegalArgumentException e2) {
                    throw new ASN1Exception(e2.getMessage(), e2);
                }
            }
            if (iW == 16) {
                return new yw4(ch5Var.c());
            }
            if (iW == 17) {
                return new m35(ch5Var.c());
            }
            throw new IOException("unknown BER object encountered");
        }
        r75 r75Var = new r75(ch5Var);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[512];
        while (true) {
            int i2 = r75Var.read(bArr, 0, 512);
            if (i2 < 0) {
                return new pn4(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public vd5 m(int i, int i2, int i3) throws IOException {
        boolean z = (i & 32) != 0;
        jb5 jb5Var = new jb5(this, i3);
        if ((i & 64) != 0) {
            return new m95(z, i2, jb5Var.q());
        }
        if ((i & 128) != 0) {
            return new ch5(jb5Var, ue5.b(jb5Var)).b(z, i2);
        }
        if (!z) {
            return q(i2, jb5Var, this.f24749c);
        }
        if (i2 == 4) {
            q25 q25VarD = d(jb5Var);
            int size = q25VarD.f25443a.size();
            ec5[] ec5VarArr = new ec5[size];
            for (int i4 = 0; i4 != size; i4++) {
                ec5VarArr[i4] = (ec5) q25VarD.b(i4);
            }
            return new pn4(ec5VarArr);
        }
        if (i2 == 8) {
            return new oc5(d(jb5Var));
        }
        if (i2 == 16) {
            if (this.f24748b) {
                return new td5(jb5Var.q());
            }
            q25 q25VarD2 = d(jb5Var);
            pe5 pe5Var = rd5.f25886a;
            return q25VarD2.f25443a.size() < 1 ? rd5.f25886a : new e75(q25VarD2);
        }
        if (i2 == 17) {
            q25 q25VarD3 = d(jb5Var);
            pe5 pe5Var2 = rd5.f25886a;
            return q25VarD3.f25443a.size() < 1 ? rd5.f25887b : new u75(q25VarD3);
        }
        throw new IOException("unknown tag " + i2 + " encountered");
    }
}
