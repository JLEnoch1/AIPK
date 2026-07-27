package com.bytedance.msdk.core.j.j.xt.j.xt;

import android.content.Context;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.g;
import com.bytedance.msdk.j.up.m;
import com.bytedance.sdk.openadsdk.core.wq.r;
import defpackage.o95;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.msdk.core.j.j.xt.j {

    /* JADX INFO: renamed from: com.bytedance.msdk.core.j.j.xt.j.xt.j$j, reason: collision with other inner class name */
    static class C0235j extends r {
        private com.bytedance.msdk.core.j.j.xt.j j;
        private Context xt;

        public C0235j(com.bytedance.msdk.core.j.j.xt.j jVar) {
            this.j = jVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.r
        public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
            if (i != 60000) {
                if (i != 60001 || this.j == null) {
                    return null;
                }
                com.bytedance.msdk.core.j.j.xt.j.m.xt xtVar = new com.bytedance.msdk.core.j.j.xt.j.m.xt((Function) pluginValueSet.objectValue(SessionCommand.COMMAND_CODE_LIBRARY_GET_SEARCH_RESULT, Function.class));
                this.j.j(xtVar.j(), xtVar.xt());
                return null;
            }
            List list = (List) pluginValueSet.objectValue(50015, List.class);
            if (this.j == null) {
                return null;
            }
            if (list == null || list.size() <= 0) {
                this.j.j(-999, "adn return data is null");
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new xt(this.xt, this.j, (Function) it.next()));
            }
            this.j.j(arrayList);
            return null;
        }

        public void j(Context context) {
            this.xt = context;
        }
    }

    private void cw(Context context) {
        if (this.cw == null || this.j == null) {
            return;
        }
        C0235j c0235j = new C0235j(this);
        c0235j.j(context);
        this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40037).j(10004, c0235j).j(SessionCommand.COMMAND_CODE_PLAYER_ADD_PLAYLIST_ITEM, Integer.valueOf(this.j.a())).j(Void.class).xt());
    }

    private void m() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40020).j(50010, this.j.c()).j(Void.class).xt());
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
        if (map.size() > 0) {
            o95.a().f(50010, map);
            if (this.cw != null) {
                this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40025).j(50010, map).j(Void.class).xt());
            }
        }
    }

    private void up() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40019).j(50010, this.j.c()).j(Void.class).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(Context context) {
        r();
        r(context);
        up();
        m();
        cw(context);
    }

    @Override // com.bytedance.msdk.core.j.j.xt.j
    protected void j(final Context context) {
        if (cw()) {
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.xt.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.xt(context);
                }
            });
        } else {
            xt(context);
        }
    }

    private void r(Context context) {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40036).j(SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT, this.xt.w()).j(10000, context).j(Void.class).xt());
        }
    }
}
