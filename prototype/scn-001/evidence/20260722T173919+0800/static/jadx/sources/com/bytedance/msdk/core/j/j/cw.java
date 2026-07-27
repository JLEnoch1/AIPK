package com.bytedance.msdk.core.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.tj.mi;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements m {
    private Function<SparseArray<Object>, Object> j;
    private String xt;

    @Override // com.bytedance.msdk.core.j.j.m
    public String ae() {
        return this.xt;
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public String cw() {
        return "k_class_name";
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public boolean j() {
        return mi.xt();
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public Function<SparseArray<Object>, Object> m() {
        return this.j;
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public String r() {
        return "k_adn_version";
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public String tl() {
        return MediationConstant.ADN_KS;
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public String up() {
        return oq.i().wq();
    }

    @Override // com.bytedance.msdk.core.j.j.m
    public Function<SparseArray<Object>, Object> xt() {
        return up.xt(MediationConstant.ADN_KS);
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
