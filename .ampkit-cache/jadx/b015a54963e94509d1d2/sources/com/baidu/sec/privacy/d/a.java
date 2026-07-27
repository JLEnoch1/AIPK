package com.baidu.sec.privacy.d;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.sec.privacy.f.c;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static JSONObject f6115a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6116b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static SharedPreferences f6117c = null;
    public static SharedPreferences.Editor d = null;
    public static String e = "sofire";
    public static HashSet<Integer> f = new HashSet<>();
    public static HashSet<Integer> g = new HashSet<>();
    public static boolean h = true;
    public static SharedPreferences.OnSharedPreferenceChangeListener i = new SharedPreferencesOnSharedPreferenceChangeListenerC0121a();

    /* JADX INFO: renamed from: com.baidu.sec.privacy.d.a$a, reason: collision with other inner class name */
    public class SharedPreferencesOnSharedPreferenceChangeListenerC0121a implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* JADX INFO: renamed from: com.baidu.sec.privacy.d.a$a$a, reason: collision with other inner class name */
        public class RunnableC0122a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SharedPreferences f6118a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f6119b;

            public RunnableC0122a(SharedPreferencesOnSharedPreferenceChangeListenerC0121a sharedPreferencesOnSharedPreferenceChangeListenerC0121a, SharedPreferences sharedPreferences, String str) {
                this.f6118a = sharedPreferences;
                this.f6119b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.c(this.f6118a.getString(this.f6119b, ""));
            }
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (b.f6121b.equals(str)) {
                new Thread(new RunnableC0122a(this, sharedPreferences, str)).start();
            }
        }
    }

    public static boolean a() {
        return f6116b;
    }

    public static void b(String str) {
        try {
            SharedPreferences sharedPreferences = com.baidu.sec.privacy.b.b.a().getSharedPreferences("prv_config", 0);
            f6117c = sharedPreferences;
            d = sharedPreferences.edit();
            e = str;
            c(b.a(str, i));
        } catch (Throwable th) {
            c.a(th);
        }
    }

    public static void c(String str) {
        try {
            f6115a = null;
            f.clear();
            g.clear();
            h = true;
            try {
                f6115a = new JSONObject(str);
            } catch (Throwable unused) {
                f6115a = new JSONObject();
            }
            c();
        } catch (Throwable th) {
            c.a(th);
        }
    }

    public static boolean a(int i2) {
        try {
            return g.contains(Integer.valueOf(i2));
        } catch (Throwable th) {
            c.a(th);
            return false;
        }
    }

    public static String a(String str, String str2) {
        try {
            String string = f6117c.getString(str, str2);
            if (TextUtils.isEmpty(string)) {
                return str2;
            }
            try {
                return com.baidu.sec.privacy.f.a.a(string);
            } catch (Exception unused) {
                return str2;
            }
        } catch (Throwable th) {
            c.a(th);
            return str2;
        }
    }

    public static boolean b(int i2) {
        try {
            if (b.b(e)) {
                return !f.contains(Integer.valueOf(i2));
            }
            return false;
        } catch (Throwable th) {
            c.a(th);
            return false;
        }
    }

    public static boolean a(String str) {
        return f6117c.contains(str);
    }

    public static long a(String str, long j) {
        return f6117c.getLong(str, j);
    }

    public static void c() {
        if (f6115a.optInt("0", 1) == 1) {
            f6116b = true;
        } else {
            f6116b = false;
        }
        JSONArray jSONArrayOptJSONArray = f6115a.optJSONArray("1");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    f.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i2)));
                } catch (JSONException unused) {
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = f6115a.optJSONArray("3");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i3 = 0; i3 < length2; i3++) {
                try {
                    g.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i3)));
                } catch (JSONException unused2) {
                }
            }
        }
        if (f6115a.optInt("4", 1) == 1) {
            h = true;
        } else {
            h = false;
        }
    }

    public static int a(String str, int i2) {
        return f6117c.getInt(str, i2);
    }

    public static void b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            d.putString(str, com.baidu.sec.privacy.f.a.a(str2.getBytes()));
            d.putLong(str + "la_in", System.currentTimeMillis());
            d.commit();
        } catch (Throwable th) {
            c.a(th);
        }
    }

    public static void b(String str, int i2) {
        try {
            d.putInt(str, i2);
            d.putLong(str + "la_in", System.currentTimeMillis());
            d.commit();
        } catch (Throwable th) {
            c.a(th);
        }
    }

    public static boolean b() {
        return h;
    }
}
