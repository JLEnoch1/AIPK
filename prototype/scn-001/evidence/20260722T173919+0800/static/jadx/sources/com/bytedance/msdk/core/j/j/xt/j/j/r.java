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
public class r extends com.bytedance.msdk.xt.cw {
    private Function<SparseArray<Object>, Object> g;
    private oq oq;
    private com.bytedance.msdk.core.j.j.xt.j qv;
    private com.bytedance.msdk.api.j.xt vl;

    public r(com.bytedance.msdk.core.j.j.xt.j jVar, Function<SparseArray<Object>, Object> function) {
        this.g = function;
        this.qv = jVar;
        this.oq = jVar.xt;
        this.vl = jVar.j;
        so();
        if (ej() == 2) {
            qv(5);
            to();
        } else if (ej() == 1 || ej() == 4 || ej() != 3) {
            qv(3);
        } else {
            qv(4);
        }
        ae(true);
        la(os());
        gq(m108if());
        vl(3);
        oq oqVar = this.oq;
        if (oqVar != null) {
            if (oqVar.la()) {
                j(ot());
            } else if (this.oq.rn()) {
                ws(xj());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ay() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40034);
            sparseArray.put(-99999985, Boolean.class);
            this.g.apply(sparseArray);
        }
    }

    private void ch(int i) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40007);
            sparseArray.put(-99999985, Boolean.class);
            sparseArray.put(50007, Integer.valueOf(i));
            this.g.apply(sparseArray);
        }
    }

    private int ej() {
        if (this.g == null) {
            return 0;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40021);
        sparseArray.put(-99999985, Integer.class);
        return ((Integer) this.g.apply(sparseArray)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int fk() {
        if (this.g == null) {
            return 0;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, Integer.valueOf(SessionCommand.COMMAND_CODE_SESSION_SKIP_BACKWARD));
        sparseArray.put(-99999985, Integer.class);
        Object objApply = this.g.apply(sparseArray);
        if (objApply instanceof Integer) {
            Integer num = (Integer) objApply;
            if (num.intValue() != -1) {
                return num.intValue();
            }
        }
        return 0;
    }

    private String fz() {
        try {
            String str = (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.r.2
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return r.this.xj();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            return str != null ? str : "";
        } catch (Exception e) {
            vl.j(e);
            return "";
        }
    }

    private boolean hk() {
        if (this.g == null) {
            return false;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40012);
        sparseArray.put(-99999985, Boolean.class);
        return ((Boolean) this.g.apply(sparseArray)).booleanValue();
    }

    private String id() {
        try {
            return (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.r.6
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return r.this.kj();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private String m108if() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40033);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String kj() {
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

    private String lo() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40004);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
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

    private String os() {
        if (this.g == null) {
            return "";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40032);
        sparseArray.put(-99999985, String.class);
        return (String) this.g.apply(sparseArray);
    }

    private double ot() {
        if (this.g == null) {
            return 0.0d;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? fk() : ve();
    }

    private View pm() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40035);
            sparseArray.put(-99999985, View.class);
            Object objApply = this.g.apply(sparseArray);
            if (objApply != null) {
                return (View) objApply;
            }
        }
        return null;
    }

    private void so() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40009);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50009, this);
            this.g.apply(sparseArray);
        }
    }

    private void to() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40022);
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
    }

    private int ve() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.r.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return Integer.valueOf(r.this.fk());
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

    /* JADX INFO: Access modifiers changed from: private */
    public void vr() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, Integer.valueOf(SessionCommand.COMMAND_CODE_SESSION_SET_MEDIA_URI));
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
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

    private com.bytedance.msdk.api.r.j.j.j xc() {
        return (com.bytedance.msdk.api.r.j.j.j) this.ae;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String xj() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? lo() : fz();
    }

    @Override // com.bytedance.msdk.xt.cw, com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 60009) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.j.j) {
                xc().xt(null);
            }
        } else if (i == 60004) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.j.j) {
                xc().j((View) null);
            }
        } else if (i == 60006 && (this.ae instanceof com.bytedance.msdk.api.r.j.j.j)) {
            com.bytedance.msdk.api.j.xt xtVar = this.vl;
            if (xtVar != null) {
                com.bytedance.msdk.core.xt.j.j(xtVar.v());
            }
            xc().f_();
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public View g() {
        oq oqVar = this.oq;
        if (oqVar != null && oqVar.h()) {
            ch(fk());
        }
        return pm();
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean lx() {
        return hk();
    }

    @Override // com.bytedance.msdk.xt.cw
    public String o() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? kj() : id();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void qv() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar == null || !jVar.cw()) {
            ay();
        } else {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.r.7
                @Override // java.lang.Runnable
                public void run() {
                    r.this.ay();
                }
            });
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void w() {
        super.w();
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar == null || !jVar.cw()) {
            vr();
        } else {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.r.3
                @Override // java.lang.Runnable
                public void run() {
                    r.this.vr();
                }
            });
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean up() {
        if (this.g == null) {
            return false;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40012);
        sparseArray.put(-99999985, Boolean.class);
        return ((Boolean) this.g.apply(sparseArray)).booleanValue();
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
                m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.r.4
                    @Override // java.lang.Runnable
                    public void run() {
                        r.this.x(iT);
                    }
                });
            }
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
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.r.5
                @Override // java.lang.Runnable
                public void run() {
                    r.this.m((Map<String, Object>) map);
                }
            });
        } else {
            m(map);
        }
    }
}
