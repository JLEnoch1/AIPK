package com.bytedance.sdk.component.cw.xt;

import com.xiaomi.mipush.sdk.Constants;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes2.dex */
public final class ae {
    public static final ae j = new j().j();
    private final com.bytedance.sdk.component.cw.xt.j.g.cw cw;
    private final Set<xt> xt;

    public static final class j {
        private final List<xt> j = new ArrayList();

        public ae j() {
            return new ae(new LinkedHashSet(this.j), null);
        }
    }

    static final class xt {
        final String cw;
        final String j;
        final com.bytedance.sdk.component.cw.j.m r;
        final String xt;

        public boolean equals(Object obj) {
            if (!(obj instanceof xt)) {
                return false;
            }
            xt xtVar = (xt) obj;
            return this.j.equals(xtVar.j) && this.cw.equals(xtVar.cw) && this.r.equals(xtVar.r);
        }

        public int hashCode() {
            return ((((this.j.hashCode() + 527) * 31) + this.cw.hashCode()) * 31) + this.r.hashCode();
        }

        boolean j(String str) {
            if (!this.j.startsWith("*.")) {
                return str.equals(this.xt);
            }
            int iIndexOf = str.indexOf(46);
            if ((str.length() - iIndexOf) - 1 != this.xt.length()) {
                return false;
            }
            String str2 = this.xt;
            return str.regionMatches(false, iIndexOf + 1, str2, 0, str2.length());
        }

        public String toString() {
            return this.cw + this.r.xt();
        }
    }

    ae(Set<xt> set, com.bytedance.sdk.component.cw.xt.j.g.cw cwVar) {
        this.xt = set;
        this.cw = cwVar;
    }

    static com.bytedance.sdk.component.cw.j.m xt(X509Certificate x509Certificate) {
        return com.bytedance.sdk.component.cw.j.m.j(x509Certificate.getPublicKey().getEncoded()).r();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ae)) {
            return false;
        }
        ae aeVar = (ae) obj;
        return com.bytedance.sdk.component.cw.xt.j.cw.j(this.cw, aeVar.cw) && this.xt.equals(aeVar.xt);
    }

    public int hashCode() {
        com.bytedance.sdk.component.cw.xt.j.g.cw cwVar = this.cw;
        return ((cwVar != null ? cwVar.hashCode() : 0) * 31) + this.xt.hashCode();
    }

    public void j(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<xt> listJ = j(str);
        if (listJ.isEmpty()) {
            return;
        }
        com.bytedance.sdk.component.cw.xt.j.g.cw cwVar = this.cw;
        if (cwVar != null) {
            list = cwVar.j(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i);
            int size2 = listJ.size();
            com.bytedance.sdk.component.cw.j.m mVarXt = null;
            com.bytedance.sdk.component.cw.j.m mVarJ = null;
            for (int i2 = 0; i2 < size2; i2++) {
                xt xtVar = listJ.get(i2);
                if (xtVar.cw.equals("sha256/")) {
                    if (mVarXt == null) {
                        mVarXt = xt(x509Certificate);
                    }
                    if (xtVar.r.equals(mVarXt)) {
                        return;
                    }
                } else {
                    if (!xtVar.cw.equals("sha1/")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + xtVar.cw);
                    }
                    if (mVarJ == null) {
                        mVarJ = j(x509Certificate);
                    }
                    if (xtVar.r.equals(mVarJ)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
            sb.append("\n    ");
            sb.append(j((Certificate) x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        int size4 = listJ.size();
        for (int i4 = 0; i4 < size4; i4++) {
            xt xtVar2 = listJ.get(i4);
            sb.append("\n    ");
            sb.append(xtVar2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    List<xt> j(String str) {
        List<xt> listEmptyList = Collections.emptyList();
        for (xt xtVar : this.xt) {
            if (xtVar.j(str)) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList<>();
                }
                listEmptyList.add(xtVar);
            }
        }
        return listEmptyList;
    }

    ae j(com.bytedance.sdk.component.cw.xt.j.g.cw cwVar) {
        return com.bytedance.sdk.component.cw.xt.j.cw.j(this.cw, cwVar) ? this : new ae(this.xt, cwVar);
    }

    public static String j(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + xt((X509Certificate) certificate).xt();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    static com.bytedance.sdk.component.cw.j.m j(X509Certificate x509Certificate) {
        return com.bytedance.sdk.component.cw.j.m.j(x509Certificate.getPublicKey().getEncoded()).cw();
    }
}
