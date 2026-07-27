package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1Exception;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class ch5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f2492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f2494c = new byte[11][];

    public ch5(InputStream inputStream, int i) {
        this.f2492a = inputStream;
        this.f2493b = i;
    }

    public wx4 a() throws IOException {
        int i = this.f2492a.read();
        if (i == -1) {
            return null;
        }
        InputStream inputStream = this.f2492a;
        if (inputStream instanceof zc5) {
            zc5 zc5Var = (zc5) inputStream;
            zc5Var.f = false;
            zc5Var.b();
        }
        int iW = o65.w(this.f2492a, i);
        boolean z = (i & 32) != 0;
        int iB = o65.b(this.f2492a, this.f2493b);
        if (iB < 0) {
            if (!z) {
                throw new IOException("indefinite length primitive encoding encountered");
            }
            ch5 ch5Var = new ch5(new zc5(this.f2492a, this.f2493b), this.f2493b);
            if ((i & 64) != 0) {
                return new yl5(iW, ch5Var);
            }
            if ((i & 128) != 0) {
                return new c75(true, iW, ch5Var);
            }
            if (iW == 4) {
                return new ht4(ch5Var);
            }
            if (iW == 8) {
                return new kd5(ch5Var);
            }
            if (iW == 16) {
                return new e25(ch5Var);
            }
            if (iW == 17) {
                return new b55(ch5Var);
            }
            StringBuilder sbA = ko4.a("unknown BER object encountered: 0x");
            sbA.append(Integer.toHexString(iW));
            throw new ASN1Exception(sbA.toString());
        }
        jb5 jb5Var = new jb5(this.f2492a, iB);
        if ((i & 64) != 0) {
            return new m95(z, iW, jb5Var.q());
        }
        if ((i & 128) != 0) {
            return new c75(z, iW, new ch5(jb5Var, ue5.b(jb5Var)));
        }
        if (!z) {
            if (iW == 4) {
                return new uh5(jb5Var);
            }
            try {
                return o65.q(iW, jb5Var, this.f2494c);
            } catch (IllegalArgumentException e) {
                throw new ASN1Exception("corrupted stream detected", e);
            }
        }
        if (iW == 4) {
            return new ht4(new ch5(jb5Var, ue5.b(jb5Var)));
        }
        if (iW == 8) {
            return new kd5(new ch5(jb5Var, ue5.b(jb5Var)));
        }
        if (iW == 16) {
            return new ul5(new ch5(jb5Var, ue5.b(jb5Var)));
        }
        if (iW == 17) {
            return new un4(new ch5(jb5Var, ue5.b(jb5Var)));
        }
        throw new IOException("unknown tag " + iW + " encountered");
    }

    public vd5 b(boolean z, int i) throws IOException {
        if (!z) {
            return new ax4(false, i, new xg5(((jb5) this.f2492a).q()));
        }
        q25 q25VarC = c();
        if (this.f2492a instanceof zc5) {
            if (q25VarC.f25443a.size() == 1) {
                return new d65(true, i, q25VarC.b(0));
            }
            yw4 yw4Var = dm5.f20215a;
            return new d65(false, i, q25VarC.f25443a.size() < 1 ? dm5.f20215a : new yw4(q25VarC));
        }
        if (q25VarC.f25443a.size() == 1) {
            return new ax4(true, i, q25VarC.b(0));
        }
        pe5 pe5Var = rd5.f25886a;
        return new ax4(false, i, q25VarC.f25443a.size() < 1 ? rd5.f25886a : new e75(q25VarC));
    }

    public q25 c() throws IOException {
        q25 q25Var = new q25();
        while (true) {
            wx4 wx4VarA = a();
            if (wx4VarA == null) {
                return q25Var;
            }
            q25Var.f25443a.addElement(wx4VarA instanceof bc5 ? ((bc5) wx4VarA).d() : wx4VarA.b());
        }
    }
}
