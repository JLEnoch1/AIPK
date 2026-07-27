package com.netease.nimlib.net.a.c;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import anet.channel.util.HttpConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.d.g;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.ServerAddresses;
import com.netease.nimlib.sdk.misc.model.LogDesensitizationConfig;
import com.netease.nimlib.sdk.misc.model.NosConfig;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.contains("{bucket}") && str.contains("{object}");
    }

    @NonNull
    private static Pair<String, Boolean> b(String str) {
        Boolean bool = Boolean.FALSE;
        Pair<String, Boolean> pair = new Pair<>(str, bool);
        NosConfig nosConfigK = com.netease.nimlib.e.k();
        if (nosConfigK == null || !nosConfigK.isValid()) {
            com.netease.nimlib.log.c.b.a.d("NOS", "cancel replacing by cdn, download config is not valid");
            return pair;
        }
        String cdnDomain = nosConfigK.getCdnDomain();
        try {
            URL url = new URL(str);
            Boolean boolA = a(url, nosConfigK.getObjectNamePrefix());
            if (boolA == null) {
                com.netease.nimlib.log.c.b.a.d("NOS", "failed to replace by cdn, can not tell the place of bucket");
                return pair;
            }
            String strDecode = URLDecoder.decode(url.getProtocol());
            StringBuilder sb = new StringBuilder();
            sb.append(strDecode);
            sb.append(HttpConstant.SCHEME_SPLIT);
            sb.append(cdnDomain);
            String file = url.getFile();
            if (!bool.equals(boolA)) {
                sb.append(file);
                return new Pair<>(sb.toString(), Boolean.TRUE);
            }
            int length = file.length();
            for (int i = 1; i < length; i++) {
                if (file.charAt(i) == '/') {
                    sb.append(file.substring(i));
                    return new Pair<>(sb.toString(), Boolean.TRUE);
                }
            }
            com.netease.nimlib.log.c.b.a.d("NOS", "failed to replace by cdn, can not separate bucket and object from the file: " + file);
            return pair;
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("NOS", "replace by cdn error", th);
            return pair;
        }
    }

    private static String c(String str) {
        String strK = g.k();
        return (str.contains("nos.netease.com") && a(strK)) ? b(str, "nos.netease.com", strK) : str;
    }

    private static String d(@NonNull String str) {
        String str2;
        ServerAddresses serverAddressesI = com.netease.nimlib.c.i();
        if (serverAddressesI == null) {
            return str;
        }
        HashSet hashSet = new HashSet();
        if (!f.c((Collection) serverAddressesI.nosDownloadSet)) {
            hashSet.addAll(serverAddressesI.nosDownloadSet);
        }
        if (!TextUtils.isEmpty(serverAddressesI.nosDownload)) {
            hashSet.add(serverAddressesI.nosDownload);
        }
        hashSet.add("nos.netease.com");
        hashSet.add("nosdn.netease.im");
        hashSet.add("nosdn.127.net");
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                str2 = "";
                break;
            }
            str2 = (String) it.next();
            if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
                break;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String strM = g.m();
        if (TextUtils.isEmpty(strM)) {
            return str;
        }
        if (strM.contains("{bucket}") && strM.contains("{object}")) {
            return b(str, str2, strM);
        }
        try {
            String strSubstring = str.substring(0, str.indexOf(HXBridgeUtil.SPLIT_MARK, str.indexOf(HttpConstant.SCHEME_SPLIT) + 3));
            if (strSubstring.endsWith(str2)) {
                return str.replace(strSubstring, strM);
            }
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.f("NOS", "replace host error, url=" + com.netease.nimlib.log.b.a.a(str, com.netease.nimlib.c.f().logDesensitizationConfig) + ", host=" + strM);
            e.printStackTrace();
        }
        return str;
    }

    static String a(String str, String str2, String str3) {
        return str.replace("{bucket}", str2).replace("{object}", str3);
    }

    static String a(@NonNull String str, String str2) {
        LogDesensitizationConfig logDesensitizationConfig = com.netease.nimlib.c.f().logDesensitizationConfig;
        com.netease.nimlib.log.c.b.a.d("NOS", String.format("to replace url, origin url is %s short url is %s", com.netease.nimlib.log.b.a.a(str, logDesensitizationConfig), com.netease.nimlib.log.b.a.a(str2, logDesensitizationConfig)));
        ServerAddresses serverAddressesI = com.netease.nimlib.c.i();
        if ((serverAddressesI == null || serverAddressesI.nosCdnEnable) && TextUtils.isEmpty(str2)) {
            Pair<String, Boolean> pairB = b(str);
            if (Boolean.TRUE.equals(pairB.second)) {
                com.netease.nimlib.log.c.b.a.d("NOS", String.format("replace by cdn, replaced url is %s", com.netease.nimlib.log.b.a.a((String) pairB.first, logDesensitizationConfig)));
                return (String) pairB.first;
            }
        }
        String strD = d(str);
        return !str.equals(strD) ? strD : c(str);
    }

    @Nullable
    private static Boolean a(@NonNull URL url, String str) {
        String strDecode = URLDecoder.decode(url.getPath());
        URLDecoder.decode(url.getAuthority());
        if (!TextUtils.isEmpty(strDecode) && !TextUtils.isEmpty(str)) {
            int iIndexOf = strDecode.indexOf(str);
            if (iIndexOf == 0 || (iIndexOf == 1 && strDecode.charAt(0) == '/')) {
                return Boolean.TRUE;
            }
            if (iIndexOf > 1) {
                return Boolean.FALSE;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String b(java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String[] r6 = b(r5, r6)
            if (r6 == 0) goto Lac
            int r0 = r6.length
            r1 = 3
            if (r0 == r1) goto Lc
            goto Lac
        Lc:
            r0 = 0
            r0 = r6[r0]
            r1 = 1
            r2 = r6[r1]
            r3 = 2
            r6 = r6[r3]
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 != 0) goto Lac
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto Lac
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 != 0) goto Lac
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r0 = "://"
            r4.append(r0)
            java.lang.String r0 = "{bucket}"
            java.lang.String r7 = r7.replace(r0, r2)
            java.lang.String r0 = "{object}"
            java.lang.String r6 = r7.replace(r0, r6)
            r4.append(r6)
            java.lang.String r6 = r4.toString()
            java.lang.String r7 = "?"
            boolean r0 = r5.contains(r7)
            if (r0 == 0) goto L5b
            java.lang.String r0 = "\\?"
            java.lang.String[] r0 = r5.split(r0)
            int r2 = r0.length
            if (r2 != r3) goto L5b
            r0 = r0[r1]
            goto L5d
        L5b:
            java.lang.String r0 = ""
        L5d:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L75
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            r1.append(r7)
            r1.append(r0)
            java.lang.String r6 = r1.toString()
        L75:
            com.netease.nimlib.sdk.SDKOptions r7 = com.netease.nimlib.c.f()
            com.netease.nimlib.sdk.misc.model.LogDesensitizationConfig r7 = r7.logDesensitizationConfig
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "replace host for cdn, src url ="
            r0.append(r1)
            java.lang.String r5 = com.netease.nimlib.log.b.a.a(r5, r7)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            com.netease.nimlib.log.b.a(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "replace host for cdn, dest url ="
            r5.append(r0)
            java.lang.String r7 = com.netease.nimlib.log.b.a.a(r6, r7)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            com.netease.nimlib.log.b.a(r5)
            return r6
        Lac:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.net.a.c.c.b(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    private static String[] b(String str, String str2) {
        String strSubstring;
        String strSubstring2;
        try {
            URL url = new URL(str);
            String strDecode = URLDecoder.decode(url.getProtocol());
            String strDecode2 = URLDecoder.decode(url.getAuthority());
            String strDecode3 = URLDecoder.decode(url.getPath());
            if (strDecode2.startsWith(str2)) {
                int iIndexOf = strDecode3.indexOf(HXBridgeUtil.SPLIT_MARK, 1);
                strSubstring = strDecode3.substring(1, iIndexOf);
                strSubstring2 = strDecode3.substring(iIndexOf + 1);
            } else {
                int length = strDecode2.length();
                int i = 0;
                while (true) {
                    if (i < length) {
                        char cCharAt = strDecode2.charAt(i);
                        if ((cCharAt > 'z' || cCharAt < 'a') && (cCharAt > 'Z' || cCharAt < 'A')) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                strSubstring = i < 0 ? "" : strDecode2.substring(0, i);
                strSubstring2 = strDecode3.substring(1);
            }
            return new String[]{strDecode, strSubstring, strSubstring2};
        } catch (Throwable th) {
            com.netease.nimlib.log.b.a("extract protocol bucket object error, e=" + th.getMessage());
            th.printStackTrace();
            return null;
        }
    }
}
