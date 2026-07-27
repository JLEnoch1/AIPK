package com.netease.nimlib.v2;

import android.util.Pair;
import com.netease.nimlib.biz.a.a;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.n.p;
import com.netease.nimlib.plugin.interact.IMixPushInteract;
import com.netease.nimlib.sdk.superteam.SuperTeam;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncLevel;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncState;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncType;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import com.netease.nimlib.v2.h;
import com.netease.nimlib.v2.l.b.t;
import com.netease.nimlib.v2.l.b.u;
import com.netease.nimlib.v2.l.b.v;
import com.netease.nimlib.v2.l.b.w;
import com.netease.nimlib.v2.l.c.ac;
import com.netease.nimlib.v2.l.c.ad;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static void c(com.netease.nimlib.ipc.a.f fVar) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2OtherData start");
        com.netease.nimlib.log.c.b.a.c("V2SyncUtils", "syncV2OtherData after get Data,cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        cVar.a(a.EnumC0540a.UNREAD_MESSAGE.a(), fVar.e());
        cVar.a(a.EnumC0540a.YSF_UNREAD_MSG.a(), 0);
        cVar.a(a.EnumC0540a.DND_PUSH.a(), fVar.g());
        cVar.a(a.EnumC0540a.AVCHAT.a(), fVar.h());
        cVar.a(a.EnumC0540a.ROAMING_MSG.a(), fVar.i());
        cVar.a(a.EnumC0540a.BLACK_AND_MUTE.a(), fVar.j());
        cVar.a(a.EnumC0540a.FREIND_LIST.a(), fVar.k());
        cVar.a(a.EnumC0540a.MY_INFO.a(), fVar.d());
        cVar.a(a.EnumC0540a.FRIEND_INFO.a(), fVar.l());
        cVar.a(a.EnumC0540a.MSG_READ.a(), fVar.m());
        cVar.a(a.EnumC0540a.DONNOP_PUSH.a(), fVar.o());
        cVar.a(a.EnumC0540a.ROAM_DELETE_MSG.a(), fVar.p());
        if (com.netease.nimlib.c.f().sessionReadAck) {
            long jQ = fVar.q();
            cVar.a(a.EnumC0540a.SESSION_ACK_LIST.a(), jQ);
            com.netease.nimlib.log.c.b.a.c("V2SyncUtils", "syncV2OtherData session ack list, syncTimeTag=" + jQ);
        }
        cVar.a(a.EnumC0540a.ROBOT_LIST.a(), fVar.r());
        cVar.a(a.EnumC0540a.BROADCAST_MSG.a(), fVar.s());
        cVar.a(a.EnumC0540a.SIGNALLING_MSG.a(), fVar.t());
        if (com.netease.nimlib.c.f().sessionReadAck) {
            long jY = fVar.y();
            com.netease.nimlib.log.c.b.a.c("V2SyncUtils", "syncV2OtherData super team session ack list, syncTimeTag=" + jY);
            cVar.a(a.EnumC0540a.SUPERTEAM_SESSION_ACK_LIST.a(), jY);
        }
        cVar.a(a.EnumC0540a.MSG_DELETE_SELF.a(), fVar.z());
        if (com.netease.nimlib.c.f().notifyStickTopSession) {
            cVar.a(a.EnumC0540a.STICK_TOP_SESSION.a(), fVar.A());
        }
        cVar.a(a.EnumC0540a.SESSION_HISTORY_MSGS_DELETE.a(), fVar.B());
        cVar.a(a.EnumC0540a.SUPER_ROAMING_MSG.a(), fVar.w());
        cVar.a(a.EnumC0540a.ROAM_SUPERTEAM_DELETE_MSG.a(), fVar.x());
        com.netease.nimlib.log.c.b.a.c("V2SyncUtils", "syncV2OtherData before send request,cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2OtherData request sync time tags : " + fVar);
        u uVar = new u();
        uVar.a(cVar);
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.b(uVar) { // from class: com.netease.nimlib.v2.h.3
            @Override // com.netease.nimlib.biz.g.b, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                super.a(aVar);
                p.a(aVar.n(), aVar.r());
                com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2OtherData end,response is : " + aVar.n());
                h.b(aVar);
            }
        });
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2OtherData send login v2 sync data request");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(final List<List<Pair<String, Long>>> list, final int i) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "sendSyncSuperTeamRequestOneByOne, teamTagList is empty");
            return;
        }
        if (i >= list.size()) {
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "sendSyncSuperTeamRequestOneByOne, index =" + i + ", all request completed");
            com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_SUPER_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED, (V2NIMError) null);
            return;
        }
        List<Pair<String, Long>> list2 = list.get(i);
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "sendSyncSuperTeamRequestOneByOne, index =" + i + ", currentTagList.size = " + list2.size());
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.b(new v(list2)) { // from class: com.netease.nimlib.v2.h.5
            @Override // com.netease.nimlib.biz.g.b, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "sendSyncSuperTeamRequestOneByOne, index =" + i + ", code=" + aVar.r());
                if (aVar.n()) {
                    h.d(list, i + 1);
                } else {
                    com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_SUPER_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED, new com.netease.nimlib.v2.f.a(aVar.r()));
                }
            }
        });
    }

    private static void b(com.netease.nimlib.ipc.a.f fVar) {
        com.netease.nimlib.v2.k.d.a();
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2Team start");
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(a.EnumC0540a.TINFO.a(), fVar.f());
        cVar.a(a.EnumC0540a.SUPER_TINFO.a(), fVar.u());
        cVar.a(a.EnumC0540a.MY_TLIST.a(), fVar.n());
        cVar.a(a.EnumC0540a.MY_SUPER_TLIST.a(), fVar.v());
        u uVar = new u();
        uVar.a(cVar);
        com.netease.nimlib.biz.i.a().a((com.netease.nimlib.biz.g.b) new AnonymousClass1(uVar, fVar));
    }

    public static void a() {
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncData");
        com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_MAIN, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_SYNCING, (V2NIMError) null);
        com.netease.nimlib.ipc.a.f fVarP = l.P();
        p.a();
        b(fVarP);
    }

    /* JADX INFO: renamed from: com.netease.nimlib.v2.h$1, reason: invalid class name */
    static class AnonymousClass1 extends com.netease.nimlib.biz.g.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.netease.nimlib.ipc.a.f f17252b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(com.netease.nimlib.biz.d.a aVar, com.netease.nimlib.ipc.a.f fVar) {
            super(aVar);
            this.f17252b = fVar;
        }

        @Override // com.netease.nimlib.biz.g.b, com.netease.nimlib.biz.g.d
        public void a(com.netease.nimlib.biz.e.a aVar) {
            super.a(aVar);
            if (!aVar.n()) {
                com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2Team fail");
                p.a(false, aVar.r());
                com.netease.nimlib.v2.k.d.a(new com.netease.nimlib.v2.f.a(aVar.r()));
            } else {
                com.netease.nimlib.v2.k.d.b();
                com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2Team success");
                final com.netease.nimlib.ipc.a.f fVar = this.f17252b;
                h.a((a<Boolean>) new a() { // from class: com.netease.nimlib.v2.i
                    @Override // com.netease.nimlib.v2.a
                    public final void onCallback(Object obj) {
                        h.AnonymousClass1.a(fVar, (Boolean) obj);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(com.netease.nimlib.ipc.a.f fVar, Boolean bool) {
            if (Boolean.TRUE.equals(bool)) {
                com.netease.nimlib.v2.conversation.cache.a.a().f();
                com.netease.nimlib.v2.conversation.cache.a.a().g();
            }
            h.c(fVar);
        }
    }

    public static void a(final a<Boolean> aVar) {
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2Conversation start ");
        com.netease.nimlib.v2.k.b.a();
        com.netease.nimlib.v2.conversation.cache.b.a().a(true);
        long jB = com.netease.nimlib.v2.n.b.b();
        if (com.netease.nimlib.v2.n.b.a()) {
            com.netease.nimlib.v2.n.b.a(com.netease.nimlib.e.b(), false);
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncConversations reset cursor");
            jB = 0;
        }
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.b(new t(jB)) { // from class: com.netease.nimlib.v2.h.2
            @Override // com.netease.nimlib.biz.g.b, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                super.a(aVar2);
                if (aVar2.n()) {
                    com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2Conversation success");
                    ac acVar = (ac) aVar2;
                    com.netease.nimlib.v2.conversation.cache.b.a().a(acVar.b(), acVar.a());
                    com.netease.nimlib.v2.conversation.cache.a.a().i();
                    com.netease.nimlib.v2.conversation.cache.b.a().a(false);
                    com.netease.nimlib.v2.k.b.b();
                    com.netease.nimlib.v2.conversation.cache.b.a().c();
                } else {
                    com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2Conversation fail");
                    com.netease.nimlib.v2.conversation.cache.b.a().a(false);
                    com.netease.nimlib.v2.k.b.a(new com.netease.nimlib.v2.f.a(aVar2.r()));
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.onCallback(Boolean.valueOf(aVar2.n()));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "processV2SyncResponse start");
        IMixPushInteract iMixPushInteract = (IMixPushInteract) com.netease.nimlib.plugin.interact.b.a().a(IMixPushInteract.class);
        if (iMixPushInteract != null) {
            iMixPushInteract.a();
        }
        long jA = ((ad) aVar).a();
        if (jA == 0) {
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "this is fake sync response in ui process");
            return;
        }
        com.netease.nimlib.e.d(false);
        if (aVar.n()) {
            l.o(jA);
            com.netease.nimlib.session.a.d.a().a(jA);
            com.netease.nimlib.v2.conversation.cache.a.a().e();
        }
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "SDK login sync data completed");
        com.netease.nimlib.e.i();
        com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_MAIN, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED, (V2NIMError) null);
        V2NIMDataSyncLevel v2NIMDataSyncLevelL = com.netease.nimlib.push.h.k().l();
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2OtherData syncLevel = " + v2NIMDataSyncLevelL);
        if (v2NIMDataSyncLevelL == null || v2NIMDataSyncLevelL == V2NIMDataSyncLevel.V2NIM_DATA_SYNC_TYPE_LEVEL_FULL) {
            a((List<V2NIMConversation>) null);
            b((List<V2NIMConversation>) null);
        }
    }

    private static void a(List<V2NIMConversation> list) {
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2TeamMembers start");
        if (!com.netease.nimlib.c.o()) {
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2TeamMembers disable");
            return;
        }
        com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_SYNCING, (V2NIMError) null);
        ArrayList<Team> arrayListQueryAllTeams = TeamDBHelper.queryAllTeams();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Team team : arrayListQueryAllTeams) {
            long jD = l.d(team.getId());
            if (jD == 0) {
                arrayList.add(team.getId());
            }
            if (jD == 0 || ((com.netease.nimlib.team.c) team).d() > jD) {
                map.put(team.getId(), Long.valueOf(jD));
            }
        }
        if (!arrayList.isEmpty()) {
            TeamDBHelper.clearTeamMembers(false, arrayList);
        }
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2TeamMembers clear team member dirty data, size =" + arrayList.size() + " , data = " + arrayList);
        if (map.isEmpty()) {
            com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED, (V2NIMError) null);
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2TeamMembers no need to sync team member info ");
            return;
        }
        List<List<Pair<String, Long>>> listA = a(map, list);
        if (com.netease.nimlib.o.f.d((Collection) listA)) {
            c(listA, 0);
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2TeamMembers, request amount = " + listA.size() + " , data = " + listA);
            return;
        }
        com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED, (V2NIMError) null);
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2TeamMembers, no need to sync super team member info ");
    }

    private static void b(List<V2NIMConversation> list) {
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2SuperTeamMembers start");
        if (!com.netease.nimlib.c.p()) {
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2SuperTeamMembers disable");
            return;
        }
        com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_SUPER_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_SYNCING, (V2NIMError) null);
        ArrayList<SuperTeam> arrayListQueryAllSuperTeams = SuperTeamDBHelper.queryAllSuperTeams();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (SuperTeam superTeam : arrayListQueryAllSuperTeams) {
            long jE = l.e(superTeam.getId());
            if (jE == 0) {
                arrayList.add(superTeam.getId());
            }
            if (jE == 0 || ((com.netease.nimlib.superteam.b) superTeam).d() > jE) {
                if (superTeam.getMemberLimit() > 2000) {
                    map.put(superTeam.getId(), Long.valueOf(jE));
                } else {
                    map2.put(superTeam.getId(), Long.valueOf(jE));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            SuperTeamDBHelper.clearTeamMembers(false, arrayList);
        }
        if (map.isEmpty() && map2.isEmpty()) {
            com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_SUPER_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED, (V2NIMError) null);
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2SuperTeamMembers, no need to sync team member info ");
            return;
        }
        List<List<Pair<String, Long>>> listA = a(map, map2, list);
        if (com.netease.nimlib.o.f.d((Collection) listA)) {
            d(listA, 0);
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2SuperTeamMembers, request amount = " + listA.size() + " , data = " + listA);
            return;
        }
        com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_SUPER_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED, (V2NIMError) null);
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "syncV2SuperTeamMembers, no need to sync super team member info ");
    }

    private static List<List<Pair<String, Long>>> a(Map<String, Long> map, List<V2NIMConversation> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (com.netease.nimlib.o.f.d((Collection) list)) {
            for (V2NIMConversation v2NIMConversation : list) {
                if (v2NIMConversation.getType() == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM) {
                    String strConversationTargetId = V2NIMConversationIdUtil.conversationTargetId(v2NIMConversation.getConversationId());
                    if (map.containsKey(strConversationTargetId)) {
                        arrayList2.add(new Pair(strConversationTargetId, map.remove(strConversationTargetId)));
                    }
                }
            }
        }
        if (map.size() > 0) {
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                arrayList2.add(new Pair(entry.getKey(), entry.getValue()));
            }
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            int iMin = Math.min(size - i, 2000) + i;
            arrayList.add(arrayList2.subList(i, iMin));
            i = iMin;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(final List<List<Pair<String, Long>>> list, final int i) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "sendSyncTeamRequestOneByOne, teamTagList is empty");
            return;
        }
        if (i >= list.size()) {
            com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "sendSyncTeamRequestOneByOne, index =" + i + ", all request completed");
            com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED, (V2NIMError) null);
            return;
        }
        List<Pair<String, Long>> list2 = list.get(i);
        com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "sendSyncTeamRequestOneByOne, index =" + i + ", currentTagList.size = " + list2.size());
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.b(new w(list2)) { // from class: com.netease.nimlib.v2.h.4
            @Override // com.netease.nimlib.biz.g.b, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                com.netease.nimlib.log.c.b.a.d("V2SyncUtils", "sendSyncTeamRequestOneByOne, index =" + i + ", code=" + aVar.r());
                if (aVar.n()) {
                    h.c(list, i + 1);
                } else {
                    com.netease.nimlib.i.c.a(V2NIMDataSyncType.V2NIM_DATA_SYNC_TEAM_MEMBER, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_COMPLETED, new com.netease.nimlib.v2.f.a(aVar.r()));
                }
            }
        });
    }

    private static List<List<Pair<String, Long>>> a(Map<String, Long> map, Map<String, Long> map2, List<V2NIMConversation> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (com.netease.nimlib.o.f.d((Collection) list)) {
            for (V2NIMConversation v2NIMConversation : list) {
                if (v2NIMConversation.getType() == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM) {
                    String strConversationTargetId = V2NIMConversationIdUtil.conversationTargetId(v2NIMConversation.getConversationId());
                    if (map.containsKey(strConversationTargetId)) {
                        arrayList2.add(new Pair(strConversationTargetId, map.remove(strConversationTargetId)));
                    } else if (map2.containsKey(strConversationTargetId)) {
                        arrayList3.add(new Pair(strConversationTargetId, map2.remove(strConversationTargetId)));
                    }
                }
            }
        }
        if (map.size() > 0) {
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                arrayList2.add(new Pair(entry.getKey(), entry.getValue()));
            }
        }
        if (map2.size() > 0) {
            for (Map.Entry<String, Long> entry2 : map2.entrySet()) {
                arrayList3.add(new Pair(entry2.getKey(), entry2.getValue()));
            }
        }
        int size = arrayList2.size();
        int size2 = arrayList3.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= size && i2 >= size2) {
                return arrayList;
            }
            ArrayList arrayList4 = new ArrayList();
            int iMin = Math.min(size - i, 10);
            if (i < size) {
                int i3 = i + iMin;
                arrayList4.addAll(arrayList2.subList(i, i3));
                i = i3;
            }
            int iMin2 = Math.min(size2 - i2, 500 - iMin);
            if (i2 < size2) {
                int i4 = iMin2 + i2;
                arrayList4.addAll(arrayList3.subList(i2, i4));
                i2 = i4;
            }
            arrayList.add(arrayList4);
        }
    }
}
