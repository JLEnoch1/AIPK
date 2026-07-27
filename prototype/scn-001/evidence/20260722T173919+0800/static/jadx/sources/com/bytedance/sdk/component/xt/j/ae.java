package com.bytedance.sdk.component.xt.j;

import anet.channel.util.HttpConstant;
import com.taobao.accs.common.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ae {
    private static final char[] r = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final List<String> ae;
    final int cw;
    private final String g;
    final String j;
    private final String m;
    private final String oq;
    private final List<String> tl;
    private final String up;
    final String xt;

    public static final class j {
        List<String> ae;
        String j;
        final List<String> m;
        String r;
        String tl;
        String xt = "";
        String cw = "";
        int up = -1;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.xt.j.ae$j$j, reason: collision with other inner class name */
        enum EnumC0300j {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public j() {
            ArrayList arrayList = new ArrayList();
            this.m = arrayList;
            arrayList.add("");
        }

        private boolean m(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private boolean up(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        public j cw(String str) {
            if (str != null) {
                return j(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public j j(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.j = "http";
            } else {
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                this.j = "https";
            }
            return this;
        }

        public j query(String str) {
            this.ae = str != null ? ae.xt(ae.j(str, " \"'<>#", false, false, true, true)) : null;
            return this;
        }

        public j r(String str) {
            this.ae = str != null ? ae.xt(ae.j(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.j);
            sb.append(HttpConstant.SCHEME_SPLIT);
            if (!this.xt.isEmpty() || !this.cw.isEmpty()) {
                sb.append(this.xt);
                if (!this.cw.isEmpty()) {
                    sb.append(':');
                    sb.append(this.cw);
                }
                sb.append('@');
            }
            if (this.r.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.r);
                sb.append(']');
            } else {
                sb.append(this.r);
            }
            int iJ = j();
            if (iJ != ae.j(this.j)) {
                sb.append(':');
                sb.append(iJ);
            }
            ae.j(sb, this.m);
            if (this.ae != null) {
                sb.append('?');
                ae.xt(sb, this.ae);
            }
            if (this.tl != null) {
                sb.append('#');
                sb.append(this.tl);
            }
            return sb.toString();
        }

        public j xt(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strUp = up(str, 0, str.length());
            if (strUp != null) {
                this.r = strUp;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        private static String up(String str, int i, int i2) {
            return com.bytedance.sdk.component.xt.j.xt.oq.j(ae.j(str, i, i2, false));
        }

        private void cw() {
            if (this.m.remove(r0.size() - 1).isEmpty() && !this.m.isEmpty()) {
                this.m.set(r0.size() - 1, "");
            } else {
                this.m.add("");
            }
        }

        private static int r(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private static int m(String str, int i, int i2) {
            int i3;
            try {
                i3 = Integer.parseInt(ae.j(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }

        public ae xt() {
            if (this.j != null) {
                if (this.r != null) {
                    return new ae(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private static int cw(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        int j() {
            int i = this.up;
            return i != -1 ? i : ae.j(this.j);
        }

        private j j(String str, boolean z) {
            int i = 0;
            do {
                int iJ = com.bytedance.sdk.component.xt.j.xt.oq.j(str, i, str.length(), "/\\");
                j(str, i, iJ, iJ < str.length(), z);
                i = iJ + 1;
            } while (i <= str.length());
            return this;
        }

        private static int xt(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public j j(String str, String str2) {
            if (str != null) {
                if (this.ae == null) {
                    this.ae = new ArrayList();
                }
                this.ae.add(ae.j(str, " \"'<>#&=", true, false, true, true));
                this.ae.add(str2 != null ? ae.j(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        EnumC0300j j(ae aeVar, String str) {
            int iJ;
            int i;
            int iJ2 = com.bytedance.sdk.component.xt.j.xt.oq.j(str, 0, str.length());
            int iXt = com.bytedance.sdk.component.xt.j.xt.oq.xt(str, iJ2, str.length());
            if (xt(str, iJ2, iXt) != -1) {
                if (str.regionMatches(true, iJ2, "https:", 0, 6)) {
                    this.j = "https";
                    iJ2 += 6;
                } else if (str.regionMatches(true, iJ2, "http:", 0, 5)) {
                    this.j = "http";
                    iJ2 += 5;
                } else {
                    return EnumC0300j.UNSUPPORTED_SCHEME;
                }
            } else if (aeVar != null) {
                this.j = aeVar.j;
            } else {
                return EnumC0300j.MISSING_SCHEME;
            }
            int iCw = cw(str, iJ2, iXt);
            char c2 = '?';
            char c3 = '#';
            if (iCw < 2 && aeVar != null && aeVar.j.equals(this.j)) {
                this.xt = aeVar.xt();
                this.cw = aeVar.cw();
                this.r = aeVar.xt;
                this.up = aeVar.cw;
                this.m.clear();
                this.m.addAll(aeVar.r());
                if (iJ2 == iXt || str.charAt(iJ2) == '#') {
                    r(aeVar.up());
                }
            } else {
                int i2 = iJ2 + iCw;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iJ = com.bytedance.sdk.component.xt.j.xt.oq.j(str, i2, iXt, "@/\\?#");
                    byte bCharAt = iJ != iXt ? str.charAt(iJ) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c3 || bCharAt == 47 || bCharAt == 92 || bCharAt == c2) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z) {
                            int iJ3 = com.bytedance.sdk.component.xt.j.xt.oq.j(str, i2, iJ, ':');
                            i = iJ;
                            String strJ = ae.j(str, i2, iJ3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strJ = this.xt + "%40" + strJ;
                            }
                            this.xt = strJ;
                            if (iJ3 != i) {
                                this.cw = ae.j(str, iJ3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = iJ;
                            this.cw += "%40" + ae.j(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                        c2 = '?';
                        c3 = '#';
                    }
                }
                int iR = r(str, i2, iJ);
                int i3 = iR + 1;
                if (i3 < iJ) {
                    this.r = up(str, i2, iR);
                    int iM = m(str, i3, iJ);
                    this.up = iM;
                    if (iM == -1) {
                        return EnumC0300j.INVALID_PORT;
                    }
                } else {
                    this.r = up(str, i2, iR);
                    this.up = ae.j(this.j);
                }
                if (this.r == null) {
                    return EnumC0300j.INVALID_HOST;
                }
                iJ2 = iJ;
            }
            int iJ4 = com.bytedance.sdk.component.xt.j.xt.oq.j(str, iJ2, iXt, "?#");
            j(str, iJ2, iJ4);
            if (iJ4 < iXt && str.charAt(iJ4) == '?') {
                int iJ5 = com.bytedance.sdk.component.xt.j.xt.oq.j(str, iJ4, iXt, '#');
                this.ae = ae.xt(ae.j(str, iJ4 + 1, iJ5, " \"'<>#", true, false, true, true, null));
                iJ4 = iJ5;
            }
            if (iJ4 < iXt && str.charAt(iJ4) == '#') {
                this.tl = ae.j(str, 1 + iJ4, iXt, "", true, false, false, false, null);
            }
            return EnumC0300j.SUCCESS;
        }

        private void j(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != '/' && cCharAt != '\\') {
                List<String> list = this.m;
                list.set(list.size() - 1, "");
            } else {
                this.m.clear();
                this.m.add("");
                i++;
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = com.bytedance.sdk.component.xt.j.xt.oq.j(str, i3, i2, "/\\");
                boolean z = i < i2;
                j(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        private void j(String str, int i, int i2, boolean z, boolean z2) {
            String strJ = ae.j(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (up(strJ)) {
                return;
            }
            if (m(strJ)) {
                cw();
                return;
            }
            if (this.m.get(r11.size() - 1).isEmpty()) {
                this.m.set(r11.size() - 1, strJ);
            } else {
                this.m.add(strJ);
            }
            if (z) {
                this.m.add("");
            }
        }
    }

    ae(j jVar) {
        this.j = jVar.j;
        this.up = j(jVar.xt, false);
        this.m = j(jVar.cw, false);
        this.xt = jVar.r;
        this.cw = jVar.j();
        this.ae = j(jVar.m, false);
        List<String> list = jVar.ae;
        this.tl = list != null ? j(list, true) : null;
        String str = jVar.tl;
        this.g = str != null ? j(str, false) : null;
        this.oq = jVar.toString();
    }

    public j ae() {
        j jVar = new j();
        jVar.j = this.j;
        jVar.xt = xt();
        jVar.cw = cw();
        jVar.r = this.xt;
        jVar.up = this.cw != j(this.j) ? this.cw : -1;
        jVar.m.clear();
        jVar.m.addAll(r());
        jVar.r(up());
        jVar.tl = m();
        return jVar;
    }

    public String cw() {
        if (this.m.isEmpty()) {
            return "";
        }
        return this.oq.substring(this.oq.indexOf(58, this.j.length() + 3) + 1, this.oq.indexOf(64));
    }

    public boolean equals(Object obj) {
        return (obj instanceof ae) && ((ae) obj).oq.equals(this.oq);
    }

    public int hashCode() {
        return this.oq.hashCode();
    }

    public URL j() {
        try {
            return new URL(this.oq);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String m() {
        if (this.g == null) {
            return null;
        }
        return this.oq.substring(this.oq.indexOf(35) + 1);
    }

    public String query() {
        if (this.tl == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        xt(sb, this.tl);
        return sb.toString();
    }

    public List<String> r() {
        int iIndexOf = this.oq.indexOf(47, this.j.length() + 3);
        String str = this.oq;
        int iJ = com.bytedance.sdk.component.xt.j.xt.oq.j(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iJ) {
            int i = iIndexOf + 1;
            int iJ2 = com.bytedance.sdk.component.xt.j.xt.oq.j(this.oq, i, iJ, '/');
            arrayList.add(this.oq.substring(i, iJ2));
            iIndexOf = iJ2;
        }
        return arrayList;
    }

    public String toString() {
        return this.oq;
    }

    public String up() {
        if (this.tl == null) {
            return null;
        }
        int iIndexOf = this.oq.indexOf(63) + 1;
        String str = this.oq;
        return this.oq.substring(iIndexOf, com.bytedance.sdk.component.xt.j.xt.oq.j(str, iIndexOf, str.length(), '#'));
    }

    public String xt() {
        if (this.up.isEmpty()) {
            return "";
        }
        int length = this.j.length() + 3;
        String str = this.oq;
        return this.oq.substring(length, com.bytedance.sdk.component.xt.j.xt.oq.j(str, length, str.length(), ":@"));
    }

    public static int j(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return Constants.PORT;
        }
        return -1;
    }

    public static ae cw(String str) {
        j jVar = new j();
        if (jVar.j((ae) null, str) == j.EnumC0300j.SUCCESS) {
            return jVar.xt();
        }
        return null;
    }

    static void j(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    static void xt(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    static String j(String str, boolean z) {
        return j(str, 0, str.length(), z);
    }

    private List<String> j(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? j(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static List<String> xt(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 != -1 && iIndexOf2 <= iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            } else {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    static String j(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                com.bytedance.sdk.component.xt.j.xt.j jVar = new com.bytedance.sdk.component.xt.j.xt.j();
                jVar.j(str, i, i3);
                j(jVar, str, i3, i2, z);
                return jVar.cw();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void j(com.bytedance.sdk.component.xt.j.xt.j r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L2d
            int r1 = r7 + 2
            if (r1 >= r8) goto L2d
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = com.bytedance.sdk.component.xt.j.xt.oq.j(r2)
            char r3 = r6.charAt(r1)
            int r3 = com.bytedance.sdk.component.xt.j.xt.oq.j(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.xt(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.xt(r1)
            goto L3c
        L39:
            r5.j(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.xt.j.ae.j(com.bytedance.sdk.component.xt.j.xt.j, java.lang.String, int, int, boolean):void");
    }

    static boolean j(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.bytedance.sdk.component.xt.j.xt.oq.j(str.charAt(i + 1)) != -1 && com.bytedance.sdk.component.xt.j.xt.oq.j(str.charAt(i3)) != -1;
    }

    static String j(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z4)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || j(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3))) {
                    iCharCount += Character.charCount(iCodePointAt);
                } else {
                    com.bytedance.sdk.component.xt.j.xt.j jVar = new com.bytedance.sdk.component.xt.j.xt.j();
                    jVar.j(str, i, iCharCount);
                    j(jVar, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                    return jVar.cw();
                }
            } else {
                com.bytedance.sdk.component.xt.j.xt.j jVar2 = new com.bytedance.sdk.component.xt.j.xt.j();
                jVar2.j(str, i, iCharCount);
                j(jVar2, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return jVar2.cw();
            }
        }
        return str.substring(i, i2);
    }

    static void j(com.bytedance.sdk.component.xt.j.xt.j jVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.xt.j.xt.j jVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    jVar.j(z ? "+" : "%2B");
                } else if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && (iCodePointAt != 37 || (z && (!z2 || j(str, i, i2)))))) {
                    jVar.j(iCodePointAt);
                } else {
                    if (jVar2 == null) {
                        jVar2 = new com.bytedance.sdk.component.xt.j.xt.j();
                    }
                    if (charset != null && !charset.equals(com.bytedance.sdk.component.xt.j.xt.oq.j)) {
                        jVar2.j(str, i, Character.charCount(iCodePointAt) + i, charset);
                    } else {
                        jVar2.j(iCodePointAt);
                    }
                    while (!jVar2.j()) {
                        int iXt = jVar2.xt() & 255;
                        jVar.xt(37);
                        char[] cArr = r;
                        jVar.xt((int) cArr[(iXt >> 4) & 15]);
                        jVar.xt((int) cArr[iXt & 15]);
                    }
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    static String j(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return j(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
