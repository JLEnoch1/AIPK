package com.netease.nimlib.n;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.app.AppForegroundWatcherCompat;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.session.IMMessageImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.n.e.f> f15616a = new HashMap();

    /* JADX INFO: renamed from: com.netease.nimlib.n.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15617a;

        static {
            int[] iArr = new int[SessionTypeEnum.values().length];
            f15617a = iArr;
            try {
                iArr[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15617a[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15617a[SessionTypeEnum.SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15617a[SessionTypeEnum.ChatRoom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f15618a = new f();
    }

    public static f a() {
        return a.f15618a;
    }

    public void b(@NonNull com.netease.nimlib.v2.i.a.a aVar, long j, int i, long j2, String str) {
        a(aVar, j, i, j2, str, false);
    }

    public void a(@NonNull com.netease.nimlib.v2.i.a.a aVar, long j, int i, long j2, String str) {
        a(aVar, j, i, j2, str, true);
    }

    private void a(@NonNull com.netease.nimlib.v2.i.a.a aVar, long j, int i, long j2, String str, boolean z) {
        a(aVar, j, i, j2, str, false, z);
    }

    private void a(@NonNull com.netease.nimlib.v2.i.a.a aVar, long j, int i, long j2, String str, boolean z, boolean z2) {
        try {
            String senderId = aVar.getSenderId();
            if (TextUtils.equals(str, senderId)) {
                return;
            }
            com.netease.nimlib.n.e.f fVar = new com.netease.nimlib.n.e.f();
            fVar.a(z2);
            boolean zA = com.netease.nimlib.n.f.a.a();
            fVar.b(zA);
            fVar.d(aVar.getServerIdString());
            fVar.e(aVar.getMessageClientId());
            if (aVar.getTimeConsumingStatistics() != null) {
                fVar.a(aVar.getTimeConsumingStatistics());
            }
            fVar.f(com.netease.nimlib.n.f.a.b(zA, j));
            fVar.g(aVar.getCreateTime());
            fVar.b(i);
            fVar.i(com.netease.nimlib.n.f.a.b(zA, j2));
            fVar.d(z);
            fVar.f(senderId);
            fVar.g(str);
            String sessionId = aVar.getSessionId();
            int i2 = AnonymousClass1.f15617a[aVar.getConversationTypeV1().ordinal()];
            if (i2 == 1) {
                fVar.c(com.netease.nimlib.n.b.t.P2P.a());
            } else if (i2 == 2) {
                fVar.c(com.netease.nimlib.n.b.t.Team.a());
                fVar.j(sessionId);
            } else if (i2 == 3) {
                fVar.c(com.netease.nimlib.n.b.t.SUPER_TEAM.a());
                fVar.j(sessionId);
            } else if (i2 == 4) {
                fVar.c(com.netease.nimlib.n.b.t.ChatRoom.a());
                try {
                    fVar.j(Long.parseLong(sessionId));
                } catch (Exception e) {
                    com.netease.nimlib.log.c.b.a.d("MsgReceiveEventManager", String.format("failed to convert room id(%s) to long", aVar.getSessionId()), e);
                }
            }
            fVar.h(com.netease.nimlib.push.c.c());
            fVar.i(com.netease.nimlib.biz.a.c());
            if (com.netease.nimlib.abtest.b.a()) {
                fVar.k(com.netease.nimlib.n.f.a.c());
                fVar.l(AppForegroundWatcherCompat.b());
                fVar.m(AppForegroundWatcherCompat.c());
                if (!fVar.K() && !com.netease.nimlib.abtest.b.c()) {
                    com.netease.nimlib.log.b.G("MsgReceiveEventManager down time not reliable and no need to upload to qs: " + fVar.n());
                    return;
                }
            }
            com.netease.nimlib.log.b.G("MsgReceiveEventManager startTrackEvent model = " + fVar.n());
            this.f15616a.put(aVar.getMessageClientId(), fVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgReceiveEventManager", " startTrackEvent Exception", th);
        }
    }

    public void a(@NonNull com.netease.nimlib.v2.i.a.a aVar, int i) {
        try {
            com.netease.nimlib.n.e.f fVarRemove = this.f15616a.remove(aVar.getMessageClientId());
            if (fVarRemove == null) {
                return;
            }
            com.netease.nimlib.log.b.G("MsgReceiveEventManager stopTrackEvent resultCode = " + i);
            fVarRemove.d(i);
            if (i != 200) {
                if (com.netease.nimlib.n.a.a.f15501b.containsKey(Integer.valueOf(i))) {
                    fVarRemove.k(com.netease.nimlib.n.a.a.f15501b.get(Integer.valueOf(i)));
                } else {
                    fVarRemove.k(com.netease.nimlib.n.a.a.f15500a);
                }
            }
            long jA = com.netease.nimlib.n.f.a.a(fVarRemove.b());
            if (jA > 0) {
                fVarRemove.h(jA);
            }
            com.netease.nimlib.apm.a.a("msgReceive", (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) fVarRemove);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgReceiveEventManager", " stopTrackEvent Exception", th);
        }
    }

    public void a(List<IMMessageImpl> list, long j, int i, long j2) {
        a((List<com.netease.nimlib.v2.i.a.a>) new ArrayList(list), j, i, j2, false);
    }

    public void a(List<com.netease.nimlib.v2.i.a.a> list, long j, int i, long j2, boolean z) {
        if (list == null || list.isEmpty() || !com.netease.nimlib.c.f().reportIgnoredMessage) {
            return;
        }
        for (com.netease.nimlib.v2.i.a.a aVar : list) {
            a(aVar, j, i, j2, com.netease.nimlib.e.b(), true, z);
            com.netease.nimlib.log.b.I("report ignored message, uuid: " + aVar.getMessageClientId() + " sessionType: " + aVar.getConversationTypeV1());
            a().a(aVar, 200);
        }
    }
}
