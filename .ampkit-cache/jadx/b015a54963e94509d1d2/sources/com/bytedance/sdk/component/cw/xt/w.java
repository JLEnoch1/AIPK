package com.bytedance.sdk.component.cw.xt;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class w {
    public final String[] j;

    w(j jVar) {
        List<String> list = jVar.j;
        this.j = (String[]) list.toArray(new String[list.size()]);
    }

    public Map<String, List<String>> cw() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int iJ = j();
        for (int i = 0; i < iJ; i++) {
            String lowerCase = j(i).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(xt(i));
        }
        return treeMap;
    }

    public boolean equals(Object obj) {
        return (obj instanceof w) && Arrays.equals(((w) obj).j, this.j);
    }

    public int hashCode() {
        return Arrays.hashCode(this.j);
    }

    public String j(String str) {
        return j(this.j, str);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int iJ = j();
        for (int i = 0; i < iJ; i++) {
            sb.append(j(i));
            sb.append(": ");
            sb.append(xt(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    public String xt(int i) {
        return this.j[(i * 2) + 1];
    }

    public static final class j {
        final List<String> j = new ArrayList(20);

        private void r(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt <= ' ' || cCharAt >= 127) {
                    throw new IllegalArgumentException(com.bytedance.sdk.component.cw.xt.j.cw.j("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                }
            }
            if (str2 == null) {
                throw new NullPointerException("value for name " + str + " == null");
            }
            int length2 = str2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                char cCharAt2 = str2.charAt(i2);
                if ((cCharAt2 <= 31 && cCharAt2 != '\t') || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(com.bytedance.sdk.component.cw.xt.j.cw.j("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i2), str, str2));
                }
            }
        }

        public j cw(String str, String str2) {
            try {
                r(str, str2);
            } catch (Throwable unused) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int length = str2.length();
                        for (int i = 0; i < length; i++) {
                            char cCharAt = str2.charAt(i);
                            if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                                sb.append(cCharAt);
                            } else {
                                sb.append(URLEncoder.encode(String.valueOf(cCharAt), "UTF-8"));
                            }
                        }
                        str2 = sb.toString();
                    } catch (UnsupportedEncodingException e) {
                        com.bytedance.sdk.component.utils.vl.j(e);
                        return this;
                    }
                }
                return this;
            }
            xt(str);
            xt(str, str2);
            return this;
        }

        j j(String str) {
            int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR, 1);
            return iIndexOf != -1 ? xt(str.substring(0, iIndexOf), str.substring(iIndexOf + 1)) : str.startsWith(Constants.COLON_SEPARATOR) ? xt("", str.substring(1)) : xt("", str);
        }

        j xt(String str, String str2) {
            this.j.add(str);
            this.j.add(str2.trim());
            return this;
        }

        public j xt(String str) {
            int i = 0;
            while (i < this.j.size()) {
                if (str.equalsIgnoreCase(this.j.get(i))) {
                    this.j.remove(i);
                    this.j.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public j j(String str, String str2) {
            try {
                r(str, str2);
            } catch (Throwable unused) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int length = str2.length();
                        for (int i = 0; i < length; i++) {
                            char cCharAt = str2.charAt(i);
                            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                                sb.append(URLEncoder.encode(String.valueOf(cCharAt), "UTF-8"));
                            } else {
                                sb.append(cCharAt);
                            }
                        }
                        str2 = sb.toString();
                    } catch (UnsupportedEncodingException e) {
                        com.bytedance.sdk.component.utils.vl.j(e);
                        return this;
                    }
                }
                return this;
            }
            return xt(str, str2);
        }

        public w j() {
            return new w(this);
        }
    }

    public int j() {
        return this.j.length / 2;
    }

    public List<String> xt(String str) {
        int iJ = j();
        ArrayList arrayList = null;
        for (int i = 0; i < iJ; i++) {
            if (str.equalsIgnoreCase(j(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(xt(i));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    private w(String[] strArr) {
        this.j = strArr;
    }

    public String j(int i) {
        return this.j[i * 2];
    }

    private static String j(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public static w j(String... strArr) {
        if (strArr != null) {
            if (strArr.length % 2 == 0) {
                String[] strArr2 = (String[]) strArr.clone();
                for (int i = 0; i < strArr2.length; i++) {
                    String str = strArr2[i];
                    if (str != null) {
                        strArr2[i] = str.trim();
                    } else {
                        throw new IllegalArgumentException("Headers cannot be null");
                    }
                }
                for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
                    String str2 = strArr2[i2];
                    String str3 = strArr2[i2 + 1];
                    if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                        throw new IllegalArgumentException("Unexpected header: " + str2 + ": " + str3);
                    }
                }
                return new w(strArr2);
            }
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        throw new NullPointerException("namesAndValues == null");
    }

    public j xt() {
        j jVar = new j();
        Collections.addAll(jVar.j, this.j);
        return jVar;
    }
}
