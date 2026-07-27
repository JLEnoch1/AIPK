package com.bytedance.msdk.core.j.j.xt.j.m;

import android.app.Activity;
import android.util.SparseArray;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.j.up.m;
import com.bytedance.sdk.component.utils.vl;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends com.bytedance.msdk.xt.cw {
    private Function<SparseArray<Object>, Object> g;
    private oq oq;
    private com.bytedance.msdk.core.j.j.xt.j qv;
    private com.bytedance.msdk.api.j.xt vl;

    public cw(com.bytedance.msdk.core.j.j.xt.j jVar, Function<SparseArray<Object>, Object> function) {
        this.g = function;
        this.qv = jVar;
        this.oq = jVar.xt;
        this.vl = jVar.j;
        m110if();
        oq oqVar = this.oq;
        if (oqVar != null) {
            if (oqVar.la()) {
                j(os());
            } else if (this.oq.rn()) {
                ws(so());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ch(int i) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40013);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50007, Integer.valueOf(i));
            this.g.apply(sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ej() {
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

    private String fz() {
        try {
            return (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.m.cw.7
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return cw.this.lo();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private void m110if() {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40009);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50009, this);
            this.g.apply(sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String lo() {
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

    private double os() {
        if (this.g == null) {
            return 0.0d;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? ej() : to();
    }

    private String ot() {
        try {
            String str = (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.m.cw.2
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return cw.this.so();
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

    private int to() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.m.cw.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return Integer.valueOf(cw.this.ej());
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

    private Integer ve() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.m.cw.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return cw.this.xj();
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

    private com.bytedance.msdk.api.r.j.tl.j vr() {
        return (com.bytedance.msdk.api.r.j.tl.j) this.ae;
    }

    private void x(int i) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40007);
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
        if (i == 60002) {
            if (!(this.ae instanceof com.bytedance.msdk.api.r.j.tl.j)) {
                return null;
            }
            vr().i_();
            return null;
        }
        if (i == 60004) {
            if (!(this.ae instanceof com.bytedance.msdk.api.r.j.tl.j)) {
                return null;
            }
            vr().j_();
            return null;
        }
        if (i == 60005) {
            if (!(this.ae instanceof com.bytedance.msdk.api.r.j.tl.j)) {
                return null;
            }
            vr().r();
            return null;
        }
        if (i == 60006) {
            if (!(this.ae instanceof com.bytedance.msdk.api.r.j.tl.j)) {
                return null;
            }
            vr().cw();
            return null;
        }
        if (i != 60007) {
            return null;
        }
        Map map = (Map) pluginValueSet.objectValue(50010, Map.class);
        if (!(this.ae instanceof com.bytedance.msdk.api.r.j.tl.j)) {
            return null;
        }
        final HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        vr().j(new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.core.j.j.xt.j.m.cw.8
            @Override // com.bytedance.msdk.api.cw.j
            public String cw() {
                return cw.this.vl != null ? cw.this.vl.p() : "";
            }

            @Override // com.bytedance.msdk.api.cw.j
            public boolean j() {
                return true;
            }

            @Override // com.bytedance.msdk.api.cw.j
            public Map<String, Object> r() {
                return map2;
            }

            @Override // com.bytedance.msdk.api.cw.j
            public float xt() {
                if (cw.this.vl != null) {
                    return cw.this.vl.h();
                }
                return 0.0f;
            }
        });
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean lx() {
        return true;
    }

    @Override // com.bytedance.msdk.xt.cw
    public Integer m() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? xj() : ve();
    }

    @Override // com.bytedance.msdk.xt.cw
    public String o() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? lo() : fz();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void w() {
        super.w();
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, Integer.valueOf(SessionCommand.COMMAND_CODE_SESSION_SET_MEDIA_URI));
            sparseArray.put(-99999985, Void.class);
            this.g.apply(sparseArray);
        }
    }

    private void cw(Activity activity) {
        if (this.g != null) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 40008);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50008, activity);
            this.g.apply(sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(Activity activity) {
        oq oqVar = this.oq;
        if (oqVar != null && oqVar.h()) {
            x(ej());
        }
        cw(activity);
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
                ch(iT);
            } else {
                m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.m.cw.5
                    @Override // java.lang.Runnable
                    public void run() {
                        cw.this.ch(iT);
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
    public void j(final Activity activity, Object obj, String str) {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.m.cw.3
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.r(activity);
                }
            });
        } else {
            r(activity);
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
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.m.cw.6
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.m((Map<String, Object>) map);
                }
            });
        } else {
            m(map);
        }
    }
}
