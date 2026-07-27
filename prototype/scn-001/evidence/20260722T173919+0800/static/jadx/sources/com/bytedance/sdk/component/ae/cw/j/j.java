package com.bytedance.sdk.component.ae.cw.j;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.r.j.xt;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.sdk.component.r.j.xt {
    private static final Map<String, com.bytedance.sdk.component.r.j.xt> xt = new ConcurrentHashMap();
    private String j;

    private j(String str) {
        this.j = str;
    }

    public static com.bytedance.sdk.component.r.j.xt xt(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_multi_sp";
        }
        Map<String, com.bytedance.sdk.component.r.j.xt> map = xt;
        com.bytedance.sdk.component.r.j.xt xtVar = map.get(str);
        if (xtVar != null) {
            return xtVar;
        }
        j jVar = new j(str);
        map.put(str, jVar);
        return jVar;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return xt.j(this.j, str);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return null;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return xt.xt(this.j);
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return xt.j(this.j, str, z);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return xt.j(this.j, str, f);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        return xt.j(this.j, str, i);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        return xt.j(this.j, str, j);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return xt.xt(this.j, str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return xt.xt(this.j, str, set);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(xt.j<Map<String, ?>> jVar) {
        jVar.j(getAll());
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void xt() {
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, int i) {
        xt.j(this.j, str, Integer.valueOf(i));
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, long j) {
        xt.j(this.j, str, Long.valueOf(j));
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, float f) {
        xt.j(this.j, str, Float.valueOf(f));
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, boolean z) {
        xt.j(this.j, str, Boolean.valueOf(z));
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public int xt(String str, int i) {
        return getInt(str, i);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, String str2) {
        xt.j(this.j, str, str2);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public long xt(String str, long j) {
        return getLong(str, j);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, Set<String> set) {
        xt.j(this.j, str, set);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public float xt(String str, float f) {
        return getFloat(str, f);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str) {
        xt.xt(this.j, str);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public boolean xt(String str, boolean z) {
        return getBoolean(str, z);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j() {
        xt.j(this.j);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public String xt(String str, String str2) {
        return getString(str, str2);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public Set<String> xt(String str, Set<String> set) {
        return getStringSet(str, set);
    }
}
