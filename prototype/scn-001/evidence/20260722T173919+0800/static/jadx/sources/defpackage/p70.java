package defpackage;

import android.net.Uri;
import android.util.Base64;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class p70 extends cw1 {
    public p70(dy2 dy2Var) {
        super(ps.a(), dy2Var);
    }

    static byte[] f(String str) {
        kz2.b(str.substring(0, 5).equals("data:"));
        int iIndexOf = str.indexOf(44);
        String strSubstring = str.substring(iIndexOf + 1, str.length());
        return g(str.substring(0, iIndexOf)) ? Base64.decode(strSubstring, 0) : Uri.decode(strSubstring).getBytes();
    }

    static boolean g(String str) {
        if (!str.contains(";")) {
            return false;
        }
        return str.split(";")[r2.length - 1].equals("base64");
    }

    @Override // defpackage.cw1
    protected io0 c(ImageRequest imageRequest) throws IOException {
        byte[] bArrF = f(imageRequest.o().toString());
        return b(new ByteArrayInputStream(bArrF), bArrF.length);
    }

    @Override // defpackage.cw1
    protected String e() {
        return "DataFetchProducer";
    }
}
