package com.bykv.vk.openvk.component.video.j.xt;

import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    public final j cw;
    public final cw j;
    public final List<xt> xt;

    static final class cw {
        final String cw;
        final String j;
        final String xt;

        private cw(String str, String str2, String str3) {
            this.j = str;
            this.xt = str2;
            this.cw = str3;
        }

        static cw j(String str) throws r {
            int iIndexOf = str.indexOf(32);
            if (iIndexOf == -1) {
                throw new r("request line format error, line: ".concat(str));
            }
            int iLastIndexOf = str.lastIndexOf(32);
            if (iLastIndexOf <= iIndexOf) {
                throw new r("request line format error, line: ".concat(str));
            }
            String strTrim = str.substring(0, iIndexOf).trim();
            String strTrim2 = str.substring(iIndexOf + 1, iLastIndexOf).trim();
            String strTrim3 = str.substring(iLastIndexOf + 1).trim();
            if (strTrim.length() == 0 || strTrim2.length() == 0 || strTrim3.length() == 0) {
                throw new r("request line format error, line: ".concat(str));
            }
            return new cw(strTrim, strTrim2, strTrim3);
        }

        public String toString() {
            return "RequestLine{method='" + this.j + "', path='" + this.xt + "', version='" + this.cw + "'}";
        }
    }

    static final class j {
        final List<String> ae;
        final String cw;
        final int j;
        final String m;
        final int r;
        final int up;
        final String xt;

        private j(int i, String str, String str2, int i2, int i3, String str3, List<String> list) {
            this.j = i;
            this.xt = str;
            this.cw = str2;
            this.r = i2;
            this.up = i3;
            this.m = str3;
            this.ae = list;
        }

        static j j(cw cwVar, List<xt> list) throws r {
            String str;
            int i;
            int i2;
            int iIndexOf = cwVar.xt.indexOf("?");
            if (iIndexOf == -1) {
                throw new r("path format error, path: " + cwVar.xt);
            }
            ArrayList arrayList = new ArrayList();
            String str2 = null;
            String strDecode = null;
            String strDecode2 = null;
            int i3 = 0;
            for (String str3 : cwVar.xt.substring(iIndexOf + 1).split("&")) {
                String[] strArrSplit = str3.split(ContainerUtils.KEY_VALUE_DELIMITER);
                if (strArrSplit.length == 2) {
                    if ("rk".equals(strArrSplit[0])) {
                        strDecode = Uri.decode(strArrSplit[1]);
                    } else if ("k".equals(strArrSplit[0])) {
                        strDecode2 = Uri.decode(strArrSplit[1]);
                    } else if (strArrSplit[0].startsWith(bt.aF)) {
                        arrayList.add(Uri.decode(strArrSplit[1]));
                    } else if ("f".equals(strArrSplit[0]) && com.bykv.vk.openvk.component.video.j.cw.j.xt(strArrSplit[1]) == 1) {
                        i3 = 1;
                    }
                }
            }
            if (TextUtils.isEmpty(strDecode) || TextUtils.isEmpty(strDecode2)) {
                throw new r("rawKey or key is empty, path: " + cwVar.xt);
            }
            if (list != null) {
                i2 = 0;
                int i4 = 0;
                for (xt xtVar : list) {
                    if (xtVar != null && Headers.KEY_RANGE.equalsIgnoreCase(xtVar.j)) {
                        int iIndexOf2 = xtVar.xt.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
                        if (iIndexOf2 == -1) {
                            throw new r("Range format error, Range: " + xtVar.xt);
                        }
                        if (!"bytes".equalsIgnoreCase(xtVar.xt.substring(0, iIndexOf2).trim())) {
                            throw new r("Range format error, Range: " + xtVar.xt);
                        }
                        String strSubstring = xtVar.xt.substring(iIndexOf2 + 1);
                        if (strSubstring.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                            throw new r("Range format error, Range: " + xtVar.xt);
                        }
                        int iIndexOf3 = strSubstring.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        if (iIndexOf3 == -1) {
                            throw new r("Range format error, Range: " + xtVar.xt);
                        }
                        String strTrim = strSubstring.substring(0, iIndexOf3).trim();
                        String strTrim2 = strSubstring.substring(iIndexOf3 + 1).trim();
                        try {
                            if (strTrim.length() > 0) {
                                i2 = Integer.parseInt(strTrim);
                            }
                            if (strTrim2.length() > 0 && i2 > (i4 = Integer.parseInt(strTrim2))) {
                                throw new r("Range format error, Range: " + xtVar.xt);
                            }
                            str2 = xtVar.xt;
                        } catch (NumberFormatException unused) {
                            throw new r("Range format error, Range: " + xtVar.xt);
                        }
                    }
                }
                i = i4;
                str = str2;
            } else {
                str = null;
                i = 0;
                i2 = 0;
            }
            if (!arrayList.isEmpty()) {
                return new j(i3, strDecode, strDecode2, i2, i, str, arrayList);
            }
            throw new r("no url found: path: " + cwVar.xt);
        }

        public String toString() {
            return "Extra{flag=" + this.j + ", rawKey='" + this.xt + "', key='" + this.cw + "', from=" + this.r + ", to=" + this.up + ", urls=" + this.ae + '}';
        }
    }

    static final class r extends Exception {
        r(String str) {
            super(str);
        }
    }

    public static final class xt {
        public final String j;
        public final String xt;

        public xt(String str, String str2) {
            this.j = str;
            this.xt = str2;
        }

        static xt j(String str) throws r {
            int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR);
            if (iIndexOf == -1) {
                throw new r("request header format error, header: ".concat(str));
            }
            String strTrim = str.substring(0, iIndexOf).trim();
            String strTrim2 = str.substring(iIndexOf + 1).trim();
            if (strTrim.length() == 0 || strTrim2.length() == 0) {
                throw new r("request header format error, header: ".concat(str));
            }
            return new xt(strTrim, strTrim2);
        }

        public String toString() {
            return "Header{name='" + this.j + "', value='" + this.xt + "'}";
        }
    }

    public g(cw cwVar, List<xt> list, j jVar) {
        this.j = cwVar;
        this.xt = list;
        this.cw = jVar;
    }

    public static g j(InputStream inputStream) throws r, IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, com.bykv.vk.openvk.component.video.j.cw.j.j));
        ArrayList arrayList = new ArrayList();
        cw cwVarJ = null;
        while (true) {
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                break;
            }
            String strTrim = line.trim();
            if (cwVarJ == null) {
                cwVarJ = cw.j(strTrim);
            } else {
                arrayList.add(xt.j(strTrim));
            }
        }
        if (cwVarJ != null) {
            return new g(cwVarJ, arrayList, j.j(cwVarJ, arrayList));
        }
        throw new r("request line is null");
    }

    public String toString() {
        return "Request{requestLine=" + this.j + ", headers=" + this.xt + ", extra=" + this.cw + '}';
    }

    static String j(String str, String str2, List<String> list) {
        StringBuilder sb = new StringBuilder(512);
        String strJ = null;
        do {
            if (strJ != null) {
                if (list.size() == 1) {
                    return null;
                }
                list.remove(list.size() - 1);
            }
            strJ = j(sb, str, str2, list);
        } while (strJ.length() > 3072);
        return strJ;
    }

    private static String j(StringBuilder sb, String str, String str2, List<String> list) {
        sb.delete(0, sb.length());
        sb.append("rk=");
        sb.append(Uri.encode(str));
        sb.append("&k=");
        sb.append(Uri.encode(str2));
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append("&u");
            sb.append(i);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(Uri.encode(list.get(i)));
        }
        return sb.toString();
    }
}
