package com.icinfo.bouncycastle.jcajce.provider.asymmetric.x509;

import com.bouncycastle.util.a;
import defpackage.jq4;
import defpackage.lb5;
import defpackage.pp4;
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
    public static final List f12908a;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PkiPath");
        arrayList.add("PEM");
        arrayList.add("PKCS7");
        f12908a = Collections.unmodifiableList(arrayList);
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
    public byte[] getEncoded(String str) throws CertificateEncodingException {
        if (str.equalsIgnoreCase("PkiPath")) {
            new Vector();
            throw null;
        }
        if (str.equalsIgnoreCase("PKCS7")) {
            lb5 lb5Var = jq4.f23147a;
            new Vector();
            throw null;
        }
        if (!str.equalsIgnoreCase("PEM")) {
            throw new CertificateEncodingException(a.a("unsupported encoding: ", str));
        }
        new pp4(new OutputStreamWriter(new ByteArrayOutputStream()));
        try {
            throw null;
        } catch (Exception unused) {
            throw new CertificateEncodingException("can't encode certificate for PEM encoded path");
        }
    }

    @Override // java.security.cert.CertPath
    public Iterator getEncodings() {
        return f12908a.iterator();
    }
}
