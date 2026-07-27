package com.bytedance.sdk.openadsdk.core.live.j;

import android.content.Context;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface r {
    String ae();

    int b_(n nVar);

    long cw();

    int j(Context context, n nVar, Map<String, Object> map);

    int j(com.bytedance.sdk.openadsdk.core.live.xt.xt xtVar, boolean z);

    int j(n nVar, cw cwVar, String str);

    int j(String str);

    void j();

    void j(com.bytedance.sdk.openadsdk.av.r rVar);

    void j(String str, n nVar, long j);

    void j(String str, boolean z);

    void j(Function<SparseArray<Object>, Object> function);

    boolean j(n nVar);

    boolean j(String str, int i);

    boolean m();

    void r();

    void r(n nVar);

    JSONObject tl();

    int up();

    int xt();

    int xt(Context context, n nVar, Map<String, Object> map);
}
