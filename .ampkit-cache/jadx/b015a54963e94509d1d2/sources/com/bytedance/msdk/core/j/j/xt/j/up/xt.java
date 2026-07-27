package com.bytedance.msdk.core.j.j.xt.j.up;

import android.app.Activity;
import android.util.SparseArray;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.xt.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.i.r;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends cw {
    private Function<SparseArray<Object>, Object> g;
    private oq oq;
    private com.bytedance.msdk.core.j.j.xt.j qv;

    public xt(com.bytedance.msdk.core.j.j.xt.j jVar, Function<SparseArray<Object>, Object> function) {
        this.g = function;
        this.qv = jVar;
        this.oq = jVar.xt;
        os();
        oq oqVar = this.oq;
        if (oqVar != null) {
            if (oqVar.la()) {
                j(to());
            } else if (this.oq.rn()) {
                ws(ot());
            }
        }
        if (m112if() == 2) {
            qv(5);
        } else {
            qv(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ej() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function == null) {
            return 0;
        }
        Object objApply = function.apply(r.j().j(SessionCommand.COMMAND_CODE_SESSION_SKIP_BACKWARD).j(Integer.class).xt());
        if (objApply instanceof Integer) {
            Integer num = (Integer) objApply;
            if (num.intValue() != -1) {
                return num.intValue();
            }
        }
        return 0;
    }

    private String fk() {
        try {
            String str = (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.up.xt.2
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return xt.this.ot();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            return str != null ? str : "";
        } catch (Exception e) {
            vl.j(e);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer fz() {
        if (this.g != null) {
            Object objApply = this.g.apply(r.j().j(SessionCommand.COMMAND_CODE_SESSION_SET_RATING).j(Boolean.class).xt());
            if ((objApply instanceof Boolean) && ((Boolean) objApply).booleanValue()) {
                return 2;
            }
        }
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String id() {
        Object obj;
        if (this.g == null) {
            return "";
        }
        Object objApply = this.g.apply(r.j().j(40015).j(Map.class).xt());
        return (!(objApply instanceof Map) || (obj = ((Map) objApply).get("request_id")) == null) ? "" : obj.toString();
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private int m112if() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            Object objApply = function.apply(r.j().j(40021).j(Integer.class).xt());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        }
        return 0;
    }

    private com.bytedance.msdk.api.r.j.up.j kj() {
        return (com.bytedance.msdk.api.r.j.up.j) this.ae;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lo() {
        if (this.g != null) {
            this.g.apply(r.j().j(SessionCommand.COMMAND_CODE_SESSION_SET_MEDIA_URI).j(Void.class).xt());
        }
    }

    private void os() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            function.apply(r.j().j(40009).j(50009, this).j(Integer.class).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ot() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? ve() : fk();
    }

    private int so() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.up.xt.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return Integer.valueOf(xt.this.ej());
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

    private double to() {
        if (this.g == null) {
            return 0.0d;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? ej() : so();
    }

    private String ve() {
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

    private String vr() {
        try {
            return (String) m.j(new Callable<String>() { // from class: com.bytedance.msdk.core.j.j.xt.j.up.xt.8
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    return xt.this.id();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int i) {
        if (this.g != null) {
            this.g.apply(r.j().j(40013).j(Void.class).j(50007, Integer.valueOf(i)).xt());
        }
    }

    private Integer xj() {
        try {
            Integer num = (Integer) m.j(new Callable<Integer>() { // from class: com.bytedance.msdk.core.j.j.xt.j.up.xt.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Integer call() throws Exception {
                    return xt.this.fz();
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

    @Override // com.bytedance.msdk.xt.cw, com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 60011) {
            if (kj() == null) {
                return null;
            }
            kj().r();
            return null;
        }
        if (i == 60009) {
            if (kj() == null) {
                return null;
            }
            kj().j();
            return null;
        }
        if (i == 60004) {
            if (kj() == null) {
                return null;
            }
            kj().xt();
            return null;
        }
        if (i == 60012) {
            if (kj() == null) {
                return null;
            }
            kj().up();
            return null;
        }
        if (i != 60006 || kj() == null) {
            return null;
        }
        kj().cw();
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean lx() {
        return true;
    }

    @Override // com.bytedance.msdk.xt.cw
    public Integer m() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? fz() : xj();
    }

    @Override // com.bytedance.msdk.xt.cw
    public String o() {
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        return (jVar == null || !jVar.cw()) ? id() : vr();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void w() {
        super.w();
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar == null || !jVar.cw()) {
            lo();
        } else {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.up.xt.5
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.lo();
                }
            });
        }
    }

    private void cw(Activity activity) {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            function.apply(r.j().j(40008).j(50008, activity).j(Void.class).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(Activity activity) {
        cw(activity);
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
                m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.up.xt.6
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
        if (activity == null || activity.isFinishing()) {
            return;
        }
        com.bytedance.msdk.core.j.j.xt.j jVar = this.qv;
        if (jVar != null && jVar.cw()) {
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.up.xt.3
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
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.up.xt.7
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
