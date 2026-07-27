package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1ParsingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class ht4 implements bd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ch5 f21991a;

    public ht4(ch5 ch5Var) {
        this.f21991a = ch5Var;
    }

    @Override // defpackage.bd5
    public InputStream a() {
        return new r75(this.f21991a);
    }

    @Override // defpackage.wx4
    public vd5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new ASN1ParsingException(bp4.a(e, ko4.a("IOException converting stream to byte array: ")), e);
        }
    }

    @Override // defpackage.bc5
    public vd5 d() throws IOException {
        InputStream inputStreamA = a();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[512];
        while (true) {
            int i = inputStreamA.read(bArr, 0, 512);
            if (i < 0) {
                return new pn4(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }
}
