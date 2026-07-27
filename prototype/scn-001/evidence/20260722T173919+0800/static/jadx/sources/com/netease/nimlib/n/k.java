package com.netease.nimlib.n;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class k extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.n.e.d> f15630a = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final k f15631a = new k();
    }

    public static k a() {
        return a.f15631a;
    }

    @Override // com.netease.nimlib.n.b
    public void a(com.netease.nimlib.n.b.f fVar, String str, com.netease.nimlib.n.b.g gVar) {
        a(fVar, str, gVar, (com.netease.nimlib.n.c.d) null);
    }

    @Override // com.netease.nimlib.n.b
    public void a(com.netease.nimlib.n.b.f fVar, String str, com.netease.nimlib.n.b.g gVar, com.netease.nimlib.n.c.d dVar) {
        if (fVar != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.netease.nimlib.n.e.d dVar2 = new com.netease.nimlib.n.e.d();
                dVar2.b(com.netease.nimlib.n.f.a.a());
                dVar2.a(com.netease.nimlib.n.f.a.a(dVar2.b()));
                dVar2.a(com.netease.nimlib.d.f());
                dVar2.a(fVar);
                dVar2.b(com.netease.nimlib.push.h.k().j());
                dVar2.a(gVar);
                if (dVar != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dVar);
                    dVar2.a(arrayList);
                }
                com.netease.nimlib.log.b.G("PushExceptionEventManager startTrackEvent model = " + dVar2.n());
                this.f15630a.put(fVar.a() + HXBridgeUtil.UNDERLINE_STR + str, dVar2);
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("PushExceptionEventManager", " startTrackEvent Exception", th);
            }
        }
    }

    @Override // com.netease.nimlib.n.b
    public void a(com.netease.nimlib.n.b.f fVar, String str, com.netease.nimlib.n.c.d dVar, com.netease.nimlib.n.b.h hVar) {
        if (fVar != null) {
            try {
                if (!TextUtils.isEmpty(str) && hVar != null) {
                    com.netease.nimlib.log.b.G("PushExceptionEventManager stopTrackEvent state = " + hVar);
                    if (hVar == com.netease.nimlib.n.b.h.kSucceed) {
                        this.f15630a.remove(fVar.a() + HXBridgeUtil.UNDERLINE_STR + str);
                        return;
                    }
                    com.netease.nimlib.n.e.d dVarRemove = this.f15630a.remove(fVar.a() + HXBridgeUtil.UNDERLINE_STR + str);
                    if (dVarRemove == null) {
                        return;
                    }
                    if (dVarRemove.g() == null) {
                        dVarRemove.a(fVar);
                    }
                    dVarRemove.a(hVar.a());
                    dVarRemove.b(com.netease.nimlib.n.f.a.a(dVarRemove.b()));
                    if (dVar != null) {
                        List<com.netease.nimlib.n.c.d> listM = dVarRemove.m();
                        if (listM == null) {
                            listM = new ArrayList<>();
                            dVarRemove.a(listM);
                        }
                        listM.add(dVar);
                    }
                    com.netease.nimlib.ipc.e.a(dVarRemove);
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("PushExceptionEventManager", " stopTrackEvent Exception", th);
            }
        }
    }

    @Override // com.netease.nimlib.n.b
    public void a(com.netease.nimlib.n.b.f fVar, com.netease.nimlib.n.c.d dVar, com.netease.nimlib.n.b.h hVar) {
        if (fVar == null || hVar == null) {
            return;
        }
        try {
            com.netease.nimlib.log.b.G("PushExceptionEventManager recordTrackEvent state = " + hVar);
            if (hVar == com.netease.nimlib.n.b.h.kSucceed) {
                return;
            }
            com.netease.nimlib.n.e.d dVar2 = new com.netease.nimlib.n.e.d();
            boolean zA = com.netease.nimlib.n.f.a.a();
            dVar2.b(zA);
            long jA = com.netease.nimlib.n.f.a.a(zA);
            dVar2.a(jA);
            dVar2.a(com.netease.nimlib.d.f());
            dVar2.a(fVar);
            dVar2.b(com.netease.nimlib.push.h.k().j());
            dVar2.a(hVar.a());
            dVar2.b(jA);
            dVar2.a(com.netease.nimlib.n.b.g.UNKNOWN);
            if (dVar != null) {
                List<com.netease.nimlib.n.c.d> listM = dVar2.m();
                if (listM == null) {
                    listM = new ArrayList<>();
                    dVar2.a(listM);
                }
                listM.add(dVar);
            }
            com.netease.nimlib.ipc.e.a(dVar2);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushExceptionEventManager", " recordTrackEvent Exception", th);
        }
    }
}
