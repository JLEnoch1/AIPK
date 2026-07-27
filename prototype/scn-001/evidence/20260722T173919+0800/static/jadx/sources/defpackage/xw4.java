package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class xw4 extends hx4 {
    public xw4(int i, i75 i75Var) {
        super(true, i, o(i75Var));
    }

    public static byte[] o(i75 i75Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i != i75Var.f22122a.size(); i++) {
            try {
                byteArrayOutputStream.write(((wd5) i75Var.b(i)).a("BER"));
            } catch (IOException e) {
                throw new ASN1ParsingException("malformed object: " + e, e);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // defpackage.hx4, defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.c(this.f22024a ? 96 : 64, this.f22025b);
        tg5Var.b(128);
        tg5Var.f26490a.write(this.f22026c);
        tg5Var.b(0);
        tg5Var.b(0);
    }
}
