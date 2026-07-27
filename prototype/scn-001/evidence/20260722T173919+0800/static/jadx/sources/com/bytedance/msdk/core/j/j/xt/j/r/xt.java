package com.bytedance.msdk.core.j.j.xt.j.r;

import android.app.Activity;
import android.util.SparseArray;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.xt.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.i.r;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends cw {
    private Function<SparseArray<Object>, Object> g;
    private oq oq;
    private com.bytedance.msdk.core.j.j.xt.j qv;
    private com.bytedance.msdk.api.j.xt vl;

    public xt(com.bytedance.msdk.core.j.j.xt.j jVar, Function<SparseArray<Object>, Object> function) {
        this.g = function;
        this.qv = jVar;
        this.oq = jVar.xt;
        this.vl = jVar.j;
        ej();
        oq oqVar = this.oq;
        if (oqVar != null) {
            if (oqVar.la()) {
                j(so());
            } else if (this.oq.rn()) {
                ws(ve());
            }
        }
        if (to() == 2) {
            qv(5);
            os();
            m111if();
        }
    }

    private com.bytedance.msdk.api.r.j.r.j ay() {
        return (com.bytedance.msdk.api.r.j.r.j) this.ae;
    }

    private void ej() {
        if (this.g != null) {
            this.g.apply(r.j().j(40009).j(50009, this).j(Void.class).xt());
        }
    }

    private int fk() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.r.xt.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return Integer.valueOf(xt.this.ot());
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

    private String fz() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return "";
        }
        Object objApply = function.apply(r.j().j(40004).j(String.class).xt());
        if (objApply instanceof String) {
            return objApply.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String hk() {
        Object obj;
        if (this.g == null) {
            return "";
        }
        Object objApply = this.g.apply(r.j().j(40015).j(Map.class).xt());
        return (!(objApply instanceof Map) || (obj = ((Map) objApply).get("request_id")) == null) ? "" : obj.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void id() {
        if (this.g != null) {
            this.g.apply(r.j().j(SessionCommand.COMMAND_CODE_SESSION_SET_MEDIA_URI).j(Void.class).xt());
        }
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private void m111if() {
        if (this.g != null) {
            this.g.apply(r.j().j(40023).j(Void.class).xt());
        }
    }

    private String kj() {
        try {
            return (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.r.xt.8
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return xt.this.hk();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    private Integer lo() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.r.xt.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return xt.this.vr();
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

    private void os() {
        if (this.g != null) {
            this.g.apply(r.j().j(40022).j(Void.class).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ot() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return 0;
        }
        Object objApply = function.apply(r.j().j(SessionCommand.COMMAND_CODE_SESSION_SKIP_BACKWARD).j(Integer.class).xt());
        int iIntValue = objApply instanceof Integer ? ((Integer) objApply).intValue() : 0;
        if (iIntValue == -1) {
            return 0;
        }
        return iIntValue;
    }

    private double so() {
        if (this.g == null) {
            return 0.0d;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? ot() : fk();
    }

    private int to() {
        if (this.g != null) {
            Object objApply = this.g.apply(r.j().j(40021).j(Void.class).xt());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ve() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? fz() : xj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer vr() {
        if (this.g != null) {
            Object objApply = this.g.apply(r.j().j(SessionCommand.COMMAND_CODE_SESSION_SET_RATING).j(Boolean.class).xt());
            if ((objApply instanceof Boolean) && ((Boolean) objApply).booleanValue()) {
                return 2;
            }
        }
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int i) {
        if (this.g != null) {
            this.g.apply(r.j().j(40013).j(Void.class).j(50007, Integer.valueOf(i)).xt());
        }
    }

    private String xj() {
        try {
            String str = (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.r.xt.2
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return xt.this.ve();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            return str != null ? str : "";
        } catch (Exception e) {
            vl.j(e);
            return "";
        }
    }

    @Override // com.bytedance.msdk.xt.cw, com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        return (T) call(i, pluginValueSet, cls);
    }

    public <T> T call(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 60009) {
            if (ay() == null) {
                return null;
            }
            ay().g_();
            return null;
        }
        if (i == 60004) {
            if (ay() == null) {
                return null;
            }
            ay().h_();
            return null;
        }
        if (i == 60005) {
            if (ay() == null) {
                return null;
            }
            ay().r();
            return null;
        }
        if (i == 60006) {
            if (ay() == null) {
                return null;
            }
            ay().cw();
            return null;
        }
        if (i == 60010) {
            if (ay() == null) {
                return null;
            }
            ay().up();
            return null;
        }
        if (i != 60007) {
            return null;
        }
        Map map = (Map) pluginValueSet.objectValue(50010, Map.class);
        if (ay() == null) {
            return null;
        }
        final HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        ay().j(new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.core.j.j.xt.j.r.xt.9
            @Override // com.bytedance.msdk.api.cw.j
            public String cw() {
                return xt.this.vl != null ? xt.this.vl.p() : "";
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
                if (xt.this.vl != null) {
                    return xt.this.vl.h();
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
    public String o() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? hk() : kj();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void w() {
        super.w();
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar == null || !jVar.cw()) {
            id();
        } else {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.r.xt.5
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.id();
                }
            });
        }
    }

    private void cw(Activity activity) {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            function.apply(r.j().j(40008).j(50008, activity).j(String.class).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(Activity activity) {
        cw(activity);
    }

    @Override // com.bytedance.msdk.xt.cw
    public Integer m() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? vr() : lo();
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean up() {
        if (this.g != null) {
            Object objApply = this.g.apply(r.j().j(40012).j(Boolean.class).xt());
            if ((objApply instanceof Boolean) && ((Boolean) objApply).booleanValue()) {
                return true;
            }
        }
        return false;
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
                m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.r.xt.6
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
            this.g.apply(r.j().j(40014).j(Void.class).j(50010, map).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(final Activity activity, Object obj, String str) {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.r.xt.3
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.r(activity);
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
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.r.xt.7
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
