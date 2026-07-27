package defpackage;

import android.text.TextUtils;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class be5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, a> f2087a = Collections.synchronizedMap(new HashMap());

    public interface a {
        void j();

        void j(String str);
    }

    private static a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f2087a.remove(str);
    }

    public static void b(String str) {
        a aVarA;
        if (TextUtils.isEmpty(str) || (aVarA = a(str)) == null) {
            return;
        }
        aVarA.j();
    }

    public static void c(String str, String str2) {
        a aVarA;
        if (TextUtils.isEmpty(str) || (aVarA = a(str)) == null) {
            return;
        }
        aVarA.j(str2);
    }

    private static void d(String str, a aVar) {
        if (TextUtils.isEmpty(str) || aVar == null) {
            return;
        }
        f2087a.put(str, aVar);
    }

    public static void e(String[] strArr, a aVar) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        d(strValueOf, aVar);
        TTDelegateActivity.s(strValueOf, strArr);
    }

    public static boolean f(String str) {
        return ij5.E().j(ij5.getContext(), str);
    }
}
