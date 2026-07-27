package com.bytedance.sdk.gromore.j.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j cw;
    private PluginValueSet j;
    private com.bytedance.sdk.openadsdk.i.cw.cw.j xt;

    private j(PluginValueSet pluginValueSet) {
        this.j = pluginValueSet;
        if (pluginValueSet != null) {
            com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = new com.bytedance.sdk.openadsdk.i.cw.cw.j(pluginValueSet.sparseArray());
            this.xt = jVar;
            this.cw = jVar.az();
        }
    }

    public static j j(PluginValueSet pluginValueSet) {
        return new j(pluginValueSet);
    }

    public Function<SparseArray<Object>, Object> a() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null && jVar.r() != null) {
            Object obj = this.cw.r().get("qa_onetap_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public boolean ae() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.cw();
        }
        return false;
    }

    public boolean av() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null) {
            return jVar.xt();
        }
        return false;
    }

    public String az() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null) {
            return jVar.j();
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> ch() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null && jVar.r() != null) {
            Object obj = this.cw.r().get("qa_config_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> cw() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return (Function) pluginValueSet.objectValue(15, Function.class);
        }
        return null;
    }

    public boolean f() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null) {
            return jVar.tl();
        }
        return false;
    }

    public String g() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.up();
        }
        return null;
    }

    public cw i() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null) {
            return jVar.cw();
        }
        return null;
    }

    public int[] jy() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.g();
        }
        return null;
    }

    public JSONObject kt() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null) {
            return jVar.m();
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> l() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null && jVar.r() != null) {
            Object obj = this.cw.r().get("qa_preview_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public String m() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.xt();
        }
        return null;
    }

    public boolean mi() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null) {
            return jVar.up();
        }
        return false;
    }

    public int oq() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.m();
        }
        return 0;
    }

    public boolean qv() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.ae();
        }
        return false;
    }

    public boolean r() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.tl();
        }
        return false;
    }

    public Function<SparseArray<Object>, Object> s() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null && jVar.r() != null) {
            Object obj = this.cw.r().get("qa_event_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public String tj() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        return jVar != null ? jVar.ae() : "";
    }

    public String tl() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.r();
        }
        return null;
    }

    public String up() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.j();
        }
        return null;
    }

    public boolean v() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null) {
            return jVar.g();
        }
        return false;
    }

    public boolean vl() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.oq();
        }
        return false;
    }

    public Map<String, Object> w() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null) {
            return jVar.r();
        }
        return null;
    }

    public Map<String, Object> ws() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.i();
        }
        return null;
    }

    public boolean x() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar = this.cw;
        if (jVar != null) {
            return jVar.oq();
        }
        return false;
    }

    public PluginValueSet xt() {
        return this.j;
    }

    public boolean j() {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = this.xt;
        if (jVar != null) {
            return jVar.av();
        }
        return false;
    }
}
