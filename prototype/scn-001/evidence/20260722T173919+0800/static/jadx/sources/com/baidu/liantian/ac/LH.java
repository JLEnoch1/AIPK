package com.baidu.liantian.ac;

import android.content.Context;
import android.util.Pair;
import com.baidu.liantian.b;
import com.baidu.liantian.core.ApkInfo;
import com.baidu.liantian.core.c;
import com.baidu.liantian.core.d;
import com.baidu.liantian.core.f;
import com.baidu.liantian.g.e;
import com.baidu.liantian.g.k;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LH {
    public static final int TYPE_VERSION = 1;

    private LH() {
    }

    public static Pair<String, String> getId(Context context) {
        return getId(context, null);
    }

    public static Object getPInfo(int i, int i2) {
        List<ApkInfo> listB;
        if (i2 != 1 || i <= 0) {
            return "";
        }
        try {
            f fVarA = f.a();
            if (fVarA != null && (listB = fVarA.b()) != null && listB.size() > 0) {
                for (ApkInfo apkInfo : listB) {
                    if (apkInfo.key == i) {
                        String str = apkInfo.versionName;
                        return str == null ? "" : str;
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    public static String getVersion(Context context) {
        return "3.4.0.0";
    }

    public static String gz(Context context) {
        return d.a(context);
    }

    public static String gzfi(Context context, String str, int i, String str2) {
        return d.a(context, str, i, str2);
    }

    public static void init(Context context, boolean z) {
        c.f3893c = z;
        k.a(context, "");
        if (z) {
            d.a(context, 0, "", "", 1);
        }
    }

    public static void initDelay(Context context, int i, boolean z) {
        c.f3893c = z;
        k.a(context, "");
        if (z) {
            d.a(context, i, "", "", 1);
        }
    }

    public static boolean isInitSuc(int i) {
        return e.a(i);
    }

    public static boolean linvoke(int i, String str) {
        return linvoke(i, str, null);
    }

    public static Pair<Integer, Object> linvokeSync(int i, String str) {
        return linvokeSync(i, str, null, new Object[0]);
    }

    public static void setAgreePolicy(Context context, boolean z) {
        d.a(context, z);
    }

    public static Pair<String, String> getId(Context context, String str) {
        String strA;
        String string = "";
        try {
            strA = d.a(context);
        } catch (Throwable unused) {
            strA = "";
        }
        try {
            String strA2 = k.a(context, str);
            b.a();
            string = new JSONObject(strA2).getString("ID");
        } catch (Throwable unused2) {
            e.a();
        }
        return Pair.create(strA, string);
    }

    public static String gzfi(Context context, String str, int i) {
        return d.a(context, str, i, (String) null);
    }

    public static boolean linvoke(int i, String str, Callback callback) {
        return linvoke(i, str, callback, null, new Object[0]);
    }

    public static Pair<Integer, Object> linvokeSync(int i, String str, Class<?>[] clsArr, Object... objArr) {
        return d.a(i, str, clsArr, objArr);
    }

    public static boolean linvoke(int i, String str, Class<?>[] clsArr, Object... objArr) {
        return linvoke(i, str, null, clsArr, objArr);
    }

    public static void init(Context context, String str, String str2, int... iArr) {
        c.f3893c = true;
        k.a(context, "");
        d.a(context, 0, str, str2, iArr);
    }

    public static void initDelay(Context context, int i, String str, String str2, int... iArr) {
        c.f3893c = true;
        k.a(context, "");
        d.a(context, i, str, str2, iArr);
    }

    public static boolean linvoke(int i, String str, Callback callback, Class<?>[] clsArr, Object... objArr) {
        return d.a(i, str, callback, clsArr, objArr);
    }
}
