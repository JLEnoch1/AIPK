package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cw implements Function<SparseArray<Object>, Object> {
    private SparseArray<Object> j;

    private SparseArray<Object> qv() {
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
        rVarJ.j(250001, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.cw.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return cw.this.j();
            }
        }));
        rVarJ.j(250002, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.cw.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return cw.this.xt();
            }
        }));
        rVarJ.j(250003, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.cw.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return cw.this.cw();
            }
        }));
        rVarJ.j(250004, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.cw.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return cw.this.r();
            }
        }));
        rVarJ.j(250006, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Map<String, String>>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.cw.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Map<String, String> get() {
                return cw.this.up();
            }
        }));
        rVarJ.j(250005, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.cw.6
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return cw.this.m();
            }
        }));
        rVarJ.j(250007, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.cw.7
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return cw.this.ae();
            }
        }));
        rVarJ.j(250008, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.cw.8
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return cw.this.g();
            }
        }));
        rVarJ.j(250009, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.cw.9
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return cw.this.tl();
            }
        }));
        return rVarJ.xt();
    }

    public abstract String ae();

    public abstract String cw();

    public abstract String g();

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            return null;
        }
        return oq();
    }

    public abstract String j();

    public abstract String m();

    public SparseArray<Object> oq() {
        SparseArray<Object> sparseArray = this.j;
        if (sparseArray != null) {
            return sparseArray;
        }
        SparseArray<Object> sparseArrayQv = qv();
        this.j = sparseArrayQv;
        return sparseArrayQv;
    }

    public abstract String r();

    public abstract String tl();

    public abstract Map<String, String> up();

    public abstract String xt();
}
