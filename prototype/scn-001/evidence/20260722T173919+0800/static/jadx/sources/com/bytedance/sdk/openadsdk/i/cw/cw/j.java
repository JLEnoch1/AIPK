package com.bytedance.sdk.openadsdk.i.cw.cw;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public final PluginValueSet j;

    public j(SparseArray<Object> sparseArray) {
        this.j = o95.i(sparseArray).k();
    }

    public boolean ae() {
        return this.j.booleanValue(261007);
    }

    public boolean av() {
        return this.j.booleanValue(261017);
    }

    public com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j az() {
        return new com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j((SparseArray) this.j.objectValue(261016, SparseArray.class));
    }

    public boolean cw() {
        return this.j.booleanValue(261003);
    }

    public int[] g() {
        return (int[]) this.j.objectValue(261009, int[].class);
    }

    public Map<String, Object> i() {
        return (Map) this.j.objectValue(261018, Map.class);
    }

    public String j() {
        return (String) this.j.objectValue(261001, String.class);
    }

    public int jy() {
        return this.j.intValue(261014);
    }

    public int m() {
        return this.j.intValue(261006);
    }

    public boolean oq() {
        return this.j.booleanValue(261011);
    }

    public r qv() {
        return new r((SparseArray) this.j.objectValue(261012, SparseArray.class));
    }

    public String r() {
        return (String) this.j.objectValue(261004, String.class);
    }

    public boolean tl() {
        return this.j.booleanValue(261008);
    }

    public String up() {
        return (String) this.j.objectValue(261005, String.class);
    }

    public int vl() {
        return this.j.intValue(261013);
    }

    public int ws() {
        return this.j.intValue(261015);
    }

    public String xt() {
        return (String) this.j.objectValue(261002, String.class);
    }
}
