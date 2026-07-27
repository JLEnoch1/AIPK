package com.bytedance.msdk.core.j.j.xt.j.j;

import android.util.SparseArray;
import android.view.View;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.j.up.m;
import com.bytedance.sdk.component.utils.vl;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends com.bytedance.msdk.xt.cw {
    private Function<SparseArray<Object>, Object> g;
    private volatile boolean jy = false;
    private oq oq;
    private com.bytedance.msdk.core.j.j.xt.j qv;
    private com.bytedance.msdk.api.j.xt vl;

    public xt(com.bytedance.msdk.core.j.j.xt.j jVar, Function<SparseArray<Object>, Object> function) {
        this.g = function;
        this.qv = jVar;
        this.oq = jVar.xt;
        this.vl = jVar.j;
        m109if();
        oq oqVar = this.oq;
        if (oqVar != null) {
            if (oqVar.la()) {
                j(os());
            } else if (this.oq.rn()) {
                ws(so());
            }
        }
    }

    private int ej() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.xt.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return Integer.valueOf(xt.this.to());
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }

    private String fk() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40004);
        sparseArray.put(-99999985, String.class);
        Object objApply = this.g.apply(sparseArray);
        if (objApply instanceof String) {
            return (String) objApply;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fz() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, Integer.valueOf(SessionCommand.COMMAND_CODE_SESSION_SET_MEDIA_URI));
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
    }

    private com.bytedance.msdk.api.r.j.j.j id() {
        return (com.bytedance.msdk.api.r.j.j.j) this.ae;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private void m109if() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40009);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50009, this);
            this.g.apply(sparseArray);
        }
    }

    private View kj() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40035);
            sparseArray.put(-99999985, View.class);
            Object objApply = this.g.apply(sparseArray);
            if (objApply instanceof View) {
                return (View) objApply;
            }
        }
        return null;
    }

    private String lo() {
        try {
            return (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.xt.7
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return xt.this.vr();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
            return null;
        }
    }

    private double os() {
        if (this.g == null) {
            return 0.0d;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? to() : ej();
    }

    private String ot() {
        try {
            String str = (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.xt.2
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return xt.this.so();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            return str != null ? str : "";
        } catch (Exception e) {
            vl.j(e);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String so() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? fk() : ot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int to() {
        if (this.g == null) {
            return 0;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, Integer.valueOf(SessionCommand.COMMAND_CODE_SESSION_SKIP_BACKWARD));
        sparseArray.put(-99999985, Integer.class);
        Object objApply = this.g.apply(sparseArray);
        int iIntValue = objApply instanceof Integer ? ((Integer) objApply).intValue() : 0;
        if (iIntValue == -1) {
            return 0;
        }
        return iIntValue;
    }

    private Integer ve() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.xt.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return xt.this.xj();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            if (num != null) {
                return num;
            }
            return 4;
        } catch (Exception e) {
            vl.j(e);
            return 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String vr() {
        Object obj;
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40015);
        sparseArray.put(-99999985, Map.class);
        Object objApply = this.g.apply(sparseArray);
        return (!(objApply instanceof Map) || (obj = ((Map) objApply).get("request_id")) == null) ? "" : obj.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int i) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40013);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50007, Integer.valueOf(i));
            this.g.apply(sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer xj() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, Integer.valueOf(SessionCommand.COMMAND_CODE_SESSION_SET_RATING));
            sparseArray.put(-99999985, Boolean.class);
            if (((Boolean) this.g.apply(sparseArray)).booleanValue()) {
                return 2;
            }
        }
        return 4;
    }

    @Override // com.bytedance.msdk.xt.cw, com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 60009) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.j.j) {
                id().xt(null);
            }
        } else if (i == 60006) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.j.j) {
                com.bytedance.msdk.api.j.xt xtVar = this.vl;
                if (xtVar != null) {
                    com.bytedance.msdk.core.xt.j.j(xtVar.v());
                }
                id().f_();
            }
        } else if (i == 60004 && (this.ae instanceof com.bytedance.msdk.api.r.j.j.j)) {
            id().j((View) null);
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public View g() {
        return kj();
    }

    @Override // com.bytedance.msdk.xt.cw
    public Integer m() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? xj() : ve();
    }

    @Override // com.bytedance.msdk.xt.cw
    public String o() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? vr() : lo();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void w() {
        super.w();
        this.jy = true;
        m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.xt.4
            @Override // java.lang.Runnable
            public void run() {
                xt.this.fz();
            }
        });
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean up() {
        return this.jy;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void xt(Map<String, Object> map) {
        oq oqVar = this.oq;
        if (oqVar != null && oqVar.la()) {
            final int iT = (int) t();
            com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
            if (jVar == null || !jVar.cw()) {
                x(iT);
            } else {
                m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.xt.5
                    @Override // java.lang.Runnable
                    public void run() {
                        xt.this.x(iT);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Map<String, Object> map) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40014);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50010, map);
            this.g.apply(sparseArray);
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(final Map<String, Object> map) {
        oq oqVar = this.oq;
        if (oqVar == null || !oqVar.la() || map == null) {
            return;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.xt.6
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.m((Map<String, Object>) map);
                }
            });
        } else {
            m(map);
        }
    }
}
