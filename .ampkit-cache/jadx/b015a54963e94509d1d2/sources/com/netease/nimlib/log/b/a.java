package com.netease.nimlib.log.b;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.misc.model.LogDesensitizationConfig;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    @Nullable
    public static String a(@Nullable String str, @Nullable LogDesensitizationConfig logDesensitizationConfig) {
        return (logDesensitizationConfig == null || !logDesensitizationConfig.isHideDownloadUrl()) ? str : a(str);
    }

    @Nullable
    public static String a(@Nullable String str) {
        int i;
        if (w.a((CharSequence) str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        try {
            for (char c2 : new String(Base64.encode(str.getBytes(StandardCharsets.UTF_8), 0), StandardCharsets.UTF_8).toCharArray()) {
                int i2 = 65;
                if (c2 < 'A' || c2 > 'Z') {
                    i2 = 97;
                    if (c2 >= 'a' && c2 <= 'z') {
                        i = c2 + 'A';
                    }
                    sb.append(c2);
                } else {
                    i = c2 + 'a';
                }
                c2 = (char) (i - i2);
                sb.append(c2);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("LogDesensitizationConfigHelper", "encodeString Exception", th);
        }
        return sb.toString();
    }
}
