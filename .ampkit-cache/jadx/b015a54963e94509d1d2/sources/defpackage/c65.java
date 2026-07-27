package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class c65 implements vf5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xl5 f2416a;

    public c65(xl5 xl5Var) {
        this.f2416a = xl5Var;
    }

    @Override // defpackage.vf5
    public InputStream a() {
        return new jd5(this.f2416a);
    }

    @Override // defpackage.l65
    public bh5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new ASN1ParsingException(bp4.a(e, ko4.a("IOException converting stream to byte array: ")), e);
        }
    }

    @Override // defpackage.zg5
    public bh5 d() throws IOException {
        InputStream inputStreamA = a();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStreamA.read(bArr, 0, 4096);
            if (i < 0) {
                return new z45(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }
}
