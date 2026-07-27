package com.bytedance.sdk.openadsdk.mediation.init.j.xt.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public final PluginValueSet j;

    public j(SparseArray<Object> sparseArray) {
        this.j = o95.i(sparseArray).k();
    }

    public String ae() {
        return (String) this.j.objectValue(264107, String.class);
    }

    public cw cw() {
        return new cw((SparseArray) this.j.objectValue(264103, SparseArray.class));
    }

    public boolean g() {
        return this.j.booleanValue(264109);
    }

    public String j() {
        return (String) this.j.objectValue(264101, String.class);
    }

    public JSONObject m() {
        return (JSONObject) this.j.objectValue(264106, JSONObject.class);
    }

    public boolean oq() {
        return this.j.booleanValue(264110);
    }

    public String qv() {
        return (String) this.j.objectValue(264111, String.class);
    }

    public Map<String, Object> r() {
        return (Map) this.j.objectValue(264104, Map.class);
    }

    public boolean tl() {
        return this.j.booleanValue(264108);
    }

    public boolean up() {
        return this.j.booleanValue(264105);
    }

    public boolean xt() {
        return this.j.booleanValue(264102);
    }
}
