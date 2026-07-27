package r0;

import android.text.TextUtils;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private String b(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || (iLastIndexOf + 2) + 4 <= str.length()) ? HttpUrl.FRAGMENT_ENCODE_SET : str.substring(iLastIndexOf + 1, str.length());
    }

    public String a(String str) {
        String strB = b(str);
        String strB2 = q0.a.b(str);
        if (TextUtils.isEmpty(strB)) {
            return strB2;
        }
        return strB2 + "." + strB;
    }
}
