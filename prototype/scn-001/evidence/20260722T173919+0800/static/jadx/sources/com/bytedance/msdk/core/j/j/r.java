package com.bytedance.msdk.core.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.tj.mi;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class r implements m {
    private Function<SparseArray<Object>, Object> j;
    private String xt;

    @Override // com.bytedance.msdk.core.j.j.m
    public String ae() {
        return this.xt;
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public String cw() {
        return "x_class_name";
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public boolean j() {
        return mi.cw();
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public Function<SparseArray<Object>, Object> m() {
        return this.j;
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public String r() {
        return "x_adn_version";
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public String tl() {
        return "xiaomi";
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public String up() {
        return oq.i().ed();
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public Function<SparseArray<Object>, Object> xt() {
        return up.xt("xiaomi");
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public void j(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public void j(String str) {
        this.xt = str;
    }
}
