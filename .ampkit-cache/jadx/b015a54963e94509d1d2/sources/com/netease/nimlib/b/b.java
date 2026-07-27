package com.netease.nimlib.b;

import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.netease.nimlib.b.d;
import com.netease.nimlib.sdk.msg.model.LocalAntiSpamResult;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Pattern> f14328a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14329b;

    public b(int i, List<d.a> list) {
        this.f14329b = i;
        StringBuilder sb = new StringBuilder(1152);
        try {
            for (d.a aVar : list) {
                if (aVar.c() == i) {
                    String strA = aVar.a();
                    if (aVar.b() == 2) {
                        a(strA, this.f14328a);
                    } else if (aVar.b() == 1) {
                        if (sb.length() >= 1024) {
                            a(sb, this.f14328a);
                            sb = new StringBuilder(1152);
                        }
                        if (!TextUtils.isEmpty(strA)) {
                            sb.append("(");
                            sb.append(a(strA));
                            sb.append(")|");
                        }
                    }
                }
            }
            a(sb, this.f14328a);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.N("load Thesaurus exception " + e);
        }
    }

    public static String a(String str) {
        return str.replace("\\", "\\\\").replace(ProxyConfig.MATCH_ALL_SCHEMES, "\\*").replace("+", "\\+").replace(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, "\\|").replace("{", "\\{").replace("}", "\\}").replace("(", "\\(").replace(")", "\\)").replace("^", "\\^").replace("$", "\\$").replace("[", "\\[").replace("]", "\\]").replace("?", "\\?").replace(Constants.ACCEPT_TIME_SEPARATOR_SP, "\\,").replace(".", "\\.").replace("&", "\\&");
    }

    private void a(StringBuilder sb, List<Pattern> list) {
        int length = sb.length();
        if (length == 0) {
            return;
        }
        int i = length - 1;
        if (sb.charAt(i) == '|') {
            sb.deleteCharAt(i);
        }
        try {
            list.add(Pattern.compile(sb.toString()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        sb.delete(0, sb.length());
    }

    private void a(String str, List<Pattern> list) {
        if (str.length() == 0) {
            return;
        }
        try {
            list.add(Pattern.compile(str));
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.N("thesaurus pattern compile exception " + e);
        }
    }

    public LocalAntiSpamResult a(String str, String str2) {
        if (str == null) {
            return null;
        }
        boolean z = false;
        for (Pattern pattern : this.f14328a) {
            boolean zFind = pattern.matcher(str).find();
            if (zFind) {
                if (str2 == null) {
                    return new LocalAntiSpamResult(this.f14329b, str);
                }
                str = str.replaceAll(pattern.pattern(), str2);
            }
            z |= zFind;
        }
        if (z) {
            return new LocalAntiSpamResult(this.f14329b, str);
        }
        return null;
    }
}
