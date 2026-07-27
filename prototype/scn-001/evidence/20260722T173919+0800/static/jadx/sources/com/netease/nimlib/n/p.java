package com.netease.nimlib.n;

import android.content.Context;
import com.netease.nimlib.sdk.StatusCode;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class p {
    public static void a() {
        try {
            if (com.netease.nimlib.j.b()) {
                t.a().b();
            } else {
                m.a().b();
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("SyncEventManager", "startTrackEvent51 exception", th);
        }
    }

    public static void a(boolean z, int i) {
        try {
            if (com.netease.nimlib.j.b()) {
                t.a().a(z, i);
            } else {
                m.a().a(z, i);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("SyncEventManager", "stopTrackEvent51 exception, isSuccess = " + z + ", code = " + i, th);
        }
    }

    public static void a(boolean z, String str) {
        try {
            if (com.netease.nimlib.j.b()) {
                t.a().a(z, str);
            } else {
                m.a().a(z, str);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("SyncEventManager", "stopTrackEvent51 exception, isSuccess = " + z + ", description = " + str, th);
        }
    }

    public static boolean a(StatusCode statusCode) {
        String str;
        if (!com.netease.nimlib.e.m()) {
            return false;
        }
        try {
            StatusCode statusCode2 = StatusCode.LOGOUT;
            if (statusCode == statusCode2 || statusCode == StatusCode.UNLOGIN || statusCode == StatusCode.NET_BROKEN) {
                if (statusCode == statusCode2) {
                    str = "user logout during sync";
                } else {
                    Context contextB = com.netease.nimlib.c.b();
                    if (contextB != null) {
                        str = String.format(Locale.ENGLISH, "connect broken during sync, status: %s, isNetAvailable: %s isNetworkConnected: %s", statusCode, Boolean.valueOf(com.netease.nimlib.o.p.b(contextB)), Boolean.valueOf(com.netease.nimlib.network.f.a(contextB)));
                    } else {
                        str = "connect broken during syn, context is null,status = " + statusCode;
                    }
                }
                a(false, str);
                return true;
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("SyncEventManager", "brokenTrackEvent exception, status = " + statusCode, th);
        }
        return false;
    }

    public static void a(com.netease.nimlib.push.packet.a aVar, int i) {
        try {
            if (com.netease.nimlib.j.b()) {
                t.a().a(aVar, i);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("SyncEventManager", "addTrackEventItem exception", th);
        }
    }
}
