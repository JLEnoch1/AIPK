package com.netease.nimlib.n;

import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.n.e.h> f15624a = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f15625a = new i();
    }

    public static i a() {
        return a.f15625a;
    }

    public void b(String str) {
        com.netease.nimlib.n.e.h hVar = this.f15624a.get(str);
        if (hVar != null) {
            hVar.c(System.currentTimeMillis());
        }
    }

    public void c(String str) {
        com.netease.nimlib.n.e.h hVar = this.f15624a.get(str);
        if (hVar != null) {
            hVar.d(System.currentTimeMillis());
        }
    }

    public void a(String str) {
        try {
            com.netease.nimlib.n.e.h hVar = new com.netease.nimlib.n.e.h();
            boolean zA = com.netease.nimlib.n.f.a.a();
            hVar.b(zA);
            hVar.a(com.netease.nimlib.n.f.a.a(zA));
            hVar.a(com.netease.nimlib.e.b());
            hVar.c("upload");
            com.netease.nimlib.log.b.G("startTrackNosUploadEvent nosUploadEventModel = " + hVar.n());
            this.f15624a.put(str, hVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NosUploadEventManager", "startTrackNosUploadEvent Exception", th);
        }
    }

    public void b(String str, int i) {
        try {
            com.netease.nimlib.log.b.G("stopTrackNosUploadEvent state = " + i);
            com.netease.nimlib.n.e.h hVarRemove = this.f15624a.remove(str);
            if (hVarRemove != null) {
                com.netease.nimlib.log.b.G("stopTrackNosUploadEvent model is not empty");
                hVarRemove.a(i);
                hVarRemove.b(com.netease.nimlib.biz.i.a().b().c());
                com.netease.nimlib.apm.a.a("nos", (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) hVarRemove);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NosUploadEventManager", "stopTrackNosUploadEvent Exception", th);
        }
    }

    public void a(String str, String str2, int i) {
        try {
            com.netease.nimlib.n.e.h hVar = this.f15624a.get(str);
            if (hVar != null) {
                List<com.netease.nimlib.n.c.j> listM = hVar.m();
                if (listM == null) {
                    listM = new LinkedList<>();
                    hVar.a(listM);
                }
                com.netease.nimlib.n.c.j jVar = new com.netease.nimlib.n.c.j();
                jVar.c(str2);
                jVar.a(i);
                jVar.a(false);
                jVar.b("HTTP");
                jVar.a(hVar.s());
                jVar.b(System.currentTimeMillis());
                if (!a(listM, jVar)) {
                    com.netease.nimlib.log.b.G("updateNosUploadError error is same");
                }
                com.netease.nimlib.log.b.G("updateNosUploadError error = " + jVar.d());
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NosUploadEventManager", "updateNosUploadError Exception", th);
        }
    }

    public void a(String str, int i) {
        try {
            com.netease.nimlib.n.e.h hVar = this.f15624a.get(str);
            if (hVar != null) {
                List<com.netease.nimlib.n.c.j> listM = hVar.m();
                if (listM == null) {
                    listM = new LinkedList<>();
                    hVar.a(listM);
                }
                com.netease.nimlib.n.c.j jVar = new com.netease.nimlib.n.c.j();
                jVar.c("6_18");
                jVar.a(i);
                jVar.a(false);
                jVar.b("protocol");
                jVar.a(hVar.t());
                jVar.b(System.currentTimeMillis());
                if (!a(listM, jVar)) {
                    com.netease.nimlib.log.b.G("updateFileQuickTransferResponseError error is same");
                }
                com.netease.nimlib.log.b.G("updateFileQuickTransferResponseError error = " + jVar.d());
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NosUploadEventManager", "updateFileQuickTransferResponseError Exception", th);
        }
    }

    private boolean a(@NonNull List<com.netease.nimlib.n.c.j> list, @NonNull com.netease.nimlib.n.c.j jVar) {
        if (!com.netease.nimlib.o.f.c((Collection) list) && list.get(list.size() - 1).equals(jVar)) {
            return false;
        }
        list.add(jVar);
        return true;
    }
}
