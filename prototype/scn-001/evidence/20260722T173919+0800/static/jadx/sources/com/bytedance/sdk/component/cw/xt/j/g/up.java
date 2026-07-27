package com.bytedance.sdk.component.cw.xt.j.g;

import androidx.webkit.ProxyConfig;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes2.dex */
public final class up implements HostnameVerifier {
    public static final up j = new up();

    private up() {
    }

    private boolean cw(String str, X509Certificate x509Certificate) {
        String strJ;
        String lowerCase = str.toLowerCase(Locale.US);
        List<String> listJ = j(x509Certificate, 2);
        int size = listJ.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            if (j(lowerCase, listJ.get(i))) {
                return true;
            }
            i++;
            z = true;
        }
        if (z || (strJ = new r(x509Certificate.getSubjectX500Principal()).j("cn")) == null) {
            return false;
        }
        return j(lowerCase, strJ);
    }

    private boolean xt(String str, X509Certificate x509Certificate) {
        List<String> listJ = j(x509Certificate, 7);
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(listJ.get(i))) {
                return true;
            }
        }
        return false;
    }

    public boolean j(String str, X509Certificate x509Certificate) {
        return com.bytedance.sdk.component.cw.xt.j.cw.cw(str) ? xt(str, x509Certificate) : cw(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return j(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    public static List<String> j(X509Certificate x509Certificate) {
        List<String> listJ = j(x509Certificate, 7);
        List<String> listJ2 = j(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(listJ.size() + listJ2.size());
        arrayList.addAll(listJ);
        arrayList.addAll(listJ2);
        return arrayList;
    }

    private static List<String> j(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    public boolean j(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str + '.';
            }
            if (!str2.endsWith(".")) {
                str2 = str2 + '.';
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains(ProxyConfig.MATCH_ALL_SCHEMES)) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String strSubstring = lowerCase.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }
}
