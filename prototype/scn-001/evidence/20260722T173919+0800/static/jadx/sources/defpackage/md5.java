package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1ParsingException;
import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes6.dex */
public class md5 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o65 f24176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f24177b = a();

    public md5(byte[] bArr) {
        this.f24176a = new o65(bArr, true);
    }

    public final Object a() {
        try {
            return this.f24176a.h();
        } catch (IOException e) {
            throw new ASN1ParsingException("malformed DER construction: " + e, e);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f24177b != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f24177b;
        this.f24177b = a();
        return obj;
    }
}
