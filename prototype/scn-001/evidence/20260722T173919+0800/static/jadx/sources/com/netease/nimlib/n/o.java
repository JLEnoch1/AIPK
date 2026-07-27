package com.netease.nimlib.n;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.n.e.i> f15640a = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final o f15641a = new o();
    }

    public static o a() {
        return a.f15641a;
    }

    public void a(String str) {
        a(com.netease.nimlib.e.b(), str);
    }

    public void a(String str, String str2) {
        try {
            com.netease.nimlib.n.e.i iVarS = com.netease.nimlib.n.e.i.s();
            boolean zA = com.netease.nimlib.n.f.a.a();
            iVarS.b(zA);
            iVarS.a(com.netease.nimlib.n.f.a.a(zA));
            iVarS.a(str);
            iVarS.b(com.netease.nimlib.biz.i.a().d());
            iVarS.c(String.valueOf(com.netease.nimlib.n.b.o.kResourcesUpload.a()));
            com.netease.nimlib.log.b.G("startTrackUploadEvent resourceEventModel = " + iVarS.n());
            if (this.f15640a.containsKey(str2)) {
                return;
            }
            this.f15640a.put(str2, iVarS);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ResourceUploadEventManager", "startTrackUploadEvent Exception", th);
        }
    }

    public void a(String str, int i, long j, long j2) {
        com.netease.nimlib.n.e.i iVar = this.f15640a.get(str);
        if (iVar == null || iVar.v() > 0) {
            return;
        }
        iVar.b(i);
        iVar.d(j);
        if (j2 >= 0) {
            iVar.c(j2);
        }
        iVar.e(0L);
    }

    public void a(String str, long j) {
        com.netease.nimlib.n.e.i iVar = this.f15640a.get(str);
        if (iVar != null) {
            iVar.e(j - iVar.u());
        }
    }

    public void a(String str, int i, String str2) {
        try {
            com.netease.nimlib.log.b.G("stopTrackUploadEvent state = " + i);
            com.netease.nimlib.n.e.i iVarRemove = this.f15640a.remove(str);
            if (iVarRemove != null) {
                com.netease.nimlib.log.b.G("stopTrackUploadEvent model is not empty");
                iVarRemove.a(i);
                iVarRemove.e(str2);
                iVarRemove.b(com.netease.nimlib.n.f.a.a(iVarRemove.b()));
                com.netease.nimlib.apm.a.a("nim_sdk_resources", (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) iVarRemove);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ResourceUploadEventManager", "stopTrackUploadEvent Exception", th);
        }
    }
}
