package com.netease.nimlib.superteam.a;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.NotificationType;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.model.LeaveTeamAttachment;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeam;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.j;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r extends com.netease.nimlib.biz.c.i {

    /* JADX INFO: renamed from: com.netease.nimlib.superteam.a.r$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16755a;

        static {
            int[] iArr = new int[NotificationType.values().length];
            f16755a = iArr;
            try {
                iArr[NotificationType.SUPER_TEAM_INVITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16755a[NotificationType.SUPER_TEAM_APPLY_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16755a[NotificationType.SUPER_TEAM_KICK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16755a[NotificationType.SUPER_TEAM_DISMISS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16755a[NotificationType.SUPER_TEAM_UPDATE_T_INFO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16755a[NotificationType.SUPER_TEAM_LEAVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16755a[NotificationType.SUPER_TEAM_CHANGE_OWNER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f16755a[NotificationType.SUPER_TEAM_INVITE_ACCEPT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f16755a[NotificationType.SUPER_TEAM_ADD_MANAGER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f16755a[NotificationType.SUPER_TEAM_REMOVE_MANAGER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        ArrayList arrayList;
        j.a aVar2;
        if (aVar.n()) {
            com.netease.nimlib.push.packet.a aVarJ = aVar.j();
            long jQ = aVarJ != null ? aVarJ.q() : 0L;
            int iS = aVar.s();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(((com.netease.nimlib.superteam.b.z) aVar).a());
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (com.netease.nimlib.push.packet.b.c cVar : arrayList2) {
                IMMessageImpl iMMessageImplA = com.netease.nimlib.session.g.a(cVar, false, a());
                if (iMMessageImplA == null) {
                    com.netease.nimlib.log.c.b.a.N("SuperTeamTalkNotifyHandler toMessage null");
                } else {
                    arrayList3.add(iMMessageImplA);
                    arrayList4.add(cVar);
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            j.a aVarA = com.netease.nimlib.session.j.a(arrayList3, com.netease.nimlib.session.j.g(arrayList3));
            MsgDBHelper.saveMessages(aVarA.f16715b);
            com.netease.nimlib.session.j.b((List<com.netease.nimlib.push.packet.b.c>) arrayList2);
            ArrayList arrayList5 = new ArrayList();
            int i = 0;
            while (i < arrayList3.size()) {
                IMMessageImpl iMMessageImpl = (IMMessageImpl) arrayList3.get(i);
                com.netease.nimlib.push.packet.b.c cVar2 = (com.netease.nimlib.push.packet.b.c) arrayList4.get(i);
                ArrayList arrayList6 = arrayList3;
                if (iMMessageImpl.getMsgType() == MsgTypeEnum.notification) {
                    com.netease.nimlib.v2.conversation.c.a.b(aVarJ, cVar2);
                    com.netease.nimlib.log.c.b.a.d("SuperTeamTalkNotifyHandler", "notification message, process team info and user info start,uuid = " + iMMessageImpl.getUuid());
                    com.netease.nimlib.session.j.b(iMMessageImpl);
                    b(iMMessageImpl);
                    a(iMMessageImpl, arrayList5);
                    com.netease.nimlib.log.c.b.a.d("SuperTeamTalkNotifyHandler", "notification message, process team info and user info end,uuid = " + iMMessageImpl.getUuid());
                } else {
                    com.netease.nimlib.v2.conversation.c.a.a(aVarJ, cVar2);
                }
                i++;
                arrayList3 = arrayList6;
            }
            if (aVarA.a()) {
                String strA = a(arrayList2);
                Iterator<IMMessageImpl> it = aVarA.f16715b.iterator();
                while (it.hasNext()) {
                    com.netease.nimlib.n.f.a().b(it.next(), jQ, iS, jElapsedRealtime, a());
                    aVarA = aVarA;
                    arrayList5 = arrayList5;
                }
                arrayList = arrayList5;
                aVar2 = aVarA;
                com.netease.nimlib.i.c.a(com.netease.nimlib.session.g.a((ArrayList<IMMessageImpl>) aVar2.f16715b, strA));
            } else {
                arrayList = arrayList5;
                aVar2 = aVarA;
            }
            if (aVar2.b()) {
                com.netease.nimlib.n.f.a().a(aVar2.f16714a, jQ, iS, jElapsedRealtime);
                com.netease.nimlib.session.j.f(aVar2.f16714a);
            }
            if (arrayList.size() > 0) {
                for (Pair<com.netease.nimlib.superteam.b, NotificationType> pair : arrayList) {
                    com.netease.nimlib.superteam.c.a.a((com.netease.nimlib.superteam.b) pair.first);
                    if (com.netease.nimlib.c.m()) {
                        Object obj = pair.second;
                        if (obj == NotificationType.SUPER_TEAM_DISMISS) {
                            com.netease.nimlib.v2.k.d.b(com.netease.nimlib.v2.p.a.b.a((com.netease.nimlib.superteam.b) pair.first));
                        } else if (obj == NotificationType.SUPER_TEAM_LEAVE) {
                            com.netease.nimlib.v2.k.d.a((V2NIMTeam) com.netease.nimlib.v2.p.a.b.a((com.netease.nimlib.superteam.b) pair.first), false);
                        } else if (obj == NotificationType.SUPER_TEAM_KICK) {
                            com.netease.nimlib.v2.k.d.a((V2NIMTeam) com.netease.nimlib.v2.p.a.b.a((com.netease.nimlib.superteam.b) pair.first), true);
                        }
                    }
                }
            }
        }
    }

    protected String b() {
        return com.netease.nimlib.superteam.c.a.f16772a;
    }

    protected boolean c(IMMessageImpl iMMessageImpl, List<Pair<com.netease.nimlib.superteam.b, NotificationType>> list) {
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
            com.netease.nimlib.superteam.b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(sessionId);
            if (bVarQuerySuperTeam != null) {
                bVarQuerySuperTeam.d(bVarQuerySuperTeam.getMemberCount() - memberChangeAttachment.getTargets().size());
                bVarQuerySuperTeam.b(iMMessageImpl.getTime());
                com.netease.nimlib.v2.p.a.c(bVarQuerySuperTeam, b(), true);
            }
            return false;
        }
        com.netease.nimlib.superteam.a.a(sessionId, false);
        com.netease.nimlib.superteam.b bVarQuerySuperTeam2 = SuperTeamDBHelper.querySuperTeam(sessionId);
        if (bVarQuerySuperTeam2 != null) {
            bVarQuerySuperTeam2.d(bVarQuerySuperTeam2.getMemberCount() - memberChangeAttachment.getTargets().size());
            bVarQuerySuperTeam2.b(iMMessageImpl.getTime());
            com.netease.nimlib.v2.p.a.c(bVarQuerySuperTeam2, b(), false);
            if (list != null) {
                list.add(new Pair<>(bVarQuerySuperTeam2, NotificationType.SUPER_TEAM_KICK));
            }
        }
        return true;
    }

    protected void d(IMMessageImpl iMMessageImpl, List<Pair<com.netease.nimlib.superteam.b, NotificationType>> list) {
        com.netease.nimlib.superteam.b bVarA = a(iMMessageImpl, (String) null);
        if (bVarA == null && (bVarA = SuperTeamDBHelper.querySuperTeam(iMMessageImpl.getSessionId())) != null) {
            bVarA.d(bVarA.getMemberCount() - 1);
            bVarA.b(iMMessageImpl.getTime());
        }
        if (bVarA != null) {
            if (!iMMessageImpl.getFromAccount().equals(a())) {
                com.netease.nimlib.v2.p.a.c(bVarA, b(), true);
                return;
            }
            com.netease.nimlib.superteam.a.a(bVarA, b());
            com.netease.nimlib.superteam.a.a(bVarA.getId(), false);
            com.netease.nimlib.superteam.b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(bVarA.getId());
            if (list != null) {
                list.add(new Pair<>(bVarQuerySuperTeam, NotificationType.SUPER_TEAM_LEAVE));
            }
        }
    }

    protected void b(IMMessageImpl iMMessageImpl) {
        String sessionId = iMMessageImpl.getSessionId();
        long time = iMMessageImpl.getTime();
        if (iMMessageImpl.getAttachment() instanceof LeaveTeamAttachment) {
            com.netease.nimlib.log.c.b.a.d("SuperTeamTalkNotifyHandler", "onTeamMemberChanged, attach = LeaveTeamAttachment");
            SuperTeamDBHelper.updateTeamMemberTimeTag(iMMessageImpl.getSessionId(), iMMessageImpl.getTime());
            com.netease.nimlib.v2.p.a.a(sessionId, iMMessageImpl.getFromAccount(), b(), true);
        }
        if (iMMessageImpl.getAttachment() instanceof MuteMemberAttachment) {
            com.netease.nimlib.log.c.b.a.d("SuperTeamTalkNotifyHandler", "onTeamMemberChanged, attach = MuteMemberAttachment");
            MuteMemberAttachment muteMemberAttachment = (MuteMemberAttachment) iMMessageImpl.getAttachment();
            SuperTeamDBHelper.updateTeamMemberTimeTag(iMMessageImpl.getSessionId(), iMMessageImpl.getTime());
            com.netease.nimlib.v2.p.a.a(sessionId, (List<String>) muteMemberAttachment.getTargets(), muteMemberAttachment.isMute(), b(), true);
            return;
        }
        if (!(iMMessageImpl.getAttachment() instanceof MemberChangeAttachment)) {
            com.netease.nimlib.log.c.b.a.d("SuperTeamTalkNotifyHandler", "onTeamMemberChanged, attach is not instanceof MemberChangeAttachment");
            return;
        }
        SuperTeamDBHelper.updateTeamMemberTimeTag(iMMessageImpl.getSessionId(), iMMessageImpl.getTime());
        MemberChangeAttachment memberChangeAttachment = (MemberChangeAttachment) iMMessageImpl.getAttachment();
        com.netease.nimlib.log.c.b.a.d("SuperTeamTalkNotifyHandler", "onTeamMemberChanged, attachment type = " + memberChangeAttachment.getType());
        int i = AnonymousClass1.f16755a[memberChangeAttachment.getType().ordinal()];
        if (i == 1 || i == 2) {
            a(sessionId, time, memberChangeAttachment, iMMessageImpl.getFromAccount());
            return;
        }
        if (i == 3) {
            a(sessionId, iMMessageImpl.getFromAccount(), memberChangeAttachment.getTargets());
            return;
        }
        switch (i) {
            case 7:
                ArrayList arrayList = new ArrayList();
                com.netease.nimlib.superteam.c cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(sessionId, iMMessageImpl.getFromAccount());
                if (cVarQueryTeamMember != null) {
                    cVarQueryTeamMember.a(TeamMemberType.Normal);
                    arrayList.add(cVarQueryTeamMember);
                }
                com.netease.nimlib.superteam.c cVarQueryTeamMember2 = SuperTeamDBHelper.queryTeamMember(sessionId, memberChangeAttachment.getTargets().get(0));
                if (cVarQueryTeamMember2 != null) {
                    cVarQueryTeamMember2.a(TeamMemberType.Owner);
                    arrayList.add(cVarQueryTeamMember2);
                }
                com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.superteam.c>) arrayList, b(), false, true);
                break;
            case 8:
                ArrayList<String> targets = memberChangeAttachment.getTargets();
                b(sessionId, time, iMMessageImpl.getFromAccount(), (targets == null || targets.size() <= 0) ? null : targets.get(0));
                break;
            case 9:
                a(sessionId, memberChangeAttachment.getTargets(), TeamMemberType.Manager);
                break;
            case 10:
                a(sessionId, memberChangeAttachment.getTargets(), TeamMemberType.Normal);
                break;
        }
    }

    protected void d(IMMessageImpl iMMessageImpl) {
        if (!iMMessageImpl.getFromAccount().equals(a())) {
            com.netease.nimlib.superteam.b bVarQueryTeam = SuperTeamDBHelper.queryTeam(iMMessageImpl.getSessionId(), com.netease.nimlib.database.c.a());
            if (bVarQueryTeam != null) {
                bVarQueryTeam.d(bVarQueryTeam.getMemberCount() + 1);
                bVarQueryTeam.b(iMMessageImpl.getTime());
                com.netease.nimlib.v2.p.a.c(bVarQueryTeam, b(), true);
                return;
            }
            return;
        }
        a(iMMessageImpl, true);
    }

    protected void c(IMMessageImpl iMMessageImpl) {
        try {
            com.netease.nimlib.v2.p.a.a(iMMessageImpl.getSessionId(), com.netease.nimlib.superteam.a.a(new JSONObject(iMMessageImpl.getAttachStr(false)).getJSONObject("data").getJSONObject(UpdateTeamAttachment.TAG_TINFO)), b(), true);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("team", "update team info by notify error: " + e.getMessage());
        }
    }

    private void b(String str, long j, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        com.netease.nimlib.superteam.c cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(str, str2);
        if (cVarQueryTeamMember == null || !cVarQueryTeamMember.isInTeam()) {
            cVarQueryTeamMember = a(str, j, str2, str3);
        }
        arrayList.add(cVarQueryTeamMember);
        com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.superteam.c>) arrayList, b(), true, true);
    }

    protected void b(IMMessageImpl iMMessageImpl, List<Pair<com.netease.nimlib.superteam.b, NotificationType>> list) {
        com.netease.nimlib.superteam.b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(iMMessageImpl.getSessionId());
        if (bVarQuerySuperTeam == null) {
            return;
        }
        com.netease.nimlib.superteam.a.a(bVarQuerySuperTeam.getId(), true);
        com.netease.nimlib.superteam.b bVarQuerySuperTeam2 = SuperTeamDBHelper.querySuperTeam(bVarQuerySuperTeam.getId());
        if (list != null) {
            list.add(new Pair<>(bVarQuerySuperTeam2, NotificationType.SUPER_TEAM_DISMISS));
        }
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
    protected boolean a(IMMessageImpl iMMessageImpl, List<Pair<com.netease.nimlib.superteam.b, NotificationType>> list) {
        NotificationAttachment notificationAttachment = (NotificationAttachment) iMMessageImpl.getAttachment();
        if (notificationAttachment == null) {
            com.netease.nimlib.log.c.b.a.d("SuperTeamTalkNotifyHandler", "handleTeamInfoChange, attachment == null");
            return false;
        }
        com.netease.nimlib.log.c.b.a.d("SuperTeamTalkNotifyHandler", "handleTeamInfoChange, attachment type = " + notificationAttachment.getType());
        switch (AnonymousClass1.f16755a[notificationAttachment.getType().ordinal()]) {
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
                c(iMMessageImpl);
                return false;
            case 6:
                d(iMMessageImpl, list);
                return false;
            case 7:
                a(iMMessageImpl);
                return false;
            case 8:
                d(iMMessageImpl);
                return false;
            default:
                return false;
        }
    }

    protected void a(IMMessageImpl iMMessageImpl) {
        com.netease.nimlib.superteam.b bVarA = a(iMMessageImpl, (String) null);
        if (bVarA == null && (bVarA = SuperTeamDBHelper.querySuperTeam(iMMessageImpl.getSessionId())) != null && iMMessageImpl.getAttachment() != null) {
            bVarA.c(((MemberChangeAttachment) iMMessageImpl.getAttachment()).getTargets().get(0));
            bVarA.b(iMMessageImpl.getTime());
            bVarA.f(1);
        }
        if (bVarA == null || iMMessageImpl.getAttachment() == null) {
            return;
        }
        com.netease.nimlib.v2.p.a.c(bVarA, b(), true);
    }

    private void a(String str, List<String> list, TeamMemberType teamMemberType) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.superteam.c cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(str, it.next());
            if (cVarQueryTeamMember != null) {
                cVarQueryTeamMember.a(teamMemberType);
                arrayList.add(cVarQueryTeamMember);
            }
        }
        com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.superteam.c>) arrayList, b(), false, true);
    }

    private void a(String str, long j, MemberChangeAttachment memberChangeAttachment, String str2) {
        ArrayList arrayList = new ArrayList();
        ArrayList<String> targets = memberChangeAttachment.getTargets();
        Map<String, com.netease.nimlib.superteam.c> mapQueryMemberMapByAccids = SuperTeamDBHelper.queryMemberMapByAccids(str, targets);
        for (String str3 : targets) {
            com.netease.nimlib.superteam.c cVarA = mapQueryMemberMapByAccids.get(str3);
            if (cVarA == null || !cVarA.isInTeam()) {
                cVarA = a(str, j, str3, str2);
            }
            arrayList.add(cVarA);
        }
        com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.superteam.c>) arrayList, b(), true, true);
    }

    protected com.netease.nimlib.superteam.c a(String str, long j, String str2, String str3) {
        com.netease.nimlib.superteam.c cVar = new com.netease.nimlib.superteam.c();
        cVar.a(str);
        cVar.b(str2);
        cVar.a(TeamMemberType.Normal);
        cVar.b(1);
        cVar.b(j);
        cVar.c(j);
        cVar.d(str3);
        if (str2.equals(a())) {
            com.netease.nimlib.log.c.b.a.d("SuperTeamTalkNotifyHandler", "add self to team, start GetSuperMemberListRequest,account = " + str2);
            com.netease.nimlib.biz.d.h.e eVar = new com.netease.nimlib.biz.d.h.e();
            eVar.a(str);
            eVar.a(com.netease.nimlib.biz.l.e(str));
            com.netease.nimlib.biz.i.a().a(eVar);
        }
        return cVar;
    }

    protected void a(IMMessageImpl iMMessageImpl, boolean z) {
        try {
            com.netease.nimlib.superteam.b bVarA = com.netease.nimlib.superteam.b.a(com.netease.nimlib.superteam.a.a(new JSONObject(iMMessageImpl.getAttachStr(false)).getJSONObject("data").getJSONObject(UpdateTeamAttachment.TAG_TINFO)));
            bVarA.f(1);
            bVarA.b(iMMessageImpl.getTime());
            if (z) {
                com.netease.nimlib.v2.p.a.b(bVarA, b(), true);
            } else {
                com.netease.nimlib.v2.p.a.c(bVarA, b(), true);
            }
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("team", "save team info by notify error: " + e.getMessage());
        }
    }

    private com.netease.nimlib.superteam.b a(IMMessageImpl iMMessageImpl, String str) {
        try {
            return com.netease.nimlib.superteam.a.a(iMMessageImpl.getSessionId(), com.netease.nimlib.team.b.b(new JSONObject(iMMessageImpl.getAttachStr(false)).getJSONObject("data").getJSONObject(UpdateTeamAttachment.TAG_TINFO)), str, false);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("team", "update team info by notify error: " + e.getMessage());
            return null;
        }
    }

    protected void a(String str, String str2, ArrayList<String> arrayList) {
        com.netease.nimlib.v2.p.a.a(str, str2, (List<String>) arrayList, b(), true);
    }
}
