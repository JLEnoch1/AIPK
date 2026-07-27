package com.netease.nimlib.superteam.c;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.biz.d.h.e;
import com.netease.nimlib.biz.d.h.g;
import com.netease.nimlib.biz.d.h.j;
import com.netease.nimlib.biz.d.h.m;
import com.netease.nimlib.biz.d.h.n;
import com.netease.nimlib.biz.d.h.o;
import com.netease.nimlib.biz.d.h.p;
import com.netease.nimlib.biz.d.h.q;
import com.netease.nimlib.biz.d.h.t;
import com.netease.nimlib.biz.d.h.u;
import com.netease.nimlib.biz.d.j.s;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.i.k;
import com.netease.nimlib.i.l;
import com.netease.nimlib.l.h;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.RequestCallbackWrapper;
import com.netease.nimlib.sdk.antispam.model.AntiSpamConfig;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import com.netease.nimlib.sdk.superteam.SuperTeam;
import com.netease.nimlib.sdk.superteam.SuperTeamMember;
import com.netease.nimlib.sdk.superteam.SuperTeamService;
import com.netease.nimlib.sdk.team.constant.TeamAllMuteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamBeInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamExtensionUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamFieldEnum;
import com.netease.nimlib.sdk.team.constant.TeamInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.VerifyTypeEnum;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.v;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.superteam.c.b;
import defpackage.ab5;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class b extends k implements SuperTeamService {
    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> acceptInvite(String str, String str2) {
        q qVar = new q(str, str2, null, true);
        qVar.a(b());
        i.a().a(qVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<SuperTeamMember>> addManagers(final String str, final List<String> list) {
        final l lVarB = b();
        if (list == null || list.isEmpty()) {
            lVarB.a(200).o();
            return null;
        }
        i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.h.k(str, list, true)) { // from class: com.netease.nimlib.superteam.c.b.9
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                lVarB.a(aVar.r());
                if (aVar.n()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        com.netease.nimlib.superteam.c cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(str, (String) it.next());
                        cVarQueryTeamMember.a(TeamMemberType.Manager);
                        arrayList.add(cVarQueryTeamMember);
                    }
                    SuperTeamDBHelper.saveTeamMembers(arrayList);
                    lVarB.a(arrayList);
                }
                lVarB.o();
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<String>> addMembers(String str, List<String> list, String str2) {
        if (list == null || list.size() > 200) {
            b().a(414).o();
            return null;
        }
        if (str2 == null) {
            str2 = "";
        }
        com.netease.nimlib.biz.d.h.l lVar = new com.netease.nimlib.biz.d.h.l();
        lVar.a(str);
        lVar.a(list);
        lVar.a(b());
        lVar.b(str2);
        i.a().a(lVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<SuperTeam> applyJoinTeam(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        m mVar = new m(str, str2);
        mVar.a(b());
        i.a().a(mVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<SessionAckInfo>> clearUnreadCount(List<String> list) {
        l lVarB = b();
        if (f.c((Collection) list)) {
            lVarB.b(new ArrayList(0)).o();
            return null;
        }
        a(list, lVarB);
        com.netease.nimlib.l.a.a(h.MESSAGE);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> declineInvite(String str, String str2, String str3) {
        if (str3 == null) {
            str3 = "";
        }
        q qVar = new q(str, str2, str3, false);
        qVar.a(b());
        i.a().a(qVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> muteAllTeamMember(String str, boolean z) {
        j jVar = new j(str, (z ? TeamAllMuteModeEnum.MuteNormal : TeamAllMuteModeEnum.Cancel).getValue());
        jVar.a(b());
        i.a().a(jVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> muteTeam(String str, TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnum) {
        long memberBits = SuperTeamDBHelper.getMemberBits(str);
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

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> muteTeamMembers(String str, ArrayList<String> arrayList, boolean z) {
        l lVarB = b();
        if (arrayList == null || arrayList.isEmpty()) {
            lVarB.a(200).o();
            return null;
        }
        o oVar = new o(str, arrayList, z);
        oVar.a(lVarB);
        i.a().a(oVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> passApply(String str, String str2) {
        return a((com.netease.nimlib.biz.d.a) new p(str, str2, null, true));
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<SuperTeamMember>> queryMemberList(final String str) {
        final l lVarB = b();
        if (!b(str)) {
            a(str, lVarB, false, 0, 0);
            return null;
        }
        e eVar = new e();
        eVar.a(str);
        eVar.a(com.netease.nimlib.biz.l.e(str));
        i.a().a(new com.netease.nimlib.biz.g.c(eVar) { // from class: com.netease.nimlib.superteam.c.b.3
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (aVar.r() == 804) {
                    com.netease.nimlib.superteam.a.a(str, a.f16772a, true);
                }
                b.this.a(str, lVarB, false, 0, 0);
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<SuperTeamMember>> queryMemberListByPage(final String str, final int i, final int i2) {
        final l lVarB = b();
        if (i2 == 0 || i2 > 200) {
            b().a(414).o();
            return null;
        }
        if (b(str)) {
            e eVar = new e();
            eVar.a(str);
            eVar.a(com.netease.nimlib.biz.l.e(str));
            i.a().a(new com.netease.nimlib.biz.g.c(eVar) { // from class: com.netease.nimlib.superteam.c.b.4
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar) {
                    b.this.a(str, lVarB, true, i, i2);
                }
            });
        } else {
            a(str, lVarB, true, i, i2);
        }
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public List<SuperTeamMember> queryMutedTeamMembers(String str) {
        return SuperTeamDBHelper.queryMutedMemberList(str);
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<SuperTeam> queryTeam(String str) {
        l lVarB = b();
        com.netease.nimlib.superteam.b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(str);
        if (bVarQuerySuperTeam == null) {
            searchTeam(str);
            return null;
        }
        a(lVarB, 200, bVarQuerySuperTeam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public SuperTeam queryTeamBlock(String str) {
        return SuperTeamDBHelper.querySuperTeam(str);
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<SuperTeam>> queryTeamList() {
        b().b(SuperTeamDBHelper.queryAllTeams()).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public List<SuperTeam> queryTeamListBlock() {
        return SuperTeamDBHelper.queryAllTeams();
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<SuperTeam>> queryTeamListById(List<String> list) {
        b().b(SuperTeamDBHelper.querySuperTeamListById(list)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public List<SuperTeam> queryTeamListByIdBlock(List<String> list) {
        return SuperTeamDBHelper.querySuperTeamListById(list);
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<SuperTeamMember> queryTeamMember(final String str, final String str2) {
        final l lVarB = b();
        if (!b(str)) {
            a(str, str2, lVarB);
            return null;
        }
        e eVar = new e();
        eVar.a(str);
        eVar.a(com.netease.nimlib.biz.l.e(str));
        i.a().a(new com.netease.nimlib.biz.g.c(eVar) { // from class: com.netease.nimlib.superteam.c.b.5
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                b.this.a(str, str2, lVarB);
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public SuperTeamMember queryTeamMemberBlock(String str, String str2) {
        return SuperTeamDBHelper.queryTeamMember(str, str2);
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> quitTeam(String str) {
        com.netease.nimlib.biz.d.h.i iVar = new com.netease.nimlib.biz.d.h.i();
        iVar.a(str);
        iVar.a(b());
        i.a().a(iVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> rejectApply(String str, String str2, String str3) {
        if (str3 == null) {
            str3 = "";
        }
        return a((com.netease.nimlib.biz.d.a) new p(str, str2, str3, false));
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<SuperTeamMember>> removeManagers(final String str, final List<String> list) {
        final l lVarB = b();
        if (list == null || list.isEmpty()) {
            lVarB.a(200).o();
            return null;
        }
        i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.h.k(str, list, false)) { // from class: com.netease.nimlib.superteam.c.b.2
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                lVarB.a(aVar.r());
                if (aVar.n()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        com.netease.nimlib.superteam.c cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(str, (String) it.next());
                        cVarQueryTeamMember.a(TeamMemberType.Normal);
                        arrayList.add(cVarQueryTeamMember);
                    }
                    SuperTeamDBHelper.saveTeamMembers(arrayList);
                    lVarB.a(arrayList);
                }
                lVarB.o();
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> removeMember(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        removeMembers(str, arrayList);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> removeMembers(String str, List<String> list) {
        n nVar = new n();
        nVar.a(str);
        nVar.a(list);
        nVar.a(b());
        i.a().a(nVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> replyMessage(IMMessage iMMessage, IMMessage iMMessage2, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        l lVarB = b();
        if (!com.netease.nimlib.session.h.a(iMMessage, iMMessage2)) {
            lVarB.a(414).o();
            return null;
        }
        IMMessageImpl iMMessageImpl = (IMMessageImpl) iMMessage;
        iMMessageImpl.setThreadOption(iMMessage2);
        com.netease.nimlib.session.h.a(iMMessageImpl, z, b(), new s(), jElapsedRealtime);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> revokeMessage(IMMessage iMMessage) {
        a(b(), iMMessage, null, null, true, null, false);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<SuperTeam> searchTeam(String str) {
        l lVarB = b();
        g gVar = new g();
        gVar.a(str);
        gVar.a(lVarB);
        i.a().a(new com.netease.nimlib.biz.g.c(gVar, com.netease.nimlib.biz.g.a.f14841c));
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<String>> searchTeamIdByName(String str) {
        b().b(SuperTeamDBHelper.queryTeamIdByName(str)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<SuperTeam>> searchTeamsByKeyword(String str) {
        b().b(SuperTeamDBHelper.searchTeamsByKeyword(str)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> sendAckSession(String str, long j) {
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.SUPER_TEAM;
        if (!com.netease.nimlib.c.f().sessionReadAck) {
            b().a(1000).o();
            return null;
        }
        if (j <= 0 || !v.c(str, sessionTypeEnum, j) || !com.netease.nimlib.superteam.a.b()) {
            b().a(200).o();
            return null;
        }
        a(str, j);
        com.netease.nimlib.log.b.y("send session ack to other clients, teamId=" + str + ", timestamp=" + j);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> sendMessage(IMMessage iMMessage, boolean z) {
        com.netease.nimlib.session.h.a((IMMessageImpl) iMMessage, z, b(), new s(), SystemClock.elapsedRealtime());
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<List<SuperTeamMember>> transferTeam(String str, String str2, boolean z) {
        t tVar = new t(str, str2, z);
        tVar.a(b());
        i.a().a(tVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> updateMemberNick(String str, String str2, String str3) {
        String strB = com.netease.nimlib.e.b();
        boolean z = strB != null && strB.equals(str2);
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, str);
        cVar.a(3, str2);
        cVar.a(5, str3);
        return a(cVar, z);
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> updateMyMemberExtension(String str, String str2) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, str);
        cVar.a(12, str2);
        return a(cVar, true);
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> updateMyTeamNick(String str, String str2) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, str);
        cVar.a(5, str2);
        return a(cVar, true);
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> updateTeam(String str, TeamFieldEnum teamFieldEnum, Serializable serializable) {
        HashMap map = new HashMap(1);
        map.put(teamFieldEnum, serializable);
        return updateTeamFields(str, map);
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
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

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> revokeMessage(IMMessage iMMessage, String str, Map<String, Object> map) {
        a(b(), iMMessage, str, map, true, null, false);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> updateTeamFields(String str, Map<TeamFieldEnum, Serializable> map, AntiSpamConfig antiSpamConfig) {
        if (map.containsKey(TeamFieldEnum.AllMute)) {
            throw new IllegalArgumentException("unsupported team field：AllMute");
        }
        if (map.containsKey(TeamFieldEnum.Ext_Server_Only)) {
            throw new IllegalArgumentException("unsupported team field：ext server");
        }
        b(map);
        com.netease.nimlib.push.packet.b.c cVarA = a(map);
        cVarA.a(1, str);
        com.netease.nimlib.biz.d.h.s sVar = new com.netease.nimlib.biz.d.h.s();
        sVar.a(str);
        sVar.a(cVarA);
        sVar.a(b());
        if (antiSpamConfig != null) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            String antiSpamBusinessId = antiSpamConfig.getAntiSpamBusinessId();
            if (!TextUtils.isEmpty(antiSpamBusinessId)) {
                cVar.a(1, antiSpamBusinessId);
            }
            sVar.b(cVar);
        }
        i.a().a(sVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> revokeMessage(IMMessage iMMessage, String str, Map<String, Object> map, boolean z) {
        a(b(), iMMessage, str, map, z, null, false);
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

    @Override // com.netease.nimlib.sdk.superteam.SuperTeamService
    public InvocationFuture<Void> revokeMessage(IMMessage iMMessage, String str, Map<String, Object> map, boolean z, String str2) {
        a(b(), iMMessage, str, map, z, str2, false);
        return null;
    }

    private boolean b(String str) {
        long jQueryMemberTimetag = SuperTeamDBHelper.queryMemberTimetag(str);
        long jE = com.netease.nimlib.biz.l.e(str);
        return jE == 0 || jE < jQueryMemberTimetag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, l lVar, boolean z, int i, int i2) {
        ArrayList<com.netease.nimlib.superteam.c> arrayListQueryMemberList;
        if (z) {
            arrayListQueryMemberList = SuperTeamDBHelper.queryMemberList(str, i, i2);
        } else {
            arrayListQueryMemberList = SuperTeamDBHelper.queryMemberList(str);
        }
        lVar.b(arrayListQueryMemberList).o();
    }

    /* JADX INFO: renamed from: com.netease.nimlib.superteam.c.b$1, reason: invalid class name */
    class AnonymousClass1 extends com.netease.nimlib.biz.g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.netease.nimlib.biz.d.h.a f16773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f16774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f16775c;
        final /* synthetic */ long d;
        final /* synthetic */ List e;
        final /* synthetic */ l f;
        final /* synthetic */ int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(com.netease.nimlib.biz.d.a aVar, com.netease.nimlib.biz.g.a aVar2, com.netease.nimlib.biz.d.h.a aVar3, ArrayList arrayList, List list, long j, List list2, l lVar, int i) {
            super(aVar, aVar2);
            this.f16773a = aVar3;
            this.f16774b = arrayList;
            this.f16775c = list;
            this.d = j;
            this.e = list2;
            this.f = lVar;
            this.g = i;
        }

        @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
        public void a(com.netease.nimlib.biz.e.a aVar) {
            if (aVar instanceof com.netease.nimlib.superteam.b.a) {
                com.netease.nimlib.superteam.b.a aVar2 = (com.netease.nimlib.superteam.b.a) aVar;
                int iR = aVar.r();
                this.f16774b.addAll(f.c((iR == 200 || iR == 700) ? aVar2.a() : this.f16773a.d(), new ab5()));
                ArrayList arrayList = new ArrayList();
                Set setC = f.c(this.f16774b, true, new f.b() { // from class: com.netease.nimlib.superteam.c.c
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return b.AnonymousClass1.a((SessionAckInfo) obj);
                    }
                });
                for (String str : this.f16775c) {
                    if (!setC.contains(str)) {
                        arrayList.add(str);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    v.b((String) it.next(), SessionTypeEnum.SUPER_TEAM, this.d);
                }
            }
            b.this.a((List<String>) this.e, this.d, this.f, this.g, (ArrayList<SessionAckInfo>) this.f16774b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String a(SessionAckInfo sessionAckInfo) {
            if (sessionAckInfo == null || sessionAckInfo.getSessionType() != SessionTypeEnum.SUPER_TEAM) {
                return null;
            }
            return sessionAckInfo.getSessionId();
        }
    }

    private void a(List<String> list, l lVar) {
        long j;
        com.netease.nimlib.session.q qVarA;
        long jA;
        if (f.c((Collection) list)) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        long jMax = 0;
        loop0: while (true) {
            j = jMax;
            while (it.hasNext()) {
                String next = it.next();
                SessionTypeEnum sessionTypeEnum = SessionTypeEnum.SUPER_TEAM;
                jA = v.a(next, sessionTypeEnum);
                if (v.c(next, sessionTypeEnum, jA)) {
                    break;
                } else {
                    it.remove();
                }
            }
            jMax = Math.max(j, jA);
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && (qVarA = a(str)) != null) {
                arrayList.add(qVarA);
            }
        }
        a(list, j, lVar, 0, new ArrayList<>());
        if (f.c((Collection) arrayList)) {
            return;
        }
        com.netease.nimlib.i.c.g(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<String> list, long j, l lVar, int i, @NonNull ArrayList<SessionAckInfo> arrayList) {
        int iMin = Math.min(i + 50, list.size());
        if (iMin <= i) {
            lVar.b(arrayList).o();
            return;
        }
        List<String> listSubList = list.subList(i, iMin);
        com.netease.nimlib.biz.d.h.a aVar = new com.netease.nimlib.biz.d.h.a(listSubList, j);
        i.a().a(new AnonymousClass1(aVar, com.netease.nimlib.biz.g.a.f14841c, aVar, arrayList, listSubList, j, list, lVar, iMin));
    }

    private com.netease.nimlib.session.q a(String str) {
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.SUPER_TEAM;
        com.netease.nimlib.session.q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(str, sessionTypeEnum);
        if (qVarQueryRecentContact == null || qVarQueryRecentContact.getUnreadCount() <= 0) {
            return null;
        }
        MsgDBHelper.setRecentRead(str, sessionTypeEnum.getValue());
        qVarQueryRecentContact.a(0);
        com.netease.nimlib.session.j.a(qVarQueryRecentContact);
        return qVarQueryRecentContact;
    }

    private static void a(l lVar, int i, SuperTeam superTeam) {
        lVar.a(i).a(superTeam).o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final l lVar, final boolean z, final int i, final int i2) {
        Set<String> setQueryMemberAccountList = SuperTeamDBHelper.queryMemberAccountList(str);
        ArrayList arrayList = new ArrayList();
        for (String str2 : setQueryMemberAccountList) {
            if (com.netease.nimlib.user.c.d(str2)) {
                arrayList.add(str2);
            }
        }
        if (!arrayList.isEmpty()) {
            com.netease.nimlib.user.c.a(arrayList, new RequestCallbackWrapper<ArrayList<com.netease.nimlib.user.b>>() { // from class: com.netease.nimlib.superteam.c.b.6
                @Override // com.netease.nimlib.sdk.RequestCallbackWrapper
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onResult(int i3, ArrayList<com.netease.nimlib.user.b> arrayList2, Throwable th) {
                    b.this.b(str, lVar, z, i, i2);
                }
            });
        } else {
            b(str, lVar, z, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, l lVar) {
        com.netease.nimlib.superteam.c cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(str, str2);
        if (cVarQueryTeamMember != null) {
            lVar.b(cVarQueryTeamMember);
        } else {
            lVar.a(404);
        }
        lVar.o();
    }

    private InvocationFuture<Void> a(com.netease.nimlib.push.packet.b.c cVar, boolean z) {
        u uVar = new u(z);
        uVar.a(cVar);
        uVar.a(b());
        i.a().a(uVar);
        return null;
    }

    private static void a(l lVar, com.netease.nimlib.v2.i.a.a aVar, String str, Map<String, Object> map, boolean z, String str2, boolean z2) {
        com.netease.nimlib.superteam.e.a(lVar, aVar, str, com.netease.nimlib.session.j.a(map), z, str2, null, null, z2);
    }

    private InvocationFuture<Void> a(com.netease.nimlib.biz.d.a aVar) {
        aVar.a(b());
        i.a().a(new com.netease.nimlib.biz.g.c(aVar) { // from class: com.netease.nimlib.superteam.c.b.7
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                ((l) this.h.j()).a(aVar2.r()).o();
            }
        });
        return null;
    }

    private void a(String str, long j) {
        com.netease.nimlib.biz.d.h.b bVar = new com.netease.nimlib.biz.d.h.b(str, j);
        final l lVarB = b();
        i.a().a(new com.netease.nimlib.biz.g.c(bVar) { // from class: com.netease.nimlib.superteam.c.b.8
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                lVarB.a(aVar.r()).o();
            }
        });
    }
}
