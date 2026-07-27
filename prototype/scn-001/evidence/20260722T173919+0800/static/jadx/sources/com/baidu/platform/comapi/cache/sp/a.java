package com.baidu.platform.comapi.cache.sp;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mapapi.JNIInitializer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, C0114a> f5801a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SpStorageConfig f5802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0114a f5803c;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.cache.sp.a$a, reason: collision with other inner class name */
    private static class C0114a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SharedPreferences f5804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SharedPreferences.Editor f5805b;

        public C0114a(SharedPreferences sharedPreferences) {
            this.f5804a = sharedPreferences;
        }
    }

    private a(SpStorageConfig spStorageConfig) {
        this.f5802b = spStorageConfig;
        String strA = spStorageConfig.a();
        if (!spStorageConfig.b()) {
            this.f5803c = new C0114a(JNIInitializer.getCachedContext().getSharedPreferences(strA, 0));
            return;
        }
        Map<String, C0114a> map = f5801a;
        C0114a c0114a = map.get(strA);
        if (c0114a != null) {
            this.f5803c = c0114a;
            return;
        }
        C0114a c0114a2 = new C0114a(JNIInitializer.getCachedContext().getSharedPreferences(strA, 0));
        this.f5803c = c0114a2;
        map.put(strA, c0114a2);
    }

    public static a a(SpStorageConfig spStorageConfig) {
        if (TextUtils.isEmpty(spStorageConfig.a())) {
            throw new IllegalArgumentException();
        }
        return new a(spStorageConfig);
    }

    public void b(String str, int i) {
        synchronized (this.f5802b) {
            a();
            this.f5803c.f5805b.putInt(str, i).apply();
        }
    }

    public int a(String str, int i) {
        int i2;
        synchronized (this.f5802b) {
            i2 = this.f5803c.f5804a.getInt(str, i);
        }
        return i2;
    }

    public void b(String str, float f) {
        synchronized (this.f5802b) {
            a();
            this.f5803c.f5805b.putFloat(str, f).apply();
        }
    }

    public float a(String str, float f) {
        float f2;
        synchronized (this.f5802b) {
            f2 = this.f5803c.f5804a.getFloat(str, f);
        }
        return f2;
    }

    public void b(String str, long j) {
        synchronized (this.f5802b) {
            a();
            this.f5803c.f5805b.putLong(str, j).apply();
        }
    }

    public long a(String str, long j) {
        long j2;
        synchronized (this.f5802b) {
            j2 = this.f5803c.f5804a.getLong(str, j);
        }
        return j2;
    }

    public void b(String str, boolean z) {
        synchronized (this.f5802b) {
            a();
            this.f5803c.f5805b.putBoolean(str, z).apply();
        }
    }

    public boolean a(String str, boolean z) {
        boolean z2;
        synchronized (this.f5802b) {
            z2 = this.f5803c.f5804a.getBoolean(str, z);
        }
        return z2;
    }

    public String a(String str, String str2) {
        String string;
        synchronized (this.f5802b) {
            string = this.f5803c.f5804a.getString(str, str2);
        }
        return string;
    }

    public void b(String str, String str2) {
        synchronized (this.f5802b) {
            a();
            this.f5803c.f5805b.putString(str, str2).apply();
        }
    }

    public void a(String str) {
        synchronized (this.f5802b) {
            a();
            this.f5803c.f5805b.remove(str).apply();
        }
    }

    private void a() {
        synchronized (this.f5802b) {
            C0114a c0114a = this.f5803c;
            if (c0114a.f5805b != null) {
                return;
            }
            c0114a.f5805b = c0114a.f5804a.edit();
        }
    }
}
