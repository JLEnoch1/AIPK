package com.bytedance.sdk.component.r.j;

import android.content.SharedPreferences;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface xt extends SharedPreferences {

    public interface j<T> {
        void j(T t);
    }

    void j();

    void j(j<Map<String, ?>> jVar);

    void j(String str);

    void j(String str, float f);

    void j(String str, int i);

    void j(String str, long j2);

    void j(String str, String str2);

    void j(String str, Set<String> set);

    void j(String str, boolean z);

    float xt(String str, float f);

    int xt(String str, int i);

    long xt(String str, long j2);

    String xt(String str, String str2);

    Set<String> xt(String str, Set<String> set);

    void xt();

    boolean xt(String str, boolean z);
}
