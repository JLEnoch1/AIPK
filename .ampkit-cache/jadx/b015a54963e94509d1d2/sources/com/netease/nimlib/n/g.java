package com.netease.nimlib.n;

import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.session.ac;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.n.e.g> f15619a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Long> f15620b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Short, String> f15621c = new HashMap();

    /* JADX INFO: renamed from: com.netease.nimlib.n.g$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15622a;

        static {
            int[] iArr = new int[SessionTypeEnum.values().length];
            f15622a = iArr;
            try {
                iArr[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15622a[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15622a[SessionTypeEnum.SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15622a[SessionTypeEnum.ChatRoom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f15623a = new g();
    }

    public static g a() {
        return a.f15623a;
    }

    private void c(@NonNull com.netease.nimlib.v2.i.a.a aVar, long j, boolean z) {
        if (z) {
            d(aVar).c(j);
        }
    }

    private com.netease.nimlib.n.e.g d(com.netease.nimlib.ipc.a.d dVar) {
        if (!c(dVar)) {
            return null;
        }
        String strRemove = this.f15621c.remove(Short.valueOf(e(dVar)));
        if (w.a((CharSequence) strRemove)) {
            return null;
        }
        return this.f15619a.get(strRemove);
    }

    private short e(com.netease.nimlib.ipc.a.d dVar) {
        if (dVar == null) {
            return (short) 0;
        }
        return a(dVar.b());
    }

    public void b(@NonNull com.netease.nimlib.v2.i.a.a aVar, long j) {
        a(aVar, j, false);
    }

    private void b(@NonNull com.netease.nimlib.v2.i.a.a aVar, long j, boolean z) {
        ac acVar = new ac();
        if (z) {
            acVar.a(j);
        }
        aVar.setTimeConsumingStatistics(acVar);
    }

    public void a(@NonNull com.netease.nimlib.v2.i.a.a aVar, long j) {
        a(aVar, j, true);
    }

    private void a(@NonNull com.netease.nimlib.v2.i.a.a aVar, long j, boolean z) {
        try {
            com.netease.nimlib.n.e.g gVarS = com.netease.nimlib.n.e.g.s();
            gVarS.a(z);
            boolean zA = com.netease.nimlib.n.f.a.a();
            gVarS.b(zA);
            long jB = com.netease.nimlib.n.f.a.b(zA, j);
            gVarS.c(jB);
            gVarS.e(aVar.getMessageClientId());
            gVarS.f(aVar.getCreateTime());
            gVarS.f(aVar.getSenderId());
            String sessionId = aVar.getSessionId();
            int i = AnonymousClass1.f15622a[aVar.getConversationTypeV1().ordinal()];
            if (i == 1) {
                gVarS.b(com.netease.nimlib.n.b.t.P2P.a());
                gVarS.g(sessionId);
            } else if (i == 2) {
                gVarS.b(com.netease.nimlib.n.b.t.Team.a());
                gVarS.j(sessionId);
            } else if (i == 3) {
                gVarS.b(com.netease.nimlib.n.b.t.SUPER_TEAM.a());
                gVarS.j(sessionId);
            } else if (i == 4) {
                gVarS.b(com.netease.nimlib.n.b.t.ChatRoom.a());
                try {
                    gVarS.h(Long.parseLong(sessionId));
                } catch (Exception e) {
                    com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", String.format("failed to convert room id(%s) to long", aVar.getSessionId()), e);
                }
            }
            gVarS.h(com.netease.nimlib.push.c.c());
            gVarS.i(com.netease.nimlib.biz.a.c());
            com.netease.nimlib.log.b.G("MsgSendEventManager startTrackEvent model = " + gVarS.n());
            this.f15619a.put(aVar.getMessageClientId(), gVarS);
            b(aVar, jB, zA);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " startTrackEvent Exception", th);
        }
    }

    public void c(@NonNull com.netease.nimlib.v2.i.a.a aVar) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            com.netease.nimlib.log.b.G("MsgSendEventManager recordCallbackApi time = " + jElapsedRealtime);
            com.netease.nimlib.n.e.g gVar = this.f15619a.get(aVar.getMessageClientId());
            if (gVar == null) {
                return;
            }
            gVar.g(com.netease.nimlib.n.f.a.b(gVar.b(), jElapsedRealtime));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " recordCallbackApi Exception", th);
        }
    }

    public void b(@NonNull com.netease.nimlib.v2.i.a.a aVar) {
        Long lRemove;
        com.netease.nimlib.n.e.g gVar;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String messageClientId = aVar.getMessageClientId();
            com.netease.nimlib.log.b.G("MsgSendEventManager recordStopUpload uuid = " + messageClientId);
            if (w.a((CharSequence) messageClientId) || (lRemove = this.f15620b.remove(messageClientId)) == null || lRemove.longValue() <= 0 || (gVar = this.f15619a.get(messageClientId)) == null) {
                return;
            }
            long jLongValue = jElapsedRealtime - lRemove.longValue();
            gVar.d(jLongValue);
            c(aVar, jLongValue, gVar.b());
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " recordStopUpload Exception", th);
        }
    }

    @NonNull
    private ac d(@NonNull com.netease.nimlib.v2.i.a.a aVar) {
        ac timeConsumingStatistics = aVar.getTimeConsumingStatistics();
        if (timeConsumingStatistics != null) {
            return timeConsumingStatistics;
        }
        ac acVar = new ac();
        aVar.setTimeConsumingStatistics(acVar);
        return acVar;
    }

    public boolean c(com.netease.nimlib.ipc.a.d dVar) {
        if (dVar == null) {
            return false;
        }
        return b(dVar.b());
    }

    public void b(com.netease.nimlib.ipc.a.d dVar) {
        short sE;
        if (dVar != null) {
            long jA = 0;
            try {
                if (!dVar.d() || !c(dVar) || (sE = e(dVar)) <= 0) {
                    return;
                }
                com.netease.nimlib.log.b.G("MsgSendEventManager recordSendProtocolPush");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventKey", "msgSend");
                jSONObject.put("serialId", (int) sE);
                if (com.netease.nimlib.n.f.a.a()) {
                    jA = com.netease.nimlib.n.f.a.a(true);
                    jSONObject.put("sendProtocolNtpTime", jA);
                } else {
                    jSONObject.put("sendProtocolElapsedRealtime", SystemClock.elapsedRealtime());
                }
                com.netease.nimlib.ipc.e.d(jSONObject.toString());
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " recordSendProtocolPush Exception", th);
            }
            a(dVar, jA);
        }
    }

    private Pair<String, Short> b(com.netease.nimlib.biz.d.a aVar) {
        com.netease.nimlib.push.packet.a aVarI;
        Object[] objArrH;
        if (aVar == null || (aVarI = aVar.i()) == null || !b(aVarI)) {
            return null;
        }
        Object objJ = aVar.j();
        if (!(objJ instanceof com.netease.nimlib.i.l) || (objArrH = ((com.netease.nimlib.i.l) objJ).h()) == null || objArrH.length <= 0) {
            return null;
        }
        Object obj = objArrH[0];
        if (!(obj instanceof com.netease.nimlib.v2.i.a.a)) {
            return null;
        }
        String messageClientId = ((com.netease.nimlib.v2.i.a.a) obj).getMessageClientId();
        if (w.a((CharSequence) messageClientId)) {
            return null;
        }
        return new Pair<>(messageClientId, Short.valueOf(aVarI.l()));
    }

    public void a(@NonNull com.netease.nimlib.v2.i.a.a aVar) {
        try {
            String messageClientId = aVar.getMessageClientId();
            com.netease.nimlib.log.b.G("MsgSendEventManager recordStartUpload uuid = " + messageClientId);
            if (w.a((CharSequence) messageClientId)) {
                return;
            }
            this.f15620b.put(messageClientId, Long.valueOf(SystemClock.elapsedRealtime()));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " recordStartUpload Exception", th);
        }
    }

    public void a(com.netease.nimlib.biz.d.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            Pair<String, Short> pairB = b(aVar);
            if (pairB != null && !w.a((CharSequence) pairB.first) && ((Short) pairB.second).shortValue() > 0) {
                this.f15621c.put((Short) pairB.second, (String) pairB.first);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " recordSerialIdOfProtocol Exception", th);
        }
    }

    private boolean b(com.netease.nimlib.push.packet.a aVar) {
        if (aVar == null) {
            return false;
        }
        byte bJ = aVar.j();
        byte bK = aVar.k();
        if (bJ == 7 && bK == 1) {
            return true;
        }
        if (bJ == 30 && bK == 1) {
            return true;
        }
        if (bJ == 8 && bK == 2) {
            return true;
        }
        if (bJ == 31 && bK == 2) {
            return true;
        }
        if (bJ == 21 && bK == 2) {
            return true;
        }
        if (bJ == 32 && bK == 2) {
            return true;
        }
        return bJ == 13 && bK == 6;
    }

    public void a(com.netease.nimlib.ipc.a.d dVar) {
        if (dVar != null) {
            try {
                if (dVar.d() && c(dVar)) {
                    com.netease.nimlib.log.b.G("MsgSendEventManager recordSendProtocolUi");
                    com.netease.nimlib.n.e.g gVarD = d(dVar);
                    if (gVarD == null) {
                        return;
                    }
                    long jA = com.netease.nimlib.n.f.a.a(gVarD.b());
                    if (jA > 0) {
                        gVarD.e(jA);
                    }
                    a(dVar, jA);
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " recordSendProtocolUi Exception", th);
            }
        }
    }

    public void a(JSONObject jSONObject) {
        short sOptInt;
        com.netease.nimlib.n.e.g gVar;
        if (jSONObject == null) {
            return;
        }
        try {
            com.netease.nimlib.log.b.G("MsgSendEventManager recordSendProtocolUiFromIpc with " + jSONObject);
            if ("msgSend".equals(jSONObject.optString("eventKey")) && (sOptInt = (short) jSONObject.optInt("serialId")) > 0) {
                long jOptLong = jSONObject.optLong("sendProtocolNtpTime");
                if (jOptLong <= 0) {
                    long jOptLong2 = jSONObject.optLong("sendProtocolElapsedRealtime");
                    if (jOptLong2 <= 0) {
                        return;
                    } else {
                        jOptLong = com.netease.nimlib.n.f.a.b(false, jOptLong2);
                    }
                }
                String strRemove = this.f15621c.remove(Short.valueOf(sOptInt));
                if (!w.a((CharSequence) strRemove) && (gVar = this.f15619a.get(strRemove)) != null && jOptLong > 0) {
                    gVar.e(jOptLong);
                }
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " recordSendProtocolUiFromIpc Exception", th);
        }
    }

    public void a(com.netease.nimlib.ipc.a.d dVar, long j) {
        if (j <= 0) {
            return;
        }
        try {
            com.netease.nimlib.push.packet.a aVarB = dVar.b();
            if (aVarB != null && c(dVar)) {
                int i = aVarB.j() == 13 ? 39 : 46;
                com.netease.nimlib.push.packet.c.f fVar = new com.netease.nimlib.push.packet.c.f(dVar.c());
                com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
                fVar.a(cVar);
                String strC = cVar.c(i);
                ac acVarA = ac.a(strC);
                if (acVarA.a() > 0) {
                    acVarA.b(j);
                    strC = acVarA.d().toString();
                }
                com.netease.nimlib.log.b.G("MsgSendEventManager after insertSendTimeToPacketData. clientExt is " + strC);
                if (strC != null) {
                    cVar.a(i, strC);
                }
                com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
                bVar.a(cVar);
                dVar.a(bVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " insertSendTimeToPacketData Exception", th);
        }
    }

    public void a(@NonNull com.netease.nimlib.v2.i.a.a aVar, int i) {
        try {
            com.netease.nimlib.log.b.G("MsgSendEventManager stopTrackEvent resultCode = " + i);
            com.netease.nimlib.n.e.g gVarRemove = this.f15619a.remove(aVar.getMessageClientId());
            if (gVarRemove != null) {
                gVarRemove.c(i);
                long jA = com.netease.nimlib.n.f.a.a(gVarRemove.b());
                if (jA > 0) {
                    gVarRemove.b(jA);
                }
                gVarRemove.f(aVar.getCreateTime());
                if (i != 200) {
                    if (com.netease.nimlib.n.a.a.f15501b.containsKey(Integer.valueOf(i))) {
                        gVarRemove.k(com.netease.nimlib.n.a.a.f15501b.get(Integer.valueOf(i)));
                    } else {
                        gVarRemove.k(com.netease.nimlib.n.a.a.f15500a);
                    }
                } else {
                    gVarRemove.d(aVar.getServerIdV1() + "");
                }
                com.netease.nimlib.apm.a.a("msgSend", (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) gVarRemove);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("MsgSendEventManager", " stopTrackEvent Exception", th);
        }
    }

    private short a(com.netease.nimlib.push.packet.a aVar) {
        if (aVar == null) {
            return (short) 0;
        }
        return aVar.l();
    }
}
