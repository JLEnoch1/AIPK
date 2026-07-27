package com.bytedance.sdk.openadsdk.mediation.init.j.xt.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public final PluginValueSet j;

    public cw(SparseArray<Object> sparseArray) {
        this.j = o95.i(sparseArray).k();
    }

    public String ae() {
        return (String) this.j.objectValue(265006, String.class);
    }

    public String cw() {
        return (String) this.j.objectValue(265002, String.class);
    }

    public Map<String, String> j() {
        return (Map) this.j.objectValue(265007, Map.class);
    }

    public String m() {
        return (String) this.j.objectValue(265005, String.class);
    }

    public String r() {
        return (String) this.j.objectValue(265003, String.class);
    }

    public int up() {
        return this.j.intValue(265004);
    }

    public String xt() {
        return (String) this.j.objectValue(265001, String.class);
    }
}
