package defpackage;

import com.icinfo.asn1.ASN1Exception;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class dc5 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f20097c;

    public dc5(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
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

    public static bh5 q(int i, sg5 sg5Var, byte[][] bArr) throws IOException {
        int i2;
        if (i == 10) {
            byte[] bArrR = r(sg5Var, bArr);
            if (bArrR.length > 1) {
                return new w75(bArrR);
            }
            if (bArrR.length == 0) {
                throw new IllegalArgumentException("ENUMERATED has zero length");
            }
            int i3 = bArrR[0] & 255;
            w75[] w75VarArr = w75.f27316b;
            if (i3 >= w75VarArr.length) {
                return new w75(fo4.c(bArrR));
            }
            w75 w75Var = w75VarArr[i3];
            if (w75Var == null) {
                w75Var = new w75(fo4.c(bArrR));
                w75VarArr[i3] = w75Var;
            }
            return w75Var;
        }
        if (i == 12) {
            return new q95(sg5Var.q());
        }
        if (i == 30) {
            int i4 = sg5Var.d / 2;
            char[] cArr = new char[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = sg5Var.read();
                if (i6 < 0 || (i2 = sg5Var.read()) < 0) {
                    break;
                }
                cArr[i5] = (char) ((i6 << 8) | (i2 & 255));
            }
            return new je5(cArr);
        }
        switch (i) {
            case 1:
                byte[] bArrR2 = r(sg5Var, bArr);
                byte[] bArr2 = a45.f1170b;
                if (bArrR2.length != 1) {
                    throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
                }
                byte b2 = bArrR2[0];
                return b2 == 0 ? a45.d : (b2 & 255) == 255 ? a45.e : new a45(bArrR2);
            case 2:
                return new yc5(sg5Var.q(), false);
            case 3:
                int i7 = sg5Var.d;
                if (i7 < 1) {
                    throw new IllegalArgumentException("truncated BIT STRING detected");
                }
                int i8 = sg5Var.read();
                int i9 = i7 - 1;
                byte[] bArr3 = new byte[i9];
                if (i9 != 0) {
                    if (wp4.a(sg5Var, bArr3) != i9) {
                        throw new EOFException("EOF encountered in middle of BIT STRING");
                    }
                    if (i8 > 0 && i8 < 8) {
                        byte b3 = bArr3[i9 - 1];
                        if (b3 != ((byte) ((255 << i8) & b3))) {
                            return new nd5(bArr3, i8);
                        }
                    }
                }
                return new re5(bArr3, i8);
            case 4:
                return new am5(sg5Var.q());
            case 5:
                return bk5.f2171a;
            case 6:
                return me5.u(r(sg5Var, bArr));
            default:
                switch (i) {
                    case 18:
                        return new tl5(sg5Var.q());
                    case 19:
                        return new gx4(sg5Var.q());
                    case 20:
                        return new f75(sg5Var.q());
                    case 21:
                        return new cc5(sg5Var.q());
                    case 22:
                        return new oj5(sg5Var.q());
                    case 23:
                        return new gt4(sg5Var.q());
                    case 24:
                        return new kb5(sg5Var.q());
                    case 25:
                        return new aj5(sg5Var.q());
                    case 26:
                        return new xc5(sg5Var.q());
                    case 27:
                        return new th5(sg5Var.q());
                    case 28:
                        return new ib5(sg5Var.q());
                    default:
                        throw new IOException("unknown tag " + i + " encountered");
                }
        }
    }

    public static byte[] r(sg5 sg5Var, byte[][] bArr) throws IOException {
        int i = sg5Var.d;
        if (i >= bArr.length) {
            return sg5Var.q();
        }
        byte[] bArr2 = bArr[i];
        if (bArr2 == null) {
            bArr2 = new byte[i];
            bArr[i] = bArr2;
        }
        wp4.a(sg5Var, bArr2);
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

    public i75 d(sg5 sg5Var) {
        dc5 dc5Var = new dc5(sg5Var, wl5.b(sg5Var), false);
        i75 i75Var = new i75();
        while (true) {
            bh5 bh5VarH = dc5Var.h();
            if (bh5VarH == null) {
                return i75Var;
            }
            i75Var.f22122a.addElement(bh5VarH);
        }
    }

    public bh5 h() {
        int i = read();
        if (i <= 0) {
            if (i != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iW = w(this, i);
        boolean z = (i & 32) != 0;
        int iB = b(this, this.f20095a);
        if (iB >= 0) {
            try {
                return m(i, iW, iB);
            } catch (IllegalArgumentException e) {
                throw new ASN1Exception("corrupted stream detected", e);
            }
        }
        if (!z) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        xl5 xl5Var = new xl5(new wh5(this, this.f20095a), this.f20095a);
        if ((i & 64) != 0) {
            return new xw4(iW, xl5Var.c());
        }
        if ((i & 128) != 0) {
            return xl5Var.b(true, iW);
        }
        if (iW != 4) {
            if (iW == 8) {
                try {
                    return new lf5(xl5Var.c());
                } catch (IllegalArgumentException e2) {
                    throw new ASN1Exception(e2.getMessage(), e2);
                }
            }
            if (iW == 16) {
                return new b75(xl5Var.c());
            }
            if (iW == 17) {
                return new l95(xl5Var.c());
            }
            throw new IOException("unknown BER object encountered");
        }
        jd5 jd5Var = new jd5(xl5Var);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i2 = jd5Var.read(bArr, 0, 4096);
            if (i2 < 0) {
                return new z45(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public bh5 m(int i, int i2, int i3) throws IOException {
        boolean z = (i & 32) != 0;
        sg5 sg5Var = new sg5(this, i3);
        if ((i & 64) != 0) {
            return new sd5(z, i2, sg5Var.q());
        }
        if ((i & 128) != 0) {
            return new xl5(sg5Var, wl5.b(sg5Var)).b(z, i2);
        }
        if (!z) {
            return q(i2, sg5Var, this.f20097c);
        }
        if (i2 == 4) {
            i75 i75VarD = d(sg5Var);
            int size = i75VarD.f22122a.size();
            xe5[] xe5VarArr = new xe5[size];
            for (int i4 = 0; i4 != size; i4++) {
                xe5VarArr[i4] = (xe5) i75VarD.b(i4);
            }
            return new z45(xe5VarArr);
        }
        if (i2 == 8) {
            return new lf5(d(sg5Var));
        }
        if (i2 == 16) {
            if (this.f20096b) {
                return new rj5(sg5Var.q());
            }
            i75 i75VarD2 = d(sg5Var);
            xh5 xh5Var = wg5.f27413a;
            return i75VarD2.f22122a.size() < 1 ? wg5.f27413a : new ne5(i75VarD2);
        }
        if (i2 == 17) {
            i75 i75VarD3 = d(sg5Var);
            xh5 xh5Var2 = wg5.f27413a;
            return i75VarD3.f22122a.size() < 1 ? wg5.f27414b : new ve5(i75VarD3);
        }
        throw new IOException("unknown tag " + i2 + " encountered");
    }

    public dc5(byte[] bArr, boolean z) {
        this(new ByteArrayInputStream(bArr), bArr.length, z);
    }

    public dc5(InputStream inputStream, int i) {
        this(inputStream, i, false);
    }

    public dc5(InputStream inputStream, int i, boolean z) {
        super(inputStream);
        this.f20095a = i;
        this.f20096b = z;
        this.f20097c = new byte[11][];
    }
}
