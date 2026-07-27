package com.bytedance.sdk.component.cw.xt;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class tj {
    private static final Pattern j = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    private static final Pattern xt = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    private final String cw;
    private final String m;
    private final String r;
    private final String up;

    private tj(String str, String str2, String str3, String str4) {
        this.cw = str;
        this.r = str2;
        this.up = str3;
        this.m = str4;
    }

    public static tj j(String str) {
        Matcher matcher = j.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String strGroup = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = strGroup.toLowerCase(locale);
        String lowerCase2 = matcher.group(2).toLowerCase(locale);
        Matcher matcher2 = xt.matcher(str);
        String str2 = null;
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String strGroup2 = matcher2.group(1);
            if (strGroup2 != null && strGroup2.equalsIgnoreCase("charset")) {
                String strGroup3 = matcher2.group(2);
                if (strGroup3 == null) {
                    strGroup3 = matcher2.group(3);
                } else if (strGroup3.startsWith("'") && strGroup3.endsWith("'") && strGroup3.length() > 2) {
                    strGroup3 = strGroup3.substring(1, strGroup3.length() - 1);
                }
                if (str2 != null && !strGroup3.equalsIgnoreCase(str2)) {
                    return null;
                }
                str2 = strGroup3;
            }
        }
        return new tj(str, lowerCase, lowerCase2, str2);
    }

    public Charset cw() {
        return j((Charset) null);
    }

    public boolean equals(Object obj) {
        return (obj instanceof tj) && ((tj) obj).cw.equals(this.cw);
    }

    public int hashCode() {
        return this.cw.hashCode();
    }

    public String toString() {
        return this.cw;
    }

    public String xt() {
        return this.up;
    }

    public String j() {
        return this.r;
    }

    public Charset j(Charset charset) {
        try {
            String str = this.m;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
