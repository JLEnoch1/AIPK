package com.netease.nimlib.n;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.n.e.i> f15638a = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final n f15639a = new n();
    }

    public static n a() {
        return a.f15639a;
    }

    public void b(String str, int i) {
        try {
            com.netease.nimlib.log.b.G("stopTrackNosDownloadEvent state = " + i);
            com.netease.nimlib.n.e.i iVarRemove = this.f15638a.remove(str);
            if (iVarRemove != null) {
                com.netease.nimlib.log.b.G("stopTrackNosDownloadEvent model is not empty");
                iVarRemove.a(i);
                iVarRemove.b(com.netease.nimlib.n.f.a.a(iVarRemove.b()));
                com.netease.nimlib.apm.a.a("nim_sdk_resources", (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) iVarRemove);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ResourceDownloadEventManager", "stopTrackNosDownloadEvent Exception", th);
        }
    }

    public void a(String str, int i) {
        a(com.netease.nimlib.e.b(), str, i);
    }

    public void a(String str, String str2, int i) {
        try {
            com.netease.nimlib.n.e.i iVarS = com.netease.nimlib.n.e.i.s();
            boolean zA = com.netease.nimlib.n.f.a.a();
            iVarS.b(zA);
            iVarS.a(com.netease.nimlib.n.f.a.a(zA));
            iVarS.a(str);
            iVarS.b(com.netease.nimlib.biz.i.a().d());
            iVarS.c(String.valueOf(com.netease.nimlib.n.b.o.kResourceDownload.a()));
            iVarS.b(i);
            iVarS.e(str2);
            com.netease.nimlib.log.b.G("startTrackDownloadEvent resourceEventModel = " + iVarS.n());
            this.f15638a.put(str2, iVarS);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ResourceDownloadEventManager", "startTrackDownloadEvent Exception", th);
        }
    }

    public void a(String str, long j) {
        com.netease.nimlib.n.e.i iVar = this.f15638a.get(str);
        if (iVar != null) {
            iVar.c(j);
        }
    }

    public void a(String str, long j, long j2) {
        com.netease.nimlib.n.e.i iVar = this.f15638a.get(str);
        if (iVar != null) {
            iVar.e(j - iVar.u());
            iVar.d(j2);
        }
    }
}
