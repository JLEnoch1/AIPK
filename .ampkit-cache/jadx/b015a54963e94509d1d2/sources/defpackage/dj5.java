package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class dj5 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dc5 f20191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f20192b = a();

    public dj5(byte[] bArr) {
        this.f20191a = new dc5(bArr, true);
    }

    public final Object a() {
        try {
            return this.f20191a.h();
        } catch (IOException e) {
            throw new ASN1ParsingException("malformed DER construction: " + e, e);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f20192b != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f20192b;
        this.f20192b = a();
        return obj;
    }
}
