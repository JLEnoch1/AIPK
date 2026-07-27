package com.bytedance.sdk.openadsdk.mediation.xt.xt;

import android.util.SparseArray;
import defpackage.o95;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private final Function<SparseArray<Object>, Object> j;

    public xt(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public boolean ae() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266007);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.j.apply(sparseArray)).booleanValue();
    }

    public int az() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266104);
        sparseArray.put(-99999985, Integer.TYPE);
        return ((Integer) this.j.apply(sparseArray)).intValue();
    }

    public boolean cw() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266003);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.j.apply(sparseArray)).booleanValue();
    }

    public boolean g() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266009);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.j.apply(sparseArray)).booleanValue();
    }

    public boolean j() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266001);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.j.apply(sparseArray)).booleanValue();
    }

    public com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.cw jy() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266102);
        sparseArray.put(-99999985, Object.class);
        return new com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.cw(com.bytedance.sdk.openadsdk.p.cw.j(this.j.apply(sparseArray)));
    }

    public Map<String, Object> m() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266006);
        sparseArray.put(-99999985, Map.class);
        return (Map) this.j.apply(sparseArray);
    }

    public com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.xt oq() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266101);
        sparseArray.put(-99999985, Object.class);
        Object objApply = this.j.apply(sparseArray);
        if (objApply instanceof Function) {
            return new com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.xt((Function) objApply);
        }
        return null;
    }

    public float qv() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266010);
        sparseArray.put(-99999985, Float.TYPE);
        return ((Float) this.j.apply(sparseArray)).floatValue();
    }

    public float r() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266004);
        sparseArray.put(-99999985, Float.TYPE);
        return ((Float) this.j.apply(sparseArray)).floatValue();
    }

    public String tl() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266008);
        sparseArray.put(-99999985, String.class);
        return (String) this.j.apply(sparseArray);
    }

    public boolean up() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266005);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.j.apply(sparseArray)).booleanValue();
    }

    public float vl() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266011);
        sparseArray.put(-99999985, Float.TYPE);
        return ((Float) this.j.apply(sparseArray)).floatValue();
    }

    public String ws() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266103);
        sparseArray.put(-99999985, String.class);
        return (String) this.j.apply(sparseArray);
    }

    public boolean xt() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 266002);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.j.apply(sparseArray)).booleanValue();
    }
}
