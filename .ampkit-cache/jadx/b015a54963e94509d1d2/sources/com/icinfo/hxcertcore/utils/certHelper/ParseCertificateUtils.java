package com.icinfo.hxcertcore.utils.certHelper;

import android.text.TextUtils;
import android.util.Base64;
import com.bouncycastle.util.encoders.Hex;
import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.bouncycastle.jce.provider.BouncyCastleProvider;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.o65;
import defpackage.ue5;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.Security;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ParseCertificateUtils {
    public static CertificateInfo a(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        new HashMap();
        Security.addProvider(new BouncyCastleProvider());
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
            return b((X509Certificate) certificateFactory.generateCertificate(new o65(byteArrayInputStream, ue5.b(byteArrayInputStream), false)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static CertificateInfo b(X509Certificate x509Certificate) throws Exception {
        String str;
        String str2;
        String str3;
        String name = x509Certificate.getIssuerDN().getName();
        String name2 = x509Certificate.getSubjectDN().getName();
        x509Certificate.getSubjectUniqueID();
        Date notBefore = x509Certificate.getNotBefore();
        if (notBefore != null) {
            try {
                str = new SimpleDateFormat("yyyy-MM-dd").format(notBefore);
            } catch (Exception unused) {
                str = "";
            }
        } else {
            str = "";
        }
        Date notAfter = x509Certificate.getNotAfter();
        if (notAfter != null) {
            try {
                str2 = new SimpleDateFormat("yyyy-MM-dd").format(notAfter);
            } catch (Exception unused2) {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        Map<String, String> mapC = c(name, Constants.ACCEPT_TIME_SEPARATOR_SP, ContainerUtils.KEY_VALUE_DELIMITER);
        if (mapC == null) {
            throw new Exception("issuer 解析失败！无法判断证书颁发者信息！");
        }
        CertificateInfo certificateInfo = new CertificateInfo();
        String str4 = mapC.get("CN");
        String string = null;
        String string2 = str4 != null ? str4.toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        certificateInfo.f12962a = x509Certificate.getSerialNumber().toString(16).toUpperCase();
        certificateInfo.f12963b = name;
        Map<String, String> mapC2 = c(name2, Constants.ACCEPT_TIME_SEPARATOR_SP, ContainerUtils.KEY_VALUE_DELIMITER);
        if (mapC2 != null && (str3 = mapC2.get("CN")) != null) {
            string = str3.toString();
        }
        certificateInfo.f12964c = string != null ? string : "";
        certificateInfo.e = name2;
        certificateInfo.f = str;
        certificateInfo.g = str2;
        certificateInfo.d = string2;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
        messageDigest.update(x509Certificate.getEncoded());
        Hex.toHexString(messageDigest.digest());
        return certificateInfo;
    }

    public static Map<String, String> c(String str, String str2, String str3) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = Constants.ACCEPT_TIME_SEPARATOR_SP;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = ContainerUtils.KEY_VALUE_DELIMITER;
        }
        for (String str4 : TextUtils.split(str, str2)) {
            String[] strArrSplit = str4.split(str3);
            if (strArrSplit.length == 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            } else if (strArrSplit.length == 1 && str4.length() == str4.indexOf(str3) + 1 && str4.contains(str3)) {
                map.put(strArrSplit[0], null);
            }
        }
        return map;
    }
}
