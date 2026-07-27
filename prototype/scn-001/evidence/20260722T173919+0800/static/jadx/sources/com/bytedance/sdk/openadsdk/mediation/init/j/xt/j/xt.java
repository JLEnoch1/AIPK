package com.bytedance.sdk.openadsdk.mediation.init.j.xt.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    public final PluginValueSet j;

    public xt(SparseArray<Object> sparseArray) {
        this.j = o95.i(sparseArray).k();
    }

    public boolean cw() {
        return this.j.booleanValue(262116);
    }

    public List<String> j() {
        return (List) this.j.objectValue(262114, List.class);
    }

    public boolean r() {
        return this.j.booleanValue(262117);
    }

    public boolean up() {
        return this.j.booleanValue(262118);
    }

    public List<String> xt() {
        return (List) this.j.objectValue(262115, List.class);
    }
}
