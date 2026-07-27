package com.bytedance.msdk.core.j.j.xt.j.j;

import android.content.Context;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.g;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.j.up.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.msdk.core.j.j.xt.j {

    /* JADX INFO: renamed from: com.bytedance.msdk.core.j.j.xt.j.j.j$j, reason: collision with other inner class name */
    static class C0231j extends com.bytedance.sdk.openadsdk.core.wq.r {
        private r cw;
        private com.bytedance.msdk.core.j.j.xt.j j;
        private volatile boolean xt = false;

        public C0231j(com.bytedance.msdk.core.j.j.xt.j jVar) {
            this.j = jVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.r
        public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
            com.bytedance.msdk.core.j.j.xt.j jVar;
            if (i == 60008) {
                if (this.xt) {
                    return null;
                }
                this.xt = true;
                Function function = (Function) pluginValueSet.objectValue(SessionCommand.COMMAND_CODE_LIBRARY_SEARCH, Function.class);
                com.bytedance.msdk.core.j.j.xt.j jVar2 = this.j;
                if (jVar2 == null) {
                    return null;
                }
                if (function == null) {
                    jVar2.j(-999, "adn return data is null");
                    return null;
                }
                xt xtVar = new xt(jVar2, function);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(xtVar);
                this.j.j(arrayList);
                return null;
            }
            if (i == 60001) {
                if (this.xt) {
                    return null;
                }
                this.xt = true;
                if (this.j == null) {
                    return null;
                }
                com.bytedance.msdk.core.j.j.xt.j.m.xt xtVar2 = new com.bytedance.msdk.core.j.j.xt.j.m.xt((Function) pluginValueSet.objectValue(SessionCommand.COMMAND_CODE_LIBRARY_GET_SEARCH_RESULT, Function.class));
                this.j.j(xtVar2.j(), xtVar2.xt());
                return null;
            }
            if (i != 60000) {
                if (i != 60017 || (jVar = this.j) == null) {
                    return null;
                }
                if (this.cw == null) {
                    jVar.j(-999, "adn return data is null");
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(this.cw);
                this.j.j(arrayList2);
                return null;
            }
            Function function2 = (Function) pluginValueSet.objectValue(SessionCommand.COMMAND_CODE_LIBRARY_SEARCH, Function.class);
            if (function2 == null) {
                com.bytedance.msdk.core.j.j.xt.j jVar3 = this.j;
                if (jVar3 == null) {
                    return null;
                }
                jVar3.j(-999, "adn return data is null");
                return null;
            }
            if (this.j.j()) {
                r rVar = new r(this.j, function2);
                this.cw = rVar;
                rVar.qv();
                return null;
            }
            com.bytedance.msdk.core.j.j.xt.j jVar4 = this.j;
            if (jVar4 == null) {
                return null;
            }
            cw cwVar = new cw(jVar4, function2);
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(cwVar);
            this.j.j(arrayList3);
            return null;
        }
    }

    private void ae() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40031).j(50014, Integer.valueOf((int) this.j.ws())).j(Void.class).xt());
        }
    }

    private void cw(Context context) {
        if (this.xt != null) {
            r(context);
            g();
            oq();
            up();
        }
    }

    private void g() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40019).j(50010, this.j.c()).j(Void.class).xt());
        }
    }

    private void m() {
        if (this.cw == null || this.j == null) {
            return;
        }
        this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40068).j(10004, new C0231j(this)).j(SessionCommand.COMMAND_CODE_PLAYER_ADD_PLAYLIST_ITEM, 1).j(Void.class).xt());
    }

    private void oq() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40020).j(50010, this.j.c()).j(Void.class).xt());
        }
    }

    private void qv() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40067).j(50022, 0).j(Void.class).xt());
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
        if (map.isEmpty() || this.cw == null) {
            return;
        }
        this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40025).j(50010, map).j(Void.class).xt());
    }

    private void tl() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40018).j(50010, this.j.c()).j(Void.class).xt());
        }
    }

    private void up() {
        if (this.cw == null || this.j == null) {
            return;
        }
        this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40037).j(10004, new C0231j(this)).j(SessionCommand.COMMAND_CODE_PLAYER_ADD_PLAYLIST_ITEM, 1).j(Void.class).xt());
    }

    private void vl() {
        if (this.cw == null || this.xt == null) {
            return;
        }
        this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(SessionCommand.COMMAND_CODE_SESSION_SKIP_FORWARD).j(10004, new C0231j(this)).j(Void.class).xt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(Context context) {
        r();
        oq oqVar = this.xt;
        if (oqVar != null) {
            if (oqVar.m() != 4) {
                ae(context);
                return;
            }
            int iOq = this.xt.oq();
            if (iOq == 1) {
                up(context);
            } else if (iOq == 2) {
                cw(context);
            } else {
                ae(context);
            }
        }
    }

    @Override // com.bytedance.msdk.core.j.j.xt.j
    protected void j(final Context context) {
        if (cw()) {
            m.r(new Runnable() { // from class: com.bytedance.msdk.core.j.j.xt.j.j.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.xt(context);
                }
            });
        } else {
            xt(context);
        }
    }

    private void ae(Context context) {
        tl(context);
        qv();
        vl();
    }

    private void tl(Context context) {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40066).j(SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT, this.xt.w()).j(10000, context).j(Void.class).xt());
        }
    }

    private void m(Context context) {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40030).j(SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT, this.xt.w()).j(10000, context).j(SessionCommand.COMMAND_CODE_LIBRARY_UNSUBSCRIBE, xt()).j(Void.class).xt());
        }
    }

    private void up(Context context) {
        if (this.xt != null) {
            ae();
            m(context);
            g();
            oq();
            tl();
            m();
        }
    }

    private void r(Context context) {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(40036).j(SessionCommand.COMMAND_CODE_LIBRARY_GET_LIBRARY_ROOT, this.xt.w()).j(10000, context).j(SessionCommand.COMMAND_CODE_LIBRARY_UNSUBSCRIBE, xt()).j(Void.class).xt());
        }
    }
}
