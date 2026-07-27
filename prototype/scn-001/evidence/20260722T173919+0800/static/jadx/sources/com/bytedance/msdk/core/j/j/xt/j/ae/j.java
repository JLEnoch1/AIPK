package com.bytedance.msdk.core.j.j.xt.j.ae;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.g;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.j.up.m;
import com.bytedance.sdk.openadsdk.core.wq.r;
import defpackage.o95;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.msdk.core.j.j.xt.j {

    /* JADX INFO: renamed from: com.bytedance.msdk.core.j.j.xt.j.ae.j$j, reason: collision with other inner class name */
    static class C0229j extends r {
        private com.bytedance.msdk.core.j.j.xt.j j;
        private xt xt;

        public C0229j(com.bytedance.msdk.core.j.j.xt.j jVar) {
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
            if (i != 60000) {
                if (i != 60001 || this.j == null) {
                    return null;
                }
                com.bytedance.msdk.core.j.j.xt.j.m.xt xtVar = new com.bytedance.msdk.core.j.j.xt.j.m.xt((Function) pluginValueSet.objectValue(SessionCommand.COMMAND_CODE_LIBRARY_GET_SEARCH_RESULT, Function.class));
                if (xtVar.j() != 4004 && xtVar.j() != 4005) {
                    this.j.j(xtVar.j(), xtVar.xt());
                    return null;
                }
                xt xtVar2 = this.xt;
                if (xtVar2 == null) {
                    return null;
                }
                xtVar2.j(xtVar);
                return null;
            }
            Function<SparseArray<Object>, Object> function = (Function) pluginValueSet.objectValue(SessionCommand.COMMAND_CODE_LIBRARY_SEARCH, Function.class);
            long jLongValue = pluginValueSet.longValue(50012) - SystemClock.elapsedRealtime();
            com.bytedance.msdk.core.j.j.xt.j jVar = this.j;
            if (jVar == null || jLongValue <= 1000) {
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

    private void cw(Context context) {
        if (this.cw != null) {
            int i = this.j.i();
            if (i < 0) {
                i = 3000;
            } else if (i > 5000) {
                i = 5000;
            }
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40024).j(SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT, this.xt.w()).j(50011, Integer.valueOf(i)).j(10000, context).j(Void.class).xt());
        }
    }

    private void m() {
        oq oqVar;
        if (this.cw == null || (oqVar = this.xt) == null) {
            return;
        }
        int iOq = oqVar.oq();
        if (iOq == 2) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40027).j(10004, new C0229j(this)).j(Void.class).xt());
        } else if (iOq == 0 || iOq == 1) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40028).j(10004, new C0229j(this)).j(Void.class).xt());
        }
    }

    private void r() {
        if (this.j.kt() || this.cw == null) {
            return;
        }
        this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40026).j(Void.class).xt());
    }

    private void up() {
        HashMap map = new HashMap();
        g gVarXt = com.bytedance.msdk.core.j.qv().p().xt();
        if (gVarXt != null) {
            map.put("lng", String.valueOf(gVarXt.xt()));
            map.put("lat", String.valueOf(gVarXt.j()));
            map.put("loc_time", String.valueOf(System.currentTimeMillis() / 1000));
        }
        if (!this.j.mi()) {
            map.put("shakable", "0");
        }
        if (map.size() > 0) {
            o95.a().f(50010, map);
            Function<SparseArray<Object>, Object> function = this.cw;
            if (function != null) {
                function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40025).j(Void.class).xt());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(Context context) {
        up();
        cw(context);
        r();
        m();
    }

    @Override // com.bytedance.msdk.core.j.j.xt.j
    protected void j(final Context context) {
        if (cw()) {
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.ae.j.1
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
