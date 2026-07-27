package com.netease.nimlib.n;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f15588a;

    private static boolean a() {
        if (f15588a == null) {
            f15588a = Boolean.valueOf(a(com.netease.nimlib.c.b()));
        }
        return f15588a.booleanValue();
    }

    public static void b(com.netease.nimlib.push.net.lbs.b bVar, com.netease.nimlib.n.b.g gVar) {
        if (!a()) {
            com.netease.nimlib.log.b.M("link keep exception report is closed");
            return;
        }
        try {
            com.netease.nimlib.log.b.G("ExceptionEventManager#startLinkKeepTrackEvent IN");
            com.netease.nimlib.n.c.h hVarA = com.netease.nimlib.n.c.h.a(com.netease.nimlib.n.b.l.kConnected, bVar, 0, "");
            if (com.netease.nimlib.j.b()) {
                r.a().a(bVar, gVar, hVarA);
            } else {
                k.a().a(bVar, gVar, hVarA);
            }
            com.netease.nimlib.log.b.G("ExceptionEventManager#startLinkKeepTrackEvent OUT");
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "startLinkKeepTrackEvent exception", th);
        }
    }

    private static boolean a(@Nullable Context context) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(String.format("content://%s/integer/%s/%s", context.getPackageName() + ".ipc.provider.preference", "PARAMS", "AB_LINK_KEEP_EXCEPTION_REPORT")), null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int i = cursorQuery.getInt(0);
                cursorQuery.close();
                if (i != 0) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "isABLinkKeepExceptionReportOpen exception", th);
        }
        com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "isABLinkKeepExceptionReportOpen result = " + z);
        return z;
    }

    public static void a(com.netease.nimlib.push.net.lbs.b bVar, com.netease.nimlib.n.b.g gVar) {
        try {
            com.netease.nimlib.log.b.G("ExceptionEventManager#startTCPTrackEvent IN");
            if (com.netease.nimlib.j.b()) {
                r.a().a(bVar, gVar);
            } else {
                k.a().a(bVar, gVar);
            }
            com.netease.nimlib.log.b.G("ExceptionEventManager#startTCPTrackEvent OUT");
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "startTCPTrackEvent exception", th);
        }
    }

    public static void a(com.netease.nimlib.push.net.lbs.b bVar, com.netease.nimlib.n.b.s sVar, int i, String str, boolean z) {
        try {
            com.netease.nimlib.log.b.G("ExceptionEventManager#stopTCPTrackEvent IN");
            com.netease.nimlib.n.c.n nVarA = z ? null : com.netease.nimlib.n.c.n.a(sVar, bVar, i, str);
            com.netease.nimlib.n.b.h hVar = z ? com.netease.nimlib.n.b.h.kSucceed : com.netease.nimlib.n.b.h.kFailed;
            if (com.netease.nimlib.j.b()) {
                r.a().a(bVar, nVarA, hVar);
            } else {
                k.a().a(bVar, nVarA, hVar);
            }
            com.netease.nimlib.log.b.G("ExceptionEventManager#stopTCPTrackEvent OUT");
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "stopTCPTrackEvent exception", th);
        }
    }

    public static void a(String str, com.netease.nimlib.n.b.g gVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (com.netease.nimlib.j.b()) {
                r.a().a(str, gVar);
            } else {
                k.a().a(str, gVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "startHTTPTrackEvent exception", th);
        }
    }

    public static void a(String str, com.netease.nimlib.n.b.j jVar, String str2, int i, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            com.netease.nimlib.n.b.h hVar = com.netease.nimlib.n.b.h.kFailed;
            com.netease.nimlib.n.c.f fVarA = com.netease.nimlib.n.c.f.a(jVar, str2, i, str3, str4, str5);
            if (com.netease.nimlib.j.b()) {
                r.a().a(str, fVarA, hVar);
            } else {
                k.a().a(str, fVarA, hVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "stopHTTPTrackEventFailed exception", th);
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (com.netease.nimlib.j.b()) {
                r.a().a(str, (com.netease.nimlib.n.c.f) null, com.netease.nimlib.n.b.h.kSucceed);
            } else {
                k.a().a(str, (com.netease.nimlib.n.c.f) null, com.netease.nimlib.n.b.h.kSucceed);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "stopHTTPTrackEventSuccess exception", th);
        }
    }

    public static void a(com.netease.nimlib.biz.d.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            if (com.netease.nimlib.j.b()) {
                r.a().a(aVar.i(), com.netease.nimlib.n.b.g.UNKNOWN);
            } else {
                k.a().a(aVar.i(), com.netease.nimlib.n.b.g.UNKNOWN);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "startBusinessTrackEvent exception", th);
        }
    }

    public static void a(com.netease.nimlib.push.packet.a aVar, int i, com.netease.nimlib.n.b.b bVar) {
        a(aVar, i, bVar, (com.netease.nimlib.n.b.e) null);
    }

    public static void a(com.netease.nimlib.push.packet.a aVar, int i, com.netease.nimlib.n.b.b bVar, com.netease.nimlib.n.b.e eVar) {
        String string;
        if (aVar == null) {
            return;
        }
        if (eVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("disconnect_reason", eVar.a());
                string = jSONObject.toString();
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "stopBusinessTrackEvent exception", th);
                return;
            }
        } else {
            string = null;
        }
        com.netease.nimlib.n.c.a aVarA = com.netease.nimlib.n.c.a.a(bVar, aVar, i, string);
        com.netease.nimlib.n.b.h hVar = com.netease.nimlib.n.b.h.kSucceed;
        if (i == com.netease.nimlib.v2.f.b(aVar.j()) || i == com.netease.nimlib.v2.f.b(aVar)) {
            hVar = com.netease.nimlib.n.b.h.kFailed;
        }
        if (com.netease.nimlib.j.b()) {
            r.a().a(aVar, aVarA, hVar);
        } else {
            k.a().a(aVar, aVarA, hVar);
        }
    }

    public static void a(String str, com.netease.nimlib.n.b.k kVar, String str2, String str3) {
        try {
            com.netease.nimlib.n.b.h hVar = com.netease.nimlib.n.b.h.kFailed;
            com.netease.nimlib.n.c.g gVarA = com.netease.nimlib.n.c.g.a(kVar, str, str2, str3);
            if (com.netease.nimlib.j.b()) {
                r.a().a(gVarA, hVar);
            } else {
                k.a().a(gVarA, hVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "stopLibraryTrackEventFailed exception", th);
        }
    }

    public static void a(String str, com.netease.nimlib.n.b.c cVar, String str2, String str3) {
        try {
            if ("event.db".equals(str)) {
                return;
            }
            com.netease.nimlib.n.b.h hVar = com.netease.nimlib.n.b.h.kFailed;
            com.netease.nimlib.n.c.c cVar2 = new com.netease.nimlib.n.c.c(cVar, str, str2, str3);
            if (com.netease.nimlib.j.b()) {
                r.a().a(cVar2, hVar);
            } else {
                k.a().a(cVar2, hVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "stopDatabaseTrackEventFailed exception", th);
        }
    }

    public static void a(com.netease.nimlib.n.b.i iVar, String str, String str2) {
        try {
            com.netease.nimlib.n.b.h hVar = com.netease.nimlib.n.b.h.kFailed;
            com.netease.nimlib.n.c.e eVar = new com.netease.nimlib.n.c.e(iVar, str, str2);
            if (com.netease.nimlib.j.b()) {
                r.a().a(eVar, hVar);
            } else {
                k.a().a(eVar, hVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "stopFileTrackEventFailed exception", th);
        }
    }

    public static void a(com.netease.nimlib.n.b.p pVar, String str, String str2, String str3) {
        try {
            com.netease.nimlib.n.b.h hVar = com.netease.nimlib.n.b.h.kFailed;
            com.netease.nimlib.n.c.k kVarA = com.netease.nimlib.n.c.k.a(pVar, str, str2, str3);
            if (com.netease.nimlib.j.b()) {
                r.a().a(kVarA, hVar);
            } else {
                k.a().a(kVarA, hVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "stopRuntimeTrackEventFailed exception", th);
        }
    }

    public static void a(com.netease.nimlib.push.net.lbs.b bVar, int i, String str, boolean z) {
        if (!a()) {
            com.netease.nimlib.log.b.M("link keep exception report is closed");
            return;
        }
        if (bVar == null) {
            return;
        }
        try {
            com.netease.nimlib.log.b.G("ExceptionEventManager#stopLinkKeepTrackEvent IN");
            com.netease.nimlib.n.c.h hVarA = z ? null : com.netease.nimlib.n.c.h.a(com.netease.nimlib.n.b.l.kDisconnected, bVar, i, str);
            com.netease.nimlib.n.b.h hVar = z ? com.netease.nimlib.n.b.h.kSucceed : com.netease.nimlib.n.b.h.kFailed;
            if (com.netease.nimlib.j.b()) {
                r.a().a(bVar, hVarA, hVar);
            } else {
                k.a().a(bVar, hVarA, hVar);
            }
            com.netease.nimlib.log.b.G("ExceptionEventManager#stopLinkKeepTrackEvent OUT");
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventManager", "stopLinkKeepTrackEvent exception", th);
        }
    }
}
