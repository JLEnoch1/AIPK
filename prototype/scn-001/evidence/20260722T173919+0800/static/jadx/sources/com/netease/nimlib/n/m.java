package com.netease.nimlib.n;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.n.e.j f15636a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final m f15637a = new m();
    }

    public static m a() {
        return a.f15637a;
    }

    public boolean b() {
        try {
            com.netease.nimlib.n.e.j jVar = new com.netease.nimlib.n.e.j();
            this.f15636a = jVar;
            jVar.b(false);
            this.f15636a.a(com.netease.nimlib.d.f());
            this.f15636a.b(com.netease.nimlib.push.h.k().j());
            this.f15636a.c(com.netease.nimlib.n.f.a.a(false));
            this.f15636a.a(com.netease.nimlib.n.b.q.K_SYNC_ACTION_5_1);
            com.netease.nimlib.log.b.G("PushSyncEventManager startTrackEvent51 model = " + this.f15636a.n());
            com.netease.nimlib.ipc.e.b(a(this.f15636a));
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushSyncEventManager", " startTrackEvent51 Exception", th);
            return false;
        }
    }

    public boolean a(boolean z, int i) {
        if (this.f15636a == null) {
            return false;
        }
        com.netease.nimlib.log.b.G("PushSyncEventManager stopTrackEvent51 isSuccess = " + z + ", code = " + i);
        return a(z, "");
    }

    public boolean a(boolean z, String str) {
        if (this.f15636a == null) {
            return false;
        }
        if (!z) {
            com.netease.nimlib.log.b.G("PushSyncEventManager stopTrackEvent51 error," + str);
            this.f15636a = null;
            return false;
        }
        com.netease.nimlib.log.b.G("PushSyncEventManager stopTrackEvent51 isSuccess = " + z + ", description = " + str);
        try {
            com.netease.nimlib.n.e.j jVar = this.f15636a;
            jVar.d(com.netease.nimlib.n.f.a.a(jVar.b()));
            com.netease.nimlib.log.b.G("PushSyncEventManager stopTrackEvent51 model = " + this.f15636a.n());
            com.netease.nimlib.ipc.e.b(a(this.f15636a));
            this.f15636a = null;
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushSyncEventManager", " stopTrackEvent51 Exception", th);
            return false;
        }
    }

    private String a(@NonNull com.netease.nimlib.n.e.j jVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventKey", jVar.p());
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, jVar.o());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("user_id", jVar.e());
            jSONObject2.put("trace_id", jVar.f());
            jSONObject2.put(com.umeng.ccg.a.z, jVar.g());
            jSONObject2.put("sync_begin_time", jVar.s());
            jSONObject2.put("sync_end_time", jVar.t());
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, jSONObject2);
            String string = jSONObject.toString();
            com.netease.nimlib.log.b.G("PushSyncEventManager getEventJson = " + string);
            return string;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushSyncEventManager", " getEventJson Exception", th);
            return null;
        }
    }
}
