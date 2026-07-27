package defpackage;

import com.icinfo.asn1.ASN1Exception;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class xl5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f27805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f27807c = new byte[11][];

    public xl5(InputStream inputStream, int i) {
        this.f27805a = inputStream;
        this.f27806b = i;
    }

    public l65 a() throws IOException {
        int i = this.f27805a.read();
        if (i == -1) {
            return null;
        }
        InputStream inputStream = this.f27805a;
        if (inputStream instanceof wh5) {
            wh5 wh5Var = (wh5) inputStream;
            wh5Var.f = false;
            wh5Var.b();
        }
        int iW = dc5.w(this.f27805a, i);
        boolean z = (i & 32) != 0;
        int iB = dc5.b(this.f27805a, this.f27806b);
        if (iB < 0) {
            if (!z) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            xl5 xl5Var = new xl5(new wh5(this.f27805a, this.f27806b), this.f27806b);
            if ((i & 64) != 0) {
                return new d25(iW, xl5Var);
            }
            if ((i & 128) != 0) {
                return new nc5(true, iW, xl5Var);
            }
            if (iW == 4) {
                return new c65(xl5Var);
            }
            if (iW == 8) {
                return new og5(xl5Var);
            }
            if (iW == 16) {
                return new q75(xl5Var);
            }
            if (iW == 17) {
                return new fb5(xl5Var);
            }
            StringBuilder sbA = ko4.a("unknown BER object encountered: 0x");
            sbA.append(Integer.toHexString(iW));
            throw new ASN1Exception(sbA.toString());
        }
        sg5 sg5Var = new sg5(this.f27805a, iB);
        if ((i & 64) != 0) {
            return new sd5(z, iW, sg5Var.q());
        }
        if ((i & 128) != 0) {
            return new nc5(z, iW, new xl5(sg5Var, wl5.b(sg5Var)));
        }
        if (!z) {
            if (iW == 4) {
                return new tn4(sg5Var);
            }
            try {
                return dc5.q(iW, sg5Var, this.f27807c);
            } catch (IllegalArgumentException e) {
                throw new ASN1Exception("corrupted stream detected", e);
            }
        }
        if (iW == 4) {
            return new c65(new xl5(sg5Var, wl5.b(sg5Var)));
        }
        if (iW == 8) {
            return new og5(new xl5(sg5Var, wl5.b(sg5Var)));
        }
        if (iW == 16) {
            return new p35(new xl5(sg5Var, wl5.b(sg5Var)));
        }
        if (iW == 17) {
            return new k65(new xl5(sg5Var, wl5.b(sg5Var)));
        }
        throw new IOException("unknown tag " + iW + " encountered");
    }

    public bh5 b(boolean z, int i) throws IOException {
        if (!z) {
            return new t75(false, i, new am5(((sg5) this.f27805a).q()));
        }
        i75 i75VarC = c();
        if (this.f27805a instanceof wh5) {
            if (i75VarC.f22122a.size() == 1) {
                return new yb5(true, i, i75VarC.b(0));
            }
            b75 b75Var = l35.f23799a;
            return new yb5(false, i, i75VarC.f22122a.size() < 1 ? l35.f23799a : new b75(i75VarC));
        }
        if (i75VarC.f22122a.size() == 1) {
            return new t75(true, i, i75VarC.b(0));
        }
        xh5 xh5Var = wg5.f27413a;
        return new t75(false, i, i75VarC.f22122a.size() < 1 ? wg5.f27413a : new ne5(i75VarC));
    }

    public i75 c() throws IOException {
        i75 i75Var = new i75();
        while (true) {
            l65 l65VarA = a();
            if (l65VarA == null) {
                return i75Var;
            }
            if (l65VarA instanceof zg5) {
                i75Var.f22122a.addElement(((zg5) l65VarA).d());
            } else {
                i75Var.f22122a.addElement(l65VarA.b());
            }
        }
    }
}
