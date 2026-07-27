package com.netease.nimlib.biz.f;

import android.text.TextUtils;
import android.util.Pair;
import com.netease.nimlib.biz.d.l.s;
import com.netease.nimlib.biz.d.l.t;
import com.netease.nimlib.biz.d.l.u;
import com.netease.nimlib.biz.d.l.v;
import com.netease.nimlib.biz.d.l.w;
import com.netease.nimlib.biz.e.l.x;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.RequestCallbackWrapper;
import com.netease.nimlib.sdk.antispam.model.AntiSpamConfig;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.TeamMessageReceipt;
import com.netease.nimlib.sdk.msg.model.TeamMsgAckInfo;
import com.netease.nimlib.sdk.team.TeamService;
import com.netease.nimlib.sdk.team.constant.TeamAllMuteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamBeInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamExtensionUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamFieldEnum;
import com.netease.nimlib.sdk.team.constant.TeamInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.VerifyTypeEnum;
import com.netease.nimlib.sdk.team.model.CreateTeamResult;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.team.model.TeamInfoResult;
import com.netease.nimlib.sdk.team.model.TeamMember;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import com.netease.nimlib.team.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class n extends com.netease.nimlib.i.k implements TeamService {
    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> acceptInvite(String str, String str2) {
        s sVar = new s(str, str2, null, true);
        sVar.a(b());
        com.netease.nimlib.biz.i.a().a(sVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<TeamMember>> addManagers(final String str, final List<String> list) {
        com.netease.nimlib.biz.d.l.b bVar = new com.netease.nimlib.biz.d.l.b(str, list, true);
        final com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(bVar) { // from class: com.netease.nimlib.biz.f.n.2
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                lVarB.a(aVar.r());
                if (aVar.n()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        com.netease.nimlib.team.f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(str, (String) it.next());
                        if (fVarQueryTeamMember != null) {
                            fVarQueryTeamMember.a(TeamMemberType.Manager);
                            arrayList.add(fVarQueryTeamMember);
                        }
                    }
                    TeamDBHelper.saveTeamMembers(arrayList);
                    lVarB.a(arrayList);
                }
                lVarB.o();
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<String>> addMembers(String str, List<String> list) {
        a(str, list, (String) null, (String) null);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<String>> addMembersEx(String str, List<String> list, String str2, String str3) {
        a(str, list, str2, str3);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Team> applyJoinTeam(String str, String str2) {
        com.netease.nimlib.biz.d.l.m mVar = new com.netease.nimlib.biz.d.l.m(str, str2);
        mVar.a(b());
        com.netease.nimlib.biz.i.a().a(mVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<CreateTeamResult> createTeam(Map<TeamFieldEnum, Serializable> map, TeamTypeEnum teamTypeEnum, String str, List<String> list) {
        return createTeam(map, teamTypeEnum, str, list, null);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> declineInvite(String str, String str2, String str3) {
        s sVar = new s(str, str2, str3, false);
        sVar.a(b());
        com.netease.nimlib.biz.i.a().a(sVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> dismissTeam(String str) {
        com.netease.nimlib.biz.d.l.d dVar = new com.netease.nimlib.biz.d.l.d();
        dVar.a(str);
        dVar.a(b());
        com.netease.nimlib.biz.i.a().a(dVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<TeamMsgAckInfo> fetchTeamMessageReceiptDetail(IMMessage iMMessage) {
        a(b(), (com.netease.nimlib.v2.i.a.a) iMMessage, true, (Set<String>) null, false);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Map<String, String>> getMemberInvitor(String str, List<String> list) {
        com.netease.nimlib.i.l lVarB = b();
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty() || list.size() > 200) {
            lVarB.a(414).o();
            return null;
        }
        List<com.netease.nimlib.team.f> listQueryMemberListByAccids = TeamDBHelper.queryMemberListByAccids(str, list);
        boolean z = listQueryMemberListByAccids == null || listQueryMemberListByAccids.size() == 0 || listQueryMemberListByAccids.size() != list.size();
        HashMap map = new HashMap(list.size());
        if (!z) {
            for (String str2 : list) {
                Iterator<com.netease.nimlib.team.f> it = listQueryMemberListByAccids.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.netease.nimlib.team.f next = it.next();
                    if (TextUtils.equals(str2, next.getAccount())) {
                        if (next.getInvitorAccid() == null) {
                            z = true;
                            break;
                        }
                        map.put(str2, next.getInvitorAccid());
                    }
                }
                if (z) {
                    break;
                }
            }
        }
        if (!z) {
            z = map.size() != list.size();
        }
        if (z) {
            com.netease.nimlib.biz.d.l.g gVar = new com.netease.nimlib.biz.d.l.g(str, list);
            gVar.a(lVarB);
            com.netease.nimlib.biz.i.a().a(gVar);
        } else {
            lVarB.b(map).o();
        }
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> muteAllTeamMember(String str, boolean z) {
        com.netease.nimlib.biz.d.l.q qVar = new com.netease.nimlib.biz.d.l.q(str, (z ? TeamAllMuteModeEnum.MuteNormal : TeamAllMuteModeEnum.Cancel).getValue());
        qVar.a(b());
        com.netease.nimlib.biz.i.a().a(qVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> muteTeam(String str, TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnum) {
        long memberBits = TeamDBHelper.getMemberBits(str);
        com.netease.nimlib.log.c.b.a.d("TeamService", String.format("muteTeam, teamId=%s, notifyType=%s, bits=%s", str, teamMessageNotifyTypeEnum, Long.valueOf(memberBits)));
        if (teamMessageNotifyTypeEnum == TeamMessageNotifyTypeEnum.All) {
            memberBits = com.netease.nimlib.team.a.b(com.netease.nimlib.team.a.a(memberBits, false), false);
        } else if (teamMessageNotifyTypeEnum == TeamMessageNotifyTypeEnum.Manager) {
            memberBits = com.netease.nimlib.team.a.b(com.netease.nimlib.team.a.a(memberBits, false), true);
        } else if (teamMessageNotifyTypeEnum == TeamMessageNotifyTypeEnum.Mute) {
            memberBits = com.netease.nimlib.team.a.b(com.netease.nimlib.team.a.a(memberBits, true), false);
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, str);
        cVar.a(7, memberBits);
        return a(cVar, true);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> muteTeamMember(String str, String str2, boolean z) {
        com.netease.nimlib.biz.d.l.p pVar = new com.netease.nimlib.biz.d.l.p(str, str2, z);
        pVar.a(b());
        com.netease.nimlib.biz.i.a().a(pVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> passApply(String str, String str2) {
        return a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.biz.d.l.r(str, str2, null, true));
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<TeamMember>> queryMemberList(final String str) {
        boolean zA;
        final com.netease.nimlib.i.l lVarB = b();
        if (b(str)) {
            zA = false;
        } else {
            zA = a(str);
            if (!zA) {
                a(str, lVarB);
                return null;
            }
        }
        com.netease.nimlib.biz.d.l.i iVar = new com.netease.nimlib.biz.d.l.i();
        iVar.a(str);
        iVar.a(zA ? 0L : com.netease.nimlib.biz.l.d(str));
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(iVar) { // from class: com.netease.nimlib.biz.f.n.4
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                try {
                    n.this.a(str, lVarB);
                } catch (Throwable th) {
                    lVarB.a(th).o();
                }
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public List<TeamMember> queryMutedTeamMembers(String str) {
        return TeamDBHelper.queryMutedMemberList(str);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Team> queryTeam(String str) {
        com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.team.c cVarQueryTeam = TeamDBHelper.queryTeam(str);
        if (cVarQueryTeam == null) {
            searchTeam(str);
            return null;
        }
        a(lVarB, 200, cVarQueryTeam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public Team queryTeamBlock(String str) {
        return TeamDBHelper.queryTeam(str);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public int queryTeamCountBlock() {
        return TeamDBHelper.queryTeamCount();
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public int queryTeamCountByTypeBlock(TeamTypeEnum teamTypeEnum) {
        return TeamDBHelper.queryTeamCountByType(teamTypeEnum);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<Team>> queryTeamList() {
        b().b(TeamDBHelper.queryAllTeams()).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public List<Team> queryTeamListBlock() {
        return TeamDBHelper.queryAllTeams();
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<Team>> queryTeamListById(List<String> list) {
        b().b(TeamDBHelper.queryTeamListById(list)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public List<Team> queryTeamListByIdBlock(List<String> list) {
        return TeamDBHelper.queryTeamListById(list);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<Team>> queryTeamListByType(TeamTypeEnum teamTypeEnum) {
        b().b(TeamDBHelper.queryTeamListByType(teamTypeEnum)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public List<Team> queryTeamListByTypeBlock(TeamTypeEnum teamTypeEnum) {
        return TeamDBHelper.queryTeamListByType(teamTypeEnum);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<TeamMember> queryTeamMember(final String str, final String str2) {
        final com.netease.nimlib.i.l lVarB = b();
        if (!b(str)) {
            a(str, str2, lVarB);
            return null;
        }
        com.netease.nimlib.biz.d.l.i iVar = new com.netease.nimlib.biz.d.l.i();
        iVar.a(str);
        iVar.a(com.netease.nimlib.biz.l.d(str));
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(iVar) { // from class: com.netease.nimlib.biz.f.n.5
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                try {
                    n.this.a(str, str2, lVarB);
                } catch (Throwable th) {
                    lVarB.a(th).o();
                }
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public TeamMember queryTeamMemberBlock(String str, String str2) {
        return TeamDBHelper.queryTeamMember(str, str2);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public TeamMsgAckInfo queryTeamMessageReceiptDetailBlock(IMMessage iMMessage) {
        return a(iMMessage, true, (Set<String>) null);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> quitTeam(String str) {
        com.netease.nimlib.biz.d.l.o oVar = new com.netease.nimlib.biz.d.l.o();
        oVar.a(str);
        oVar.a(b());
        com.netease.nimlib.biz.i.a().a(oVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public void refreshTeamMessageReceipt(List<IMMessage> list) {
        if (!com.netease.nimlib.c.f().enableTeamMsgAck) {
            com.netease.nimlib.log.c.b.a.N("team msg ack is disabled");
        } else {
            if (list == null) {
                return;
            }
            b(new ArrayList(list));
        }
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> rejectApply(String str, String str2, String str3) {
        return a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.biz.d.l.r(str, str2, str3, false));
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<TeamMember>> removeManagers(final String str, final List<String> list) {
        com.netease.nimlib.biz.d.l.b bVar = new com.netease.nimlib.biz.d.l.b(str, list, false);
        final com.netease.nimlib.i.l lVarB = b();
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(bVar) { // from class: com.netease.nimlib.biz.f.n.3
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                lVarB.a(aVar.r());
                if (aVar.n()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        com.netease.nimlib.team.f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(str, (String) it.next());
                        if (fVarQueryTeamMember != null) {
                            fVarQueryTeamMember.a(TeamMemberType.Normal);
                            arrayList.add(fVarQueryTeamMember);
                        }
                    }
                    TeamDBHelper.saveTeamMembers(arrayList);
                    lVarB.a(arrayList);
                }
                lVarB.o();
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> removeMember(String str, String str2) {
        com.netease.nimlib.biz.d.l.n nVar = new com.netease.nimlib.biz.d.l.n();
        nVar.a(str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        nVar.a((List<String>) arrayList);
        nVar.a(b());
        com.netease.nimlib.biz.i.a().a(nVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> removeMembers(String str, List<String> list) {
        com.netease.nimlib.biz.d.l.n nVar = new com.netease.nimlib.biz.d.l.n();
        nVar.a(str);
        nVar.a(list);
        nVar.a(b());
        com.netease.nimlib.biz.i.a().a(nVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Team> searchTeam(String str) {
        com.netease.nimlib.biz.d.l.k kVar = new com.netease.nimlib.biz.d.l.k();
        kVar.a(str);
        kVar.a(b());
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(kVar, com.netease.nimlib.biz.g.a.f14841c));
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<String>> searchTeamIdByName(String str) {
        b().b(TeamDBHelper.queryTeamIdByName(str)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<IMMessage>> searchTeamMsgByKeyword(long j, long j2, long j3, String str, int i, boolean z) {
        t tVar = new t(j, j2, j3, str, i, z);
        tVar.a(b());
        com.netease.nimlib.biz.i.a().a(tVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<Team>> searchTeamsByKeyword(String str) {
        b().b(TeamDBHelper.searchTeamsByKeyword(str)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> sendTeamMessageReceipt(IMMessage iMMessage) {
        com.netease.nimlib.i.l lVarB = b();
        if (!com.netease.nimlib.c.f().enableTeamMsgAck) {
            com.netease.nimlib.log.c.b.a.N("team msg ack is disabled");
            lVarB.a(1000).o();
            return null;
        }
        if (!iMMessage.needMsgAck()) {
            com.netease.nimlib.log.c.b.a.N("msg not need ack");
            lVarB.a(200).o();
            return null;
        }
        if (iMMessage.hasSendAck()) {
            com.netease.nimlib.log.c.b.a.N("msg has send ack");
            lVarB.a(200).o();
            return null;
        }
        com.netease.nimlib.team.g.c().a(iMMessage.getUuid(), lVarB);
        com.netease.nimlib.team.j.b().a(iMMessage);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<List<TeamMember>> transferTeam(String str, String str2, boolean z) {
        u uVar = new u(str, str2, z);
        uVar.a(b());
        com.netease.nimlib.biz.i.a().a(uVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> updateMemberNick(String str, String str2, String str3) {
        boolean zEquals = str2.equals(com.netease.nimlib.e.b());
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, str);
        cVar.a(5, str3);
        if (!zEquals) {
            cVar.a(3, str2);
        }
        return a(cVar, zEquals);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> updateMyMemberExtension(String str, Map<String, Object> map) {
        return a(str, com.netease.nimlib.e.b(), map);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> updateMyTeamNick(String str, String str2) {
        return updateMemberNick(str, com.netease.nimlib.e.b(), str2);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> updateName(String str, String str2) {
        return updateTeam(str, TeamFieldEnum.Name, str2);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> updateTeam(String str, TeamFieldEnum teamFieldEnum, Serializable serializable) {
        HashMap map = new HashMap(1);
        map.put(teamFieldEnum, serializable);
        return updateTeamFields(str, map);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> updateTeamFields(String str, Map<TeamFieldEnum, Serializable> map) {
        return updateTeamFields(str, map, null);
    }

    private void b(Map<TeamFieldEnum, Serializable> map) {
        for (Map.Entry<TeamFieldEnum, Serializable> entry : map.entrySet()) {
            if (!entry.getKey().getFieldType().isInstance(entry.getValue())) {
                throw new IllegalArgumentException("type of TeamFieldEnum." + entry.getKey().name() + " wrong, should be " + entry.getKey().getFieldType().getName());
            }
            if (entry.getKey() == TeamFieldEnum.undefined) {
                throw new IllegalArgumentException("undefined team field");
            }
        }
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<CreateTeamResult> createTeam(Map<TeamFieldEnum, Serializable> map, TeamTypeEnum teamTypeEnum, String str, List<String> list, AntiSpamConfig antiSpamConfig) {
        com.netease.nimlib.biz.i.a().a(a(map, teamTypeEnum, str, list, antiSpamConfig));
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<TeamMsgAckInfo> fetchTeamMessageReceiptDetail(IMMessage iMMessage, Set<String> set) {
        a(b(), (com.netease.nimlib.v2.i.a.a) iMMessage, false, set, false);
        return null;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public TeamMsgAckInfo queryTeamMessageReceiptDetailBlock(IMMessage iMMessage, Set<String> set) {
        return a(iMMessage, false, set);
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<Void> updateTeamFields(String str, Map<TeamFieldEnum, Serializable> map, AntiSpamConfig antiSpamConfig) {
        if (map.containsKey(TeamFieldEnum.AllMute)) {
            throw new IllegalArgumentException("unsupported team field：AllMute");
        }
        if (map.containsKey(TeamFieldEnum.Ext_Server_Only)) {
            throw new IllegalArgumentException("unsupported team field：ext server only");
        }
        b(map);
        com.netease.nimlib.push.packet.b.c cVarA = a(map);
        cVarA.a(1, str);
        w wVar = new w();
        wVar.a(cVarA);
        wVar.a(b());
        if (antiSpamConfig != null) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            String antiSpamBusinessId = antiSpamConfig.getAntiSpamBusinessId();
            if (!TextUtils.isEmpty(antiSpamBusinessId)) {
                cVar.a(1, antiSpamBusinessId);
            }
            wVar.b(cVar);
        }
        com.netease.nimlib.biz.i.a().a(wVar);
        return null;
    }

    private com.netease.nimlib.push.packet.b.c a(Map<TeamFieldEnum, Serializable> map) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (map != null && map.size() > 0) {
            for (Map.Entry<TeamFieldEnum, Serializable> entry : map.entrySet()) {
                if (entry.getKey().getFieldType() == String.class) {
                    cVar.a(entry.getKey().getValue(), (String) entry.getValue());
                } else if (entry.getKey().getFieldType() == VerifyTypeEnum.class) {
                    cVar.a(entry.getKey().getValue(), ((VerifyTypeEnum) entry.getValue()).getValue());
                } else if (entry.getKey().getFieldType() == TeamInviteModeEnum.class) {
                    cVar.a(entry.getKey().getValue(), ((TeamInviteModeEnum) entry.getValue()).getValue());
                } else if (entry.getKey().getFieldType() == TeamBeInviteModeEnum.class) {
                    cVar.a(entry.getKey().getValue(), ((TeamBeInviteModeEnum) entry.getValue()).getValue());
                } else if (entry.getKey().getFieldType() == TeamUpdateModeEnum.class) {
                    cVar.a(entry.getKey().getValue(), ((TeamUpdateModeEnum) entry.getValue()).getValue());
                } else if (entry.getKey().getFieldType() == TeamExtensionUpdateModeEnum.class) {
                    cVar.a(entry.getKey().getValue(), ((TeamExtensionUpdateModeEnum) entry.getValue()).getValue());
                } else if (entry.getKey().getFieldType() == Integer.class) {
                    cVar.a(entry.getKey().getValue(), ((Integer) entry.getValue()).intValue());
                }
            }
        }
        return cVar;
    }

    @Override // com.netease.nimlib.sdk.team.TeamService
    public InvocationFuture<TeamInfoResult> searchTeam(List<Long> list) {
        final com.netease.nimlib.i.l lVarB = b();
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            lVarB.b((Object) null).o();
            return null;
        }
        if (list.size() > 10) {
            list = list.subList(0, 10);
        }
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.l.j(list)) { // from class: com.netease.nimlib.biz.f.n.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                com.netease.nimlib.biz.e.l.i iVar = (com.netease.nimlib.biz.e.l.i) aVar;
                if (!iVar.n() && iVar.r() != 816) {
                    n.this.a(lVarB, aVar.r(), "search team failed");
                    return;
                }
                List<com.netease.nimlib.push.packet.b.c> listA = iVar.a();
                List<Long> listB = iVar.b();
                n.this.a(lVarB, new com.netease.nimlib.team.d(iVar.r(), com.netease.nimlib.o.f.c(listA, new f.b() { // from class: id5
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return c.a((com.netease.nimlib.push.packet.b.c) obj);
                    }
                }), listB));
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, com.netease.nimlib.i.l lVar) {
        lVar.b(TeamDBHelper.queryMemberList(str)).o();
    }

    private boolean b(String str) {
        long jQueryMemberTimetag = TeamDBHelper.queryMemberTimetag(str);
        long jD = com.netease.nimlib.biz.l.d(str);
        return jD == 0 || jD < jQueryMemberTimetag;
    }

    private static void b(List<com.netease.nimlib.v2.i.a.a> list) {
        final List<com.netease.nimlib.v2.i.a.a> listD = com.netease.nimlib.team.g.c().d(list);
        List<Pair<String, Long>> listA = a(listD);
        if (listA == null || listA.isEmpty()) {
            return;
        }
        com.netease.nimlib.log.c.b.a.N("refresh team message receipts, size=" + listA.size());
        com.netease.nimlib.biz.d.l.e eVar = new com.netease.nimlib.biz.d.l.e(listA);
        eVar.b(true);
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(eVar) { // from class: com.netease.nimlib.biz.f.n.8
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (aVar.n()) {
                    com.netease.nimlib.biz.c.i.q.a(((com.netease.nimlib.biz.e.l.w) aVar).a());
                    return;
                }
                com.netease.nimlib.team.g.c().e(listD);
                com.netease.nimlib.log.c.b.a.N("refresh team mag ack info failed, code=" + aVar.r());
            }
        });
    }

    private static void a(com.netease.nimlib.i.l lVar, int i, Team team) {
        lVar.a(i).a(team).o();
    }

    private boolean a(String str) {
        com.netease.nimlib.team.c cVarQueryTeam = TeamDBHelper.queryTeam(str);
        return (cVarQueryTeam == null || TeamDBHelper.queryMemberCount(str) == cVarQueryTeam.getMemberCount()) ? false : true;
    }

    public InvocationFuture<Void> a(String str, String str2, Map<String, Object> map) {
        boolean zEquals = str2.equals(com.netease.nimlib.e.b());
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, str);
        cVar.a(12, com.netease.nimlib.session.j.a(map));
        if (!zEquals) {
            cVar.a(3, str2);
        }
        return a(cVar, zEquals);
    }

    private InvocationFuture<Void> a(com.netease.nimlib.push.packet.b.c cVar, boolean z) {
        v vVar = new v(z);
        vVar.a(cVar);
        vVar.a(b());
        com.netease.nimlib.biz.i.a().a(vVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final com.netease.nimlib.i.l lVar) {
        Set<String> setQueryMemberAccountList = TeamDBHelper.queryMemberAccountList(str);
        ArrayList arrayList = new ArrayList();
        for (String str2 : setQueryMemberAccountList) {
            if (com.netease.nimlib.user.c.d(str2)) {
                arrayList.add(str2);
            }
        }
        if (!arrayList.isEmpty()) {
            com.netease.nimlib.user.c.a(arrayList, new RequestCallbackWrapper<ArrayList<com.netease.nimlib.user.b>>() { // from class: com.netease.nimlib.biz.f.n.6
                @Override // com.netease.nimlib.sdk.RequestCallbackWrapper
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onResult(int i, ArrayList<com.netease.nimlib.user.b> arrayList2, Throwable th) {
                    n.this.b(str, lVar);
                }
            });
        } else {
            b(str, lVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, com.netease.nimlib.i.l lVar) {
        com.netease.nimlib.team.f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(str, str2);
        if (fVarQueryTeamMember != null) {
            lVar.b(fVarQueryTeamMember);
        } else {
            lVar.a(404);
        }
        lVar.o();
    }

    private InvocationFuture<Void> a(com.netease.nimlib.biz.d.a aVar) {
        aVar.a(b());
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(aVar) { // from class: com.netease.nimlib.biz.f.n.7
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                ((com.netease.nimlib.i.l) this.h.j()).a(aVar2.r()).o();
            }
        });
        return null;
    }

    public static void a(final com.netease.nimlib.i.l lVar, final com.netease.nimlib.v2.i.a.a aVar, final boolean z, final Set<String> set, final boolean z2) {
        if (!com.netease.nimlib.c.f().enableTeamMsgAck) {
            com.netease.nimlib.log.c.b.a.N("team msg ack is disabled");
            lVar.a(1000).o();
            return;
        }
        if (aVar != null && aVar.needMsgAck() && aVar.getConversationTypeV1() == SessionTypeEnum.Team) {
            if (!z && com.netease.nimlib.o.f.c((Collection) set)) {
                com.netease.nimlib.log.c.b.a.N("fetch receipts from part of members with empty account set");
                TeamMsgAckInfo teamMsgAckInfo = new TeamMsgAckInfo(aVar.getSessionId(), aVar.getMessageClientId(), aVar.getServerIdString(), new ArrayList(0), new ArrayList(0));
                if (z2) {
                    lVar.b(new com.netease.nimlib.v2.i.b.m(com.netease.nimlib.v2.i.a.b.a(teamMsgAckInfo), teamMsgAckInfo.getAckAccountList(), teamMsgAckInfo.getUnAckAccountList())).o();
                    return;
                } else {
                    lVar.b(teamMsgAckInfo).o();
                    return;
                }
            }
            TeamMsgAckInfo teamMsgAckInfoQueryTeamMsgAckDetail = MsgDBHelper.queryTeamMsgAckDetail(aVar.getMessageClientId());
            Pair<Integer, Integer> pairA = com.netease.nimlib.team.g.c().a(aVar.getMessageClientId());
            if (teamMsgAckInfoQueryTeamMsgAckDetail != null && pairA != null && teamMsgAckInfoQueryTeamMsgAckDetail.getAckCount() == ((Integer) pairA.first).intValue() && teamMsgAckInfoQueryTeamMsgAckDetail.getUnAckCount() == ((Integer) pairA.second).intValue()) {
                com.netease.nimlib.log.c.b.a.N("no need to fetch team message ack detail, as current is the newest data, reply directly");
                if (!z) {
                    teamMsgAckInfoQueryTeamMsgAckDetail = teamMsgAckInfoQueryTeamMsgAckDetail.newInstanceFromPartOfAccount(set);
                }
                if (!z2) {
                    lVar.b(teamMsgAckInfoQueryTeamMsgAckDetail).o();
                    return;
                } else if (teamMsgAckInfoQueryTeamMsgAckDetail == null) {
                    lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_REQUEST_FAILED).o();
                    return;
                } else {
                    lVar.b(new com.netease.nimlib.v2.i.b.m(com.netease.nimlib.v2.i.a.b.a(teamMsgAckInfoQueryTeamMsgAckDetail), teamMsgAckInfoQueryTeamMsgAckDetail.getAckAccountList(), teamMsgAckInfoQueryTeamMsgAckDetail.getUnAckAccountList())).o();
                    return;
                }
            }
            final boolean z3 = teamMsgAckInfoQueryTeamMsgAckDetail == null || ((teamMsgAckInfoQueryTeamMsgAckDetail.getAckAccountList() == null || teamMsgAckInfoQueryTeamMsgAckDetail.getAckAccountList().isEmpty()) && (teamMsgAckInfoQueryTeamMsgAckDetail.getUnAckAccountList() == null || teamMsgAckInfoQueryTeamMsgAckDetail.getUnAckAccountList().isEmpty()));
            com.netease.nimlib.log.c.b.a.N("fetch team message receipt detail, msgId=" + aVar.getMessageClientId() + ",sessionId = " + aVar.getSessionId() + ", snapshot=" + z3);
            com.netease.nimlib.biz.d.l.f fVar = new com.netease.nimlib.biz.d.l.f(aVar.getSessionId(), Long.valueOf(aVar.getServerIdV1()), z3);
            fVar.b(z2);
            com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(fVar) { // from class: com.netease.nimlib.biz.f.n.9
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar2) {
                    if (!aVar2.n()) {
                        lVar.a(aVar2.r()).o();
                        return;
                    }
                    x xVar = (x) aVar2;
                    TeamMsgAckInfo teamMsgAckInfoA = xVar.a(aVar.getServerIdV1());
                    if (z3) {
                        MsgDBHelper.saveTeamMsgAckDetail(teamMsgAckInfoA, xVar.a());
                    } else {
                        MsgDBHelper.updateTeamMsgAckDetail(teamMsgAckInfoA.getMsgId(), xVar.a());
                        teamMsgAckInfoA = MsgDBHelper.queryTeamMsgAckDetail(teamMsgAckInfoA.getMsgId());
                    }
                    if (teamMsgAckInfoA != null) {
                        com.netease.nimlib.team.g.c().f(com.netease.nimlib.o.f.a((Object[]) new TeamMessageReceipt[]{new TeamMessageReceipt(teamMsgAckInfoA)}));
                    }
                    if (!z && teamMsgAckInfoA != null) {
                        teamMsgAckInfoA = teamMsgAckInfoA.newInstanceFromPartOfAccount(set);
                    }
                    if (!z2) {
                        lVar.b(teamMsgAckInfoA).o();
                        return;
                    }
                    if (!aVar2.n()) {
                        lVar.a(aVar2.r()).o();
                    } else if (teamMsgAckInfoA == null) {
                        lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_REQUEST_FAILED).o();
                    } else {
                        lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS).a(new com.netease.nimlib.v2.i.b.m(com.netease.nimlib.v2.i.a.b.a(teamMsgAckInfoA), teamMsgAckInfoA.getAckAccountList(), teamMsgAckInfoA.getUnAckAccountList())).o();
                    }
                }
            });
            return;
        }
        com.netease.nimlib.log.c.b.a.N("msg is null or ack not needed or session type is not team");
        lVar.a(414).o();
    }

    public TeamMsgAckInfo a(IMMessage iMMessage, boolean z, Set<String> set) {
        if (!com.netease.nimlib.c.f().enableTeamMsgAck) {
            com.netease.nimlib.log.c.b.a.N("team msg ack is disabled");
            return null;
        }
        if (iMMessage != null && iMMessage.needMsgAck() && iMMessage.getSessionType() == SessionTypeEnum.Team) {
            if (!z && com.netease.nimlib.o.f.c((Collection) set)) {
                com.netease.nimlib.log.c.b.a.N("query receipts from part of members with empty account set");
                return new TeamMsgAckInfo(iMMessage.getSessionId(), iMMessage.getUuid(), iMMessage.getServerIdString(), new ArrayList(0), new ArrayList(0));
            }
            TeamMsgAckInfo teamMsgAckInfoQueryTeamMsgAckDetail = MsgDBHelper.queryTeamMsgAckDetail(iMMessage.getUuid());
            return (set == null || teamMsgAckInfoQueryTeamMsgAckDetail == null) ? teamMsgAckInfoQueryTeamMsgAckDetail : teamMsgAckInfoQueryTeamMsgAckDetail.newInstanceFromPartOfAccount(set);
        }
        com.netease.nimlib.log.c.b.a.N("msg is null or ack not needed or session type is not team");
        return null;
    }

    public static List<Pair<String, Long>> a(List<com.netease.nimlib.v2.i.a.a> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (com.netease.nimlib.v2.i.a.a aVar : list) {
            arrayList.add(new Pair(aVar.getSessionId(), Long.valueOf(aVar.getServerIdV1())));
        }
        return arrayList;
    }

    private com.netease.nimlib.biz.d.l.c a(Map<TeamFieldEnum, Serializable> map, TeamTypeEnum teamTypeEnum, String str, List<String> list, AntiSpamConfig antiSpamConfig) {
        b(map);
        com.netease.nimlib.biz.d.l.c cVar = new com.netease.nimlib.biz.d.l.c();
        if (list == null) {
            list = new ArrayList<>();
        }
        cVar.a(list);
        cVar.a(str);
        com.netease.nimlib.push.packet.b.c cVarA = a(map);
        cVarA.a(4, teamTypeEnum.getValue());
        cVar.a(cVarA);
        cVar.a(b());
        if (antiSpamConfig != null) {
            com.netease.nimlib.push.packet.b.c cVar2 = new com.netease.nimlib.push.packet.b.c();
            String antiSpamBusinessId = antiSpamConfig.getAntiSpamBusinessId();
            if (!TextUtils.isEmpty(antiSpamBusinessId)) {
                cVar2.a(1, antiSpamBusinessId);
            }
            cVar.b(cVar2);
        }
        return cVar;
    }

    private void a(String str, List<String> list, String str2, String str3) {
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        com.netease.nimlib.biz.d.l.l lVar = new com.netease.nimlib.biz.d.l.l();
        lVar.a(str);
        lVar.a(list);
        lVar.b(str2);
        lVar.c(str3);
        lVar.a(b());
        com.netease.nimlib.biz.i.a().a(lVar);
    }
}
