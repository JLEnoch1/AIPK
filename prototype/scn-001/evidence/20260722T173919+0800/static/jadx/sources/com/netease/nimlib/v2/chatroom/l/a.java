package com.netease.nimlib.v2.chatroom.l;

import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.netease.nimlib.ipc.a.d;
import com.netease.nimlib.log.b;
import com.netease.nimlib.n.b.t;
import com.netease.nimlib.n.e.g;
import com.netease.nimlib.o.w;
import com.netease.nimlib.push.c;
import com.netease.nimlib.push.packet.c.f;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.session.ac;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, g> f17049a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Long> f17050b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Short, String> f17051c = new HashMap();

    /* JADX INFO: renamed from: com.netease.nimlib.v2.chatroom.l.a$a, reason: collision with other inner class name */
    private static class C0586a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f17052a = new a();
    }

    public static a a() {
        return C0586a.f17052a;
    }

    private short d(d dVar) {
        if (dVar == null) {
            return (short) 0;
        }
        return a(dVar.b());
    }

    public void b(@NonNull com.netease.nimlib.v2.chatroom.g.g gVar) {
        Long lRemove;
        g gVar2;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String messageClientId = gVar.getMessageClientId();
            b.G("V2ChatroomMessageSendEventManager recordStopUpload uuid = " + messageClientId);
            if (w.a((CharSequence) messageClientId) || (lRemove = this.f17050b.remove(messageClientId)) == null || lRemove.longValue() <= 0 || (gVar2 = this.f17049a.get(messageClientId)) == null) {
                return;
            }
            long jLongValue = jElapsedRealtime - lRemove.longValue();
            gVar2.d(jLongValue);
            b(gVar, jLongValue, gVar2.b());
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendEventManager", " recordStopUpload Exception", th);
        }
    }

    public void c(@NonNull com.netease.nimlib.v2.chatroom.g.g gVar) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            b.G("V2ChatroomMessageSendEventManager recordCallbackApi time = " + jElapsedRealtime);
            g gVar2 = this.f17049a.get(gVar.getMessageClientId());
            if (gVar2 == null) {
                return;
            }
            gVar2.g(com.netease.nimlib.n.f.a.b(gVar2.b(), jElapsedRealtime));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendEventManager", " recordCallbackApi Exception", th);
        }
    }

    public void a(@NonNull com.netease.nimlib.v2.chatroom.g.g gVar, long j) {
        try {
            g gVarS = g.s();
            gVarS.a(true);
            boolean zA = com.netease.nimlib.n.f.a.a();
            gVarS.b(zA);
            long jB = com.netease.nimlib.n.f.a.b(zA, j);
            gVarS.c(jB);
            gVarS.e(gVar.getMessageClientId());
            gVarS.f(gVar.getCreateTime());
            gVarS.f(gVar.getSenderId());
            String roomId = gVar.getRoomId();
            try {
                gVarS.h(Long.parseLong(roomId));
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendEventManager", String.format("failed to convert room id(%s) to long", roomId), e);
            }
            gVarS.b(t.ChatRoom.a());
            gVarS.h(c.c());
            gVarS.i(com.netease.nimlib.biz.a.c());
            b.G("V2ChatroomMessageSendEventManager startTrackEvent model = " + gVarS.n());
            this.f17049a.put(gVar.getMessageClientId(), gVarS);
            a(gVar, jB, zA);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendEventManager", " startTrackEvent Exception", th);
        }
    }

    @NonNull
    private ac d(@NonNull com.netease.nimlib.v2.chatroom.g.g gVar) {
        ac acVarB = gVar.b();
        if (acVarB != null) {
            return acVarB;
        }
        ac acVar = new ac();
        gVar.a(acVar);
        return acVar;
    }

    private g c(d dVar) {
        if (!b(dVar)) {
            return null;
        }
        String strRemove = this.f17051c.remove(Short.valueOf(d(dVar)));
        if (w.a((CharSequence) strRemove)) {
            return null;
        }
        return this.f17049a.get(strRemove);
    }

    private void b(@NonNull com.netease.nimlib.v2.chatroom.g.g gVar, long j, boolean z) {
        if (z) {
            d(gVar).c(j);
        }
    }

    public boolean b(d dVar) {
        if (dVar == null) {
            return false;
        }
        return b(dVar.b());
    }

    private Pair<String, Short> b(com.netease.nimlib.biz.d.a aVar) {
        com.netease.nimlib.push.packet.a aVarI;
        Object[] objArrH;
        if (aVar == null || (aVarI = aVar.i()) == null || !b(aVarI)) {
            return null;
        }
        Object objJ = aVar.j();
        if (!(objJ instanceof com.netease.nimlib.i.a) || (objArrH = ((com.netease.nimlib.i.a) objJ).h()) == null || objArrH.length <= 0) {
            return null;
        }
        Object obj = objArrH[0];
        if (!(obj instanceof com.netease.nimlib.v2.chatroom.g.g)) {
            return null;
        }
        String messageClientId = ((com.netease.nimlib.v2.chatroom.g.g) obj).getMessageClientId();
        if (w.a((CharSequence) messageClientId)) {
            return null;
        }
        return new Pair<>(messageClientId, Short.valueOf(aVarI.l()));
    }

    private void a(@NonNull com.netease.nimlib.v2.chatroom.g.g gVar, long j, boolean z) {
        ac acVar = new ac();
        if (z) {
            acVar.a(j);
        }
        gVar.a(acVar);
    }

    public void a(@NonNull com.netease.nimlib.v2.chatroom.g.g gVar) {
        try {
            String messageClientId = gVar.getMessageClientId();
            b.G("V2ChatroomMessageSendEventManager recordStartUpload uuid = " + messageClientId);
            if (w.a((CharSequence) messageClientId)) {
                return;
            }
            this.f17050b.put(messageClientId, Long.valueOf(SystemClock.elapsedRealtime()));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendEventManager", " recordStartUpload Exception", th);
        }
    }

    private boolean b(com.netease.nimlib.push.packet.a aVar) {
        if (aVar == null) {
            return false;
        }
        byte bJ = aVar.j();
        byte bK = aVar.k();
        if (bJ == 13 && bK == 6) {
            return true;
        }
        return bJ == 36 && bK == 6;
    }

    public void a(com.netease.nimlib.biz.d.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            Pair<String, Short> pairB = b(aVar);
            if (pairB != null && !w.a((CharSequence) pairB.first) && ((Short) pairB.second).shortValue() > 0) {
                this.f17051c.put((Short) pairB.second, (String) pairB.first);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendEventManager", " recordSerialIdOfProtocol Exception", th);
        }
    }

    public void a(d dVar) {
        if (dVar != null) {
            try {
                if (dVar.d() && b(dVar)) {
                    b.G("V2ChatroomMessageSendEventManager recordSendProtocolUi");
                    g gVarC = c(dVar);
                    if (gVarC == null) {
                        return;
                    }
                    long jA = com.netease.nimlib.n.f.a.a(gVarC.b());
                    if (jA > 0) {
                        gVarC.e(jA);
                    }
                    a(dVar, jA);
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendEventManager", " recordSendProtocolUi Exception", th);
            }
        }
    }

    public void a(d dVar, long j) {
        if (j <= 0) {
            return;
        }
        try {
            if (dVar.b() != null && b(dVar)) {
                f fVar = new f(dVar.c());
                com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
                fVar.a(cVar);
                String strC = cVar.c(39);
                ac acVarA = ac.a(strC);
                if (acVarA.a() > 0) {
                    acVarA.b(j);
                    strC = acVarA.d().toString();
                }
                b.G("V2ChatroomMessageSendEventManager after insertSendTimeToPacketData. clientExt is " + strC);
                if (strC != null) {
                    cVar.a(39, strC);
                }
                com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
                bVar.a(cVar);
                dVar.a(bVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendEventManager", " insertSendTimeToPacketData Exception", th);
        }
    }

    public void a(@NonNull com.netease.nimlib.v2.chatroom.g.g gVar, int i) {
        try {
            b.G("V2ChatroomMessageSendEventManager stopTrackEvent resultCode = " + i);
            g gVarRemove = this.f17049a.remove(gVar.getMessageClientId());
            if (gVarRemove != null) {
                gVarRemove.c(i);
                long jA = com.netease.nimlib.n.f.a.a(gVarRemove.b());
                if (jA > 0) {
                    gVarRemove.b(jA);
                }
                gVarRemove.f(gVar.getCreateTime());
                if (i != 200) {
                    if (com.netease.nimlib.n.a.a.f15501b.containsKey(Integer.valueOf(i))) {
                        gVarRemove.k(com.netease.nimlib.n.a.a.f15501b.get(Integer.valueOf(i)));
                    } else {
                        V2NIMErrorCode v2NIMErrorCodeFromCode = V2NIMErrorCode.fromCode(i);
                        if (v2NIMErrorCodeFromCode != null) {
                            gVarRemove.k(v2NIMErrorCodeFromCode.getDescription());
                        } else {
                            gVarRemove.k(com.netease.nimlib.n.a.a.f15500a);
                        }
                    }
                } else {
                    gVarRemove.d("");
                }
                com.netease.nimlib.apm.a.a("msgSend", (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) gVarRemove);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendEventManager", " stopTrackEvent Exception", th);
        }
    }

    private short a(com.netease.nimlib.push.packet.a aVar) {
        if (aVar == null) {
            return (short) 0;
        }
        return aVar.l();
    }
}
