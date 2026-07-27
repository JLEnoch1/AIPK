package com.icinfo.jcajce.provider.asymmetric.x509;

import com.bouncycastle.util.a;
import defpackage.jo4;
import defpackage.me5;
import defpackage.ox4;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.security.cert.CertPath;
import java.security.cert.CertificateEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public class PKIXCertPath extends CertPath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f12971a;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PkiPath");
        arrayList.add("PEM");
        arrayList.add("PKCS7");
        f12971a = Collections.unmodifiableList(arrayList);
    }

    @Override // java.security.cert.CertPath
    public List getCertificates() {
        return Collections.unmodifiableList(new ArrayList((Collection) null));
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded() {
        Iterator encodings = getEncodings();
        if (!encodings.hasNext()) {
            return null;
        }
        Object next = encodings.next();
        if (next instanceof String) {
            return getEncoded((String) next);
        }
        return null;
    }

    @Override // java.security.cert.CertPath
    public Iterator getEncodings() {
        return f12971a.iterator();
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded(String str) throws CertificateEncodingException {
        if (!str.equalsIgnoreCase("PkiPath")) {
            if (!str.equalsIgnoreCase("PKCS7")) {
                if (str.equalsIgnoreCase("PEM")) {
                    new jo4(new OutputStreamWriter(new ByteArrayOutputStream()));
                    try {
                        throw null;
                    } catch (Exception unused) {
                        throw new CertificateEncodingException("can't encode certificate for PEM encoded path");
                    }
                }
                throw new CertificateEncodingException(a.a("unsupported encoding: ", str));
            }
            me5 me5Var = ox4.f25074a;
            new Vector();
            throw null;
        }
        new Vector();
        throw null;
    }
}
