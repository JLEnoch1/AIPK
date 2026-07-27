package com.bytedance.msdk.core.j.j.xt.j.up;

import android.content.Context;
import android.util.SparseArray;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.g;
import com.bytedance.msdk.j.up.m;
import com.bytedance.sdk.openadsdk.core.wq.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.msdk.core.j.j.xt.j {

    /* JADX INFO: renamed from: com.bytedance.msdk.core.j.j.xt.j.up.j$j, reason: collision with other inner class name */
    static class C0234j extends r {
        private com.bytedance.msdk.core.j.j.xt.j j;
        private xt xt;

        public C0234j(com.bytedance.msdk.core.j.j.xt.j jVar) {
            this.j = jVar;
        }

        private void j(Function<SparseArray<Object>, Object> function) {
            if (this.xt != null || function == null) {
                return;
            }
            this.xt = new xt(this.j, function);
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.r
        public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
            if (i != 60008) {
                if (i != 60001 || this.j == null) {
                    return null;
                }
                com.bytedance.msdk.core.j.j.xt.j.m.xt xtVar = new com.bytedance.msdk.core.j.j.xt.j.m.xt((Function) pluginValueSet.objectValue(SessionCommand.COMMAND_CODE_LIBRARY_GET_SEARCH_RESULT, Function.class));
                this.j.j(xtVar.j(), xtVar.xt());
                return null;
            }
            Function<SparseArray<Object>, Object> function = (Function) pluginValueSet.objectValue(SessionCommand.COMMAND_CODE_LIBRARY_SEARCH, Function.class);
            com.bytedance.msdk.core.j.j.xt.j jVar = this.j;
            if (jVar == null) {
                return null;
            }
            if (function == null) {
                jVar.j(-999, "adn return data is null");
                return null;
            }
            j(function);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(this.xt);
            this.j.j(arrayList);
            return null;
        }
    }

    private void ae() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40018).j(Void.class).j(50010, this.j.c()).xt());
        }
    }

    private void cw(Context context) {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40017).j(Void.class).j(SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT, this.xt.w()).j(10000, context).xt());
        }
    }

    private void m() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40020).j(Void.class).j(50010, this.j.c()).xt());
        }
    }

    private void r() {
        HashMap map = new HashMap();
        g gVarXt = com.bytedance.msdk.core.j.qv().p().xt();
        if (gVarXt != null) {
            map.put("lng", String.valueOf(gVarXt.xt()));
            map.put("lat", String.valueOf(gVarXt.j()));
            map.put("loc_time", String.valueOf(System.currentTimeMillis() / 1000));
        }
        if (map.size() <= 0 || this.cw == null) {
            return;
        }
        this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40025).j(Void.class).j(50010, map).xt());
    }

    private void tl() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(SessionCommand.COMMAND_CODE_SESSION_SKIP_FORWARD).j(Void.class).j(10004, new C0234j(this)).xt());
        }
    }

    private void up() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40019).j(Void.class).j(50010, this.j.c()).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(Context context) {
        r();
        cw(context);
        ae();
        up();
        m();
        tl();
    }

    @Override // com.bytedance.msdk.core.j.j.xt.j
    protected void j(final Context context) {
        if (cw()) {
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.up.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.xt(context);
                }
            });
        } else {
            xt(context);
        }
    }
}
