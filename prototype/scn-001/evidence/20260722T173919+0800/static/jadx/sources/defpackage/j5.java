package defpackage;

import com.xiaomi.mipush.sdk.Constants;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class j5 {
    public static String a(String str) {
        if (str != null && !str.isEmpty()) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, Constants.ACCEPT_TIME_SEPARATOR_SP, false);
            if (stringTokenizer.hasMoreTokens()) {
                return stringTokenizer.nextToken();
            }
        }
        return null;
    }
}
