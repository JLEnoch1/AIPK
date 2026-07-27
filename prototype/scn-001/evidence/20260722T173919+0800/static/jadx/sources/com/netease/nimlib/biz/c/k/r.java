package com.netease.nimlib.biz.c.k;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.netease.nimlib.biz.e.l.aa;
import com.netease.nimlib.biz.e.l.z;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.NotificationType;
import com.netease.nimlib.sdk.msg.model.TeamMessageReceipt;
import com.netease.nimlib.sdk.msg.model.TeamMsgAckInfo;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.model.LeaveTeamAttachment;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeam;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.j;
import com.netease.nimlib.team.TeamDBHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r extends com.netease.nimlib.biz.c.i {

    /* JADX INFO: renamed from: com.netease.nimlib.biz.c.k.r$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14422a;

        static {
            int[] iArr = new int[NotificationType.values().length];
            f14422a = iArr;
            try {
                iArr[NotificationType.InviteMember.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14422a[NotificationType.PassTeamApply.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14422a[NotificationType.KickMember.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14422a[NotificationType.DismissTeam.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14422a[NotificationType.UpdateTeam.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14422a[NotificationType.LeaveTeam.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14422a[NotificationType.TransferOwner.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14422a[NotificationType.AcceptInvite.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14422a[NotificationType.AddTeamManager.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14422a[NotificationType.RemoveTeamManager.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        List<com.netease.nimlib.push.packet.b.c> listA;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        j.a aVar2;
        boolean z;
        int iD;
        com.netease.nimlib.push.packet.a aVarJ = aVar.j();
        long jQ = aVarJ != null ? aVarJ.q() : 0L;
        int iS = aVar.s();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (aVar instanceof aa) {
            listA = new ArrayList<>();
            listA.add(((aa) aVar).a());
        } else if (!(aVar instanceof z)) {
            return;
        } else {
            listA = ((z) aVar).a();
        }
        if (com.netease.nimlib.c.f().enableTeamMsgAck && aVarJ.k() == 102) {
            arrayList = new ArrayList(listA.size());
            for (com.netease.nimlib.push.packet.b.c cVar : listA) {
                if (cVar.g(112) && (iD = cVar.d(112)) >= 0) {
                    arrayList.add(new TeamMessageReceipt(new TeamMsgAckInfo(cVar.c(1), cVar.c(11), cVar.c(12), 0, iD)));
                }
            }
        } else {
            arrayList = null;
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (com.netease.nimlib.push.packet.b.c cVar2 : listA) {
            IMMessageImpl iMMessageImplA = com.netease.nimlib.session.g.a(cVar2, false, a());
            if (iMMessageImplA == null) {
                com.netease.nimlib.log.c.b.a.N("TeamTalkNotifyHandler toMessage null");
            } else {
                arrayList4.add(iMMessageImplA);
                arrayList5.add(cVar2);
            }
        }
        if (arrayList4.isEmpty()) {
            return;
        }
        com.netease.nimlib.session.a.d.a().a((com.netease.nimlib.v2.i.a.a) arrayList4.get(arrayList4.size() - 1));
        j.a aVarA = com.netease.nimlib.session.j.a(arrayList4, com.netease.nimlib.session.j.g(arrayList4));
        MsgDBHelper.saveMessages(aVarA.f16715b);
        com.netease.nimlib.session.j.b(listA);
        ArrayList arrayList6 = new ArrayList();
        int i = 0;
        while (i < arrayList4.size()) {
            IMMessageImpl iMMessageImpl = (IMMessageImpl) arrayList4.get(i);
            com.netease.nimlib.push.packet.b.c cVar3 = (com.netease.nimlib.push.packet.b.c) arrayList5.get(i);
            ArrayList arrayList7 = arrayList4;
            ArrayList arrayList8 = arrayList5;
            if (iMMessageImpl.getMsgType() == MsgTypeEnum.notification) {
                com.netease.nimlib.v2.conversation.c.a.b(aVarJ, cVar3);
                com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "notification message, process team info and user info start,uuid = " + iMMessageImpl.getUuid());
                com.netease.nimlib.session.j.b(iMMessageImpl);
                d(iMMessageImpl);
                a(iMMessageImpl, arrayList6);
                com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "notification message, process team info and user info end,uuid = " + iMMessageImpl.getUuid());
            } else {
                com.netease.nimlib.v2.conversation.c.a.a(aVarJ, cVar3);
            }
            i++;
            arrayList4 = arrayList7;
            arrayList5 = arrayList8;
        }
        if (aVarA.a()) {
            String strA = a(listA);
            Iterator<IMMessageImpl> it = aVarA.f16715b.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.n.f.a().b(it.next(), jQ, iS, jElapsedRealtime, a());
                arrayList = arrayList;
                aVarA = aVarA;
                arrayList6 = arrayList6;
            }
            arrayList2 = arrayList;
            arrayList3 = arrayList6;
            aVar2 = aVarA;
            z = false;
            com.netease.nimlib.i.c.a(com.netease.nimlib.session.g.a((ArrayList<IMMessageImpl>) aVar2.f16715b, strA));
        } else {
            arrayList2 = arrayList;
            arrayList3 = arrayList6;
            aVar2 = aVarA;
            z = false;
        }
        if (aVar2.b()) {
            com.netease.nimlib.n.f.a().a(aVar2.f16714a, jQ, iS, jElapsedRealtime);
            com.netease.nimlib.session.j.f(aVar2.f16714a);
        }
        if (arrayList3.size() > 0) {
            for (Pair<com.netease.nimlib.team.c, NotificationType> pair : arrayList3) {
                com.netease.nimlib.i.c.b((com.netease.nimlib.team.c) pair.first);
                if (com.netease.nimlib.c.m()) {
                    Object obj = pair.second;
                    if (obj == NotificationType.DismissTeam) {
                        com.netease.nimlib.v2.k.d.b(com.netease.nimlib.v2.p.a.b.a((com.netease.nimlib.team.c) pair.first));
                    } else if (obj == NotificationType.LeaveTeam) {
                        com.netease.nimlib.v2.k.d.a(com.netease.nimlib.v2.p.a.b.a((com.netease.nimlib.team.c) pair.first), z);
                    } else if (obj == NotificationType.KickMember) {
                        com.netease.nimlib.v2.k.d.a((V2NIMTeam) com.netease.nimlib.v2.p.a.b.a((com.netease.nimlib.team.c) pair.first), true);
                    }
                }
            }
        }
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList9 = arrayList2;
        com.netease.nimlib.team.g.c().f(arrayList9);
        com.netease.nimlib.i.c.f(arrayList9);
    }

    protected void b(IMMessageImpl iMMessageImpl, List<Pair<com.netease.nimlib.team.c, NotificationType>> list) {
        com.netease.nimlib.team.c cVarQueryTeam = TeamDBHelper.queryTeam(iMMessageImpl.getSessionId());
        if (cVarQueryTeam == null) {
            return;
        }
        com.netease.nimlib.team.b.b(cVarQueryTeam.getId(), true);
        com.netease.nimlib.team.c cVarQueryTeam2 = TeamDBHelper.queryTeam(cVarQueryTeam.getId());
        if (list != null) {
            list.add(new Pair<>(cVarQueryTeam2, NotificationType.DismissTeam));
        }
    }

    protected boolean c(IMMessageImpl iMMessageImpl, List<Pair<com.netease.nimlib.team.c, NotificationType>> list) {
        boolean z;
        String sessionId = iMMessageImpl.getSessionId();
        MemberChangeAttachment memberChangeAttachment = (MemberChangeAttachment) iMMessageImpl.getAttachment();
        Iterator<String> it = memberChangeAttachment.getTargets().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (it.next().equals(a())) {
                z = true;
                break;
            }
        }
        if (!z) {
            com.netease.nimlib.team.c cVarQueryTeam = TeamDBHelper.queryTeam(sessionId);
            if (cVarQueryTeam != null) {
                cVarQueryTeam.d(cVarQueryTeam.getMemberCount() - memberChangeAttachment.getTargets().size());
                cVarQueryTeam.b(iMMessageImpl.getTime());
                com.netease.nimlib.v2.p.a.c(cVarQueryTeam, true);
            }
            return false;
        }
        com.netease.nimlib.team.b.b(sessionId, false);
        com.netease.nimlib.team.c cVarQueryTeam2 = TeamDBHelper.queryTeam(sessionId);
        if (cVarQueryTeam2 != null) {
            cVarQueryTeam2.d(cVarQueryTeam2.getMemberCount() - memberChangeAttachment.getTargets().size());
            cVarQueryTeam2.b(iMMessageImpl.getTime());
            com.netease.nimlib.v2.p.a.c(cVarQueryTeam2, false);
            if (list != null) {
                list.add(new Pair<>(cVarQueryTeam2, NotificationType.KickMember));
            }
        }
        return true;
    }

    protected void d(IMMessageImpl iMMessageImpl, List<Pair<com.netease.nimlib.team.c, NotificationType>> list) {
        com.netease.nimlib.team.c cVarB = b(iMMessageImpl, false);
        if (cVarB == null && (cVarB = TeamDBHelper.queryTeam(iMMessageImpl.getSessionId())) != null) {
            cVarB.d(cVarB.getMemberCount() - 1);
            cVarB.b(iMMessageImpl.getTime());
        }
        if (cVarB != null) {
            if (!iMMessageImpl.getFromAccount().equals(a())) {
                com.netease.nimlib.v2.p.a.c(cVarB, true);
                return;
            }
            com.netease.nimlib.team.b.a(cVarB);
            com.netease.nimlib.team.b.b(cVarB.getId(), false);
            com.netease.nimlib.team.c cVarQueryTeam = TeamDBHelper.queryTeam(cVarB.getId());
            if (list != null) {
                list.add(new Pair<>(cVarQueryTeam, NotificationType.LeaveTeam));
            }
        }
    }

    private com.netease.nimlib.team.c b(IMMessageImpl iMMessageImpl, boolean z) {
        try {
            com.netease.nimlib.push.packet.b.c cVarB = com.netease.nimlib.team.b.b(new JSONObject(iMMessageImpl.getAttachStr(false)).getJSONObject("data").getJSONObject(UpdateTeamAttachment.TAG_TINFO));
            com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "updateTeam, teamProperty = " + cVarB);
            return com.netease.nimlib.team.b.a(iMMessageImpl.getSessionId(), cVarB, z, false);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("team", "update team info by notify error: " + e.getMessage());
            return null;
        }
    }

    protected void b(IMMessageImpl iMMessageImpl) {
        if (!iMMessageImpl.getFromAccount().equals(a())) {
            com.netease.nimlib.team.c cVarQueryTeam = TeamDBHelper.queryTeam(iMMessageImpl.getSessionId());
            if (cVarQueryTeam != null) {
                cVarQueryTeam.d(cVarQueryTeam.getMemberCount() + 1);
                cVarQueryTeam.b(iMMessageImpl.getTime());
                com.netease.nimlib.v2.p.a.c(cVarQueryTeam, true);
                return;
            }
            return;
        }
        a(iMMessageImpl, true);
    }

    protected void d(IMMessageImpl iMMessageImpl) {
        String sessionId = iMMessageImpl.getSessionId();
        long time = iMMessageImpl.getTime();
        if (iMMessageImpl.getAttachment() instanceof LeaveTeamAttachment) {
            com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "onTeamMemberChanged, attach = LeaveTeamAttachment");
            TeamDBHelper.updateTeamMemberTimeTag(iMMessageImpl.getSessionId(), iMMessageImpl.getTime());
            com.netease.nimlib.v2.p.a.a(sessionId, iMMessageImpl.getFromAccount(), true);
            return;
        }
        if (iMMessageImpl.getAttachment() instanceof MuteMemberAttachment) {
            com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "onTeamMemberChanged, attach = MuteMemberAttachment");
            MuteMemberAttachment muteMemberAttachment = (MuteMemberAttachment) iMMessageImpl.getAttachment();
            String str = muteMemberAttachment.getTargets().get(0);
            TeamDBHelper.updateTeamMemberTimeTag(iMMessageImpl.getSessionId(), iMMessageImpl.getTime());
            com.netease.nimlib.v2.p.a.a(sessionId, str, muteMemberAttachment.isMute(), true);
            return;
        }
        if (!(iMMessageImpl.getAttachment() instanceof MemberChangeAttachment)) {
            com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "onTeamMemberChanged, attach is not instanceof MemberChangeAttachment");
            return;
        }
        TeamDBHelper.updateTeamMemberTimeTag(iMMessageImpl.getSessionId(), iMMessageImpl.getTime());
        MemberChangeAttachment memberChangeAttachment = (MemberChangeAttachment) iMMessageImpl.getAttachment();
        com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "onTeamMemberChanged, attachment type = " + memberChangeAttachment.getType());
        int i = AnonymousClass1.f14422a[memberChangeAttachment.getType().ordinal()];
        if (i == 1 || i == 2) {
            a(sessionId, time, memberChangeAttachment, iMMessageImpl.getFromAccount());
            return;
        }
        if (i != 3) {
            switch (i) {
                case 7:
                    ArrayList arrayList = new ArrayList();
                    com.netease.nimlib.team.f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(sessionId, iMMessageImpl.getFromAccount());
                    if (fVarQueryTeamMember != null) {
                        fVarQueryTeamMember.a(TeamMemberType.Normal);
                        arrayList.add(fVarQueryTeamMember);
                    }
                    com.netease.nimlib.team.f fVarQueryTeamMember2 = TeamDBHelper.queryTeamMember(sessionId, memberChangeAttachment.getTargets().get(0));
                    if (fVarQueryTeamMember2 != null) {
                        fVarQueryTeamMember2.a(TeamMemberType.Owner);
                        arrayList.add(fVarQueryTeamMember2);
                    }
                    com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.team.f>) arrayList, false, true);
                    break;
                case 8:
                    ArrayList<String> targets = memberChangeAttachment.getTargets();
                    b(sessionId, time, iMMessageImpl.getFromAccount(), (targets == null || targets.size() <= 0) ? null : targets.get(0));
                    break;
                case 9:
                    a(sessionId, time, memberChangeAttachment.getTargets(), TeamMemberType.Manager);
                    break;
                case 10:
                    a(sessionId, time, memberChangeAttachment.getTargets(), TeamMemberType.Normal);
                    break;
            }
            return;
        }
        a(sessionId, iMMessageImpl.getFromAccount(), memberChangeAttachment.getTargets());
    }

    protected void c(IMMessageImpl iMMessageImpl) {
        com.netease.nimlib.team.c cVarB = b(iMMessageImpl, false);
        if (cVarB == null && (cVarB = TeamDBHelper.queryTeam(iMMessageImpl.getSessionId())) != null && iMMessageImpl.getAttachment() != null) {
            cVarB.c(((MemberChangeAttachment) iMMessageImpl.getAttachment()).getTargets().get(0));
            cVarB.b(iMMessageImpl.getTime());
            cVarB.f(1);
        }
        if (cVarB == null || iMMessageImpl.getAttachment() == null) {
            return;
        }
        com.netease.nimlib.v2.p.a.c(cVarB, true);
    }

    private void b(String str, long j, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        com.netease.nimlib.team.f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(str, str2);
        if (fVarQueryTeamMember == null || !fVarQueryTeamMember.isInTeam()) {
            fVarQueryTeamMember = a(str, j, str2, str3);
        }
        arrayList.add(fVarQueryTeamMember);
        com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.team.f>) arrayList, true, true);
    }

    protected String a(List<com.netease.nimlib.push.packet.b.c> list) {
        Iterator<com.netease.nimlib.push.packet.b.c> it = list.iterator();
        String strC = null;
        while (it.hasNext()) {
            strC = it.next().c(6);
            if (!TextUtils.isEmpty(strC)) {
                break;
            }
        }
        return strC;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected boolean a(IMMessageImpl iMMessageImpl, List<Pair<com.netease.nimlib.team.c, NotificationType>> list) {
        NotificationAttachment notificationAttachment = (NotificationAttachment) iMMessageImpl.getAttachment();
        if (notificationAttachment == null) {
            com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "handleTeamInfoChange, attachment == null");
            return false;
        }
        com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "handleTeamInfoChange, attachment type = " + notificationAttachment.getType());
        switch (AnonymousClass1.f14422a[notificationAttachment.getType().ordinal()]) {
            case 1:
            case 2:
                MemberChangeAttachment memberChangeAttachment = (MemberChangeAttachment) iMMessageImpl.getAttachment();
                a(iMMessageImpl, memberChangeAttachment.getTargets() != null && memberChangeAttachment.getTargets().contains(a()));
                return false;
            case 3:
                return c(iMMessageImpl, list);
            case 4:
                b(iMMessageImpl, list);
                return true;
            case 5:
                a(iMMessageImpl);
                return false;
            case 6:
                d(iMMessageImpl, list);
                return false;
            case 7:
                c(iMMessageImpl);
                return false;
            case 8:
                b(iMMessageImpl);
                return false;
            default:
                return false;
        }
    }

    protected void a(IMMessageImpl iMMessageImpl, boolean z) {
        com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "saveTeamInfo, containMe = " + z);
        try {
            com.netease.nimlib.push.packet.b.c cVarB = com.netease.nimlib.team.b.b(new JSONObject(iMMessageImpl.getAttachStr(false)).getJSONObject("data").getJSONObject(UpdateTeamAttachment.TAG_TINFO));
            com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "saveTeamInfo, teamProperty = " + cVarB);
            com.netease.nimlib.team.c cVarA = com.netease.nimlib.team.c.a(cVarB);
            cVarA.f(1);
            cVarA.b(iMMessageImpl.getTime());
            if (z) {
                com.netease.nimlib.v2.p.a.b(cVarA, true);
            } else {
                com.netease.nimlib.v2.p.a.c(cVarA, true);
            }
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("team", "save team info by notify error: " + e.getMessage());
        }
    }

    protected void a(IMMessageImpl iMMessageImpl) {
        try {
            com.netease.nimlib.push.packet.b.c cVarB = com.netease.nimlib.team.b.b(new JSONObject(iMMessageImpl.getAttachStr(false)).getJSONObject("data").getJSONObject(UpdateTeamAttachment.TAG_TINFO));
            com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "onUpdateTeam, teamProperty = " + cVarB);
            com.netease.nimlib.v2.p.a.a(iMMessageImpl.getSessionId(), cVarB, true);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("team", "update team info by notify error: " + e.getMessage());
        }
    }

    protected void a(String str, String str2, List<String> list) {
        com.netease.nimlib.v2.p.a.a(str, str2, list, true);
    }

    private void a(String str, long j, MemberChangeAttachment memberChangeAttachment, String str2) {
        ArrayList arrayList = new ArrayList();
        ArrayList<String> targets = memberChangeAttachment.getTargets();
        Map<String, com.netease.nimlib.team.f> mapQueryMemberMapByAccids = TeamDBHelper.queryMemberMapByAccids(str, targets);
        for (String str3 : targets) {
            com.netease.nimlib.team.f fVarA = mapQueryMemberMapByAccids.get(str3);
            if (fVarA == null || !fVarA.isInTeam()) {
                fVarA = a(str, j, str3, str2);
            }
            arrayList.add(fVarA);
        }
        com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.team.f>) arrayList, true, true);
    }

    protected com.netease.nimlib.team.f a(String str, long j, String str2, String str3) {
        com.netease.nimlib.team.f fVar = new com.netease.nimlib.team.f();
        fVar.a(str);
        fVar.b(str2);
        fVar.a(TeamMemberType.Normal);
        fVar.b(1);
        fVar.b(j);
        fVar.c(j);
        fVar.d(str3);
        if (str2.equals(a())) {
            com.netease.nimlib.log.c.b.a.d("TeamTalkNotifyHandler", "add self to team, start GetMemberListRequest,account = " + str2);
            com.netease.nimlib.biz.d.l.i iVar = new com.netease.nimlib.biz.d.l.i();
            iVar.a(str);
            iVar.a(com.netease.nimlib.biz.l.d(str));
            com.netease.nimlib.biz.i.a().a(iVar);
        }
        return fVar;
    }

    private void a(String str, long j, List<String> list, TeamMemberType teamMemberType) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.team.f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(str, it.next());
            if (fVarQueryTeamMember != null) {
                fVarQueryTeamMember.a(teamMemberType);
                fVarQueryTeamMember.c(j);
                arrayList.add(fVarQueryTeamMember);
            }
        }
        com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.team.f>) arrayList, false, true);
    }
}
