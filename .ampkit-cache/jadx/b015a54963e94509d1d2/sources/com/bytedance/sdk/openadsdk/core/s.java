package com.bytedance.sdk.openadsdk.core;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.a;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.tj.xp;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface s<T> {

    public interface cw<T> {
        void j(int i, String str);

        void j(T t);
    }

    public interface j {
        void j(boolean z, long j, long j2);
    }

    public interface r {
        void j(int i, String str);

        void j(a.cw cwVar);
    }

    public interface up {
        void j(int i, String str);

        void j(a.r rVar);
    }

    public interface xt {
        void j(int i, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar);

        void j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar);
    }

    void cw(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i, xt xtVar2);

    com.bytedance.sdk.component.adexpress.j.cw.j j(int i);

    com.bytedance.sdk.openadsdk.core.tj.r j(n nVar, String str);

    String j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar);

    String j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, boolean z, int i);

    void j(com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar, List<com.bytedance.sdk.openadsdk.i.cw.xt.m> list);

    void j(xp xpVar, String str, String str2, cw cwVar, int i, long j2);

    void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i, xt xtVar2);

    void j(String str);

    void j(String str, String str2, j jVar);

    void j(List<com.bytedance.sdk.openadsdk.core.up.xt.r> list, com.bytedance.sdk.openadsdk.core.up.xt.xt xtVar);

    void j(Map<String, Object> map, Function<SparseArray<Object>, Object> function);

    void j(Function<SparseArray<Object>, Object> function);

    void j(JSONObject jSONObject, cw<com.bytedance.sdk.component.g.xt> cwVar);

    void j(JSONObject jSONObject, r rVar);

    void j(JSONObject jSONObject, up upVar);

    void j(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.up.xt.xt xtVar);

    void xt(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i, xt xtVar2);
}
