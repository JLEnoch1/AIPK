package com.bytedance.sdk.openadsdk.ch.j.xt.j;

import android.util.SparseArray;
import defpackage.o95;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private final Function<SparseArray<Object>, Object> j;

    public xt(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public void cw(JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(-99999987, 144104);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, jSONObject);
        this.j.apply(sparseArray);
    }

    public void j(JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(-99999987, 144101);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, jSONObject);
        this.j.apply(sparseArray);
    }

    public void xt(JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(-99999987, 144103);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, jSONObject);
        this.j.apply(sparseArray);
    }

    public JSONObject j() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 144101);
        sparseArray.put(-99999985, JSONObject.class);
        return (JSONObject) this.j.apply(sparseArray);
    }

    public void xt() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 144105);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
