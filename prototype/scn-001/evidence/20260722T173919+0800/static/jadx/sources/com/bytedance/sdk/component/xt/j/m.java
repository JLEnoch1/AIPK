package com.bytedance.sdk.component.xt.j;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    private final String[] j;

    public static final class j {
        final List<String> j = new ArrayList(20);

        private void cw(String str, String str2) {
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
                    throw new IllegalArgumentException(com.bytedance.sdk.component.xt.j.xt.oq.j("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                }
            }
            if (str2 == null) {
                throw new NullPointerException("value for name " + str + " == null");
            }
            int length2 = str2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                char cCharAt2 = str2.charAt(i2);
                if ((cCharAt2 <= 31 && cCharAt2 != '\t') || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(com.bytedance.sdk.component.xt.j.xt.oq.j("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i2), str, str2));
                }
            }
        }

        public m j() {
            return new m(this);
        }

        public j xt(String str, String str2) {
            try {
                cw(str, str2);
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
            return j(str, str2);
        }

        j j(String str, String str2) {
            this.j.add(str);
            this.j.add(str2.trim());
            return this;
        }
    }

    public m(String[] strArr) {
        this.j = strArr;
    }

    public int j() {
        return this.j.length / 2;
    }

    public String xt(int i) {
        return this.j[(i * 2) + 1];
    }

    public String j(int i) {
        return this.j[i * 2];
    }

    public Map<String, List<String>> xt() {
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

    m(j jVar) {
        List<String> list = jVar.j;
        this.j = (String[]) list.toArray(new String[list.size()]);
    }
}
