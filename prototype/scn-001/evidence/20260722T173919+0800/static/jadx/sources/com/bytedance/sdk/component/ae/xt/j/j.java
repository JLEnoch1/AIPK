package com.bytedance.sdk.component.ae.xt.j;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.keva.KevaMonitor;
import com.bytedance.sdk.component.r.j.xt;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class j implements xt {
    private Keva j;
    private static final Map<String, xt> xt = new HashMap();
    private static volatile boolean cw = false;
    private static volatile boolean r = true;

    private j(String str, boolean z, int i) {
        if (i != 1) {
            r(str, z);
        } else {
            cw(str, z);
        }
    }

    private void cw(String str, boolean z) {
        if (z) {
            this.j = Keva.getRepo(str, 1);
        } else {
            this.j = Keva.getRepo(str, 0);
        }
    }

    public static xt j(Context context, String str, boolean z, int i) {
        if (!r) {
            return null;
        }
        try {
            if (!cw) {
                cw = j(context);
            }
            if (TextUtils.isEmpty(str)) {
                str = "tt_ad_sdk_keva";
            }
            if (!r) {
                return null;
            }
            Map<String, xt> map = xt;
            xt jVar = map.get(str);
            if (jVar == null) {
                jVar = new j(str, z, i);
                if (r) {
                    map.put(str, jVar);
                }
            }
            if (r) {
                return jVar;
            }
            return null;
        } catch (Throwable unused) {
            r = false;
            return null;
        }
    }

    private void r(String str, boolean z) {
        if (z) {
            this.j = Keva.getRepoSync(str, 1);
        } else {
            this.j = Keva.getRepoSync(str, 0);
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return this.j.contains(str);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return null;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.j.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return this.j.getBoolean(str, z);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return this.j.getFloat(str, f);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        return this.j.getInt(str, i);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        return this.j.getLong(str, j);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return this.j.getString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return this.j.getStringSet(str, set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public int xt(String str, int i) {
        return getInt(str, i);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void xt() {
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public long xt(String str, long j) {
        return getLong(str, j);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public float xt(String str, float f) {
        return getFloat(str, f);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public boolean xt(String str, boolean z) {
        return getBoolean(str, z);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public String xt(String str, String str2) {
        return getString(str, str2);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public Set<String> xt(String str, Set<String> set) {
        return getStringSet(str, set);
    }

    private static boolean j(Context context) {
        if (context == null) {
            return false;
        }
        KevaBuilder kevaBuilder = KevaBuilder.getInstance();
        kevaBuilder.setMonitor(new KevaMonitor() { // from class: com.bytedance.sdk.component.ae.xt.j.j.1
        });
        kevaBuilder.setContext(context);
        return true;
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(xt.j<Map<String, ?>> jVar) {
        jVar.j(getAll());
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, int i) {
        this.j.storeInt(str, i);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, long j) {
        this.j.storeLong(str, j);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, float f) {
        this.j.storeFloat(str, f);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, boolean z) {
        this.j.storeBoolean(str, z);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, String str2) {
        this.j.storeString(str, str2);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, Set<String> set) {
        this.j.getStringSet(str, set);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str) {
        this.j.erase(str);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j() {
        this.j.clear();
    }
}
