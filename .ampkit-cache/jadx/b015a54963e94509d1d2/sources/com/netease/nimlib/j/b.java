package com.netease.nimlib.j;

import android.os.Handler;
import com.netease.nimlib.i.l;
import com.netease.nimlib.j.d.c;
import com.netease.nimlib.sdk.migration.processor.IMsgExportProcessor;
import com.netease.nimlib.sdk.migration.processor.IMsgImportProcessor;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f15267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<Integer, com.netease.nimlib.j.d.a> f15268b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f15269a = new b();
    }

    public static b a() {
        return a.f15269a;
    }

    public com.netease.nimlib.j.d.a b(l lVar) {
        com.netease.nimlib.j.d.a aVarRemove = this.f15268b.remove(Integer.valueOf(lVar.c()));
        if (aVarRemove != null) {
            this.f15267a.removeCallbacks(aVarRemove);
        }
        return aVarRemove;
    }

    private b() {
        this.f15268b = new ConcurrentHashMap<>();
        this.f15267a = com.netease.nimlib.c.b.a.c().b();
    }

    public void a(IMsgExportProcessor iMsgExportProcessor, l lVar, HashMap<String, Object> map, String str, boolean z) {
        com.netease.nimlib.j.d.b bVar = new com.netease.nimlib.j.d.b(iMsgExportProcessor, lVar, map, str, z);
        if (bVar.b()) {
            return;
        }
        this.f15268b.put(Integer.valueOf(lVar.c()), bVar);
        this.f15267a.post(bVar);
    }

    public void a(l lVar, IMsgImportProcessor iMsgImportProcessor, boolean z) {
        c cVar = new c(lVar, iMsgImportProcessor, z);
        if (cVar.b()) {
            return;
        }
        this.f15268b.put(Integer.valueOf(lVar.c()), cVar);
        this.f15267a.post(cVar);
    }

    public void a(l lVar) {
        com.netease.nimlib.j.d.a aVarB = b(lVar);
        if (aVarB != null) {
            aVarB.a();
        }
    }

    public void a(Runnable runnable) {
        this.f15267a.post(runnable);
    }
}
