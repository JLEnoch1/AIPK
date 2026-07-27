package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ja3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, ja3> f22986b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f22987a;

    private ja3(String str, int i) {
        this.f22987a = a().getSharedPreferences(str, i);
    }

    private static Application a() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]), new Object[0]);
            if (objInvoke != null) {
                return (Application) objInvoke;
            }
            throw new NullPointerException("u should init first");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            throw new NullPointerException("u should init first");
        }
    }

    public static ja3 b(String str) {
        return c(str, 0);
    }

    public static ja3 c(String str, int i) {
        if (e(str)) {
            str = "spUtils";
        }
        Map<String, ja3> map = f22986b;
        ja3 ja3Var = map.get(str);
        if (ja3Var == null) {
            synchronized (ja3.class) {
                ja3Var = map.get(str);
                if (ja3Var == null) {
                    ja3Var = new ja3(str, i);
                    map.put(str, ja3Var);
                }
            }
        }
        return ja3Var;
    }

    public static ja3 d() {
        return b("PictureSpUtils");
    }

    private static boolean e(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public void f(@NonNull String str, String str2) {
        g(str, str2, false);
    }

    public void g(@NonNull String str, String str2, boolean z) {
        if (z) {
            this.f22987a.edit().putString(str, str2).commit();
        } else {
            this.f22987a.edit().putString(str, str2).apply();
        }
    }
}
