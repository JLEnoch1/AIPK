package com.netease.nimlib.v2.p;

import android.text.TextUtils;
import com.netease.nimlib.e;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import com.netease.nimlib.sdk.superteam.SuperTeam;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.v2.setting.enums.V2NIMTeamMessageMuteMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamJoinActionStatus;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamJoinActionType;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamType;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeam;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import com.netease.nimlib.team.c;
import com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper;
import com.netease.nimlib.v2.k.d;
import com.netease.nimlib.v2.p.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: com.netease.nimlib.v2.p.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f17498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f17499c;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[V2NIMTeamJoinActionStatus.values().length];
            d = iArr;
            try {
                iArr[V2NIMTeamJoinActionStatus.V2NIM_TEAM_JOIN_ACTION_STATUS_INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[V2NIMTeamJoinActionStatus.V2NIM_TEAM_JOIN_ACTION_STATUS_AGREED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[V2NIMTeamJoinActionStatus.V2NIM_TEAM_JOIN_ACTION_STATUS_REJECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[V2NIMTeamJoinActionStatus.V2NIM_TEAM_JOIN_ACTION_STATUS_EXPIRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[SystemMessageStatus.values().length];
            f17499c = iArr2;
            try {
                iArr2[SystemMessageStatus.init.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17499c[SystemMessageStatus.passed.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17499c[SystemMessageStatus.declined.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17499c[SystemMessageStatus.expired.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[V2NIMTeamJoinActionType.values().length];
            f17498b = iArr3;
            try {
                iArr3[V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_APPLICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17498b[V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_REJECT_APPLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f17498b[V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_INVITATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f17498b[V2NIMTeamJoinActionType.V2NIM_TEAM_JOIN_ACTION_TYPE_REJECT_INVITATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr4 = new int[TeamMessageNotifyTypeEnum.values().length];
            f17497a = iArr4;
            try {
                iArr4[TeamMessageNotifyTypeEnum.Manager.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f17497a[TeamMessageNotifyTypeEnum.Mute.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public static com.netease.nimlib.v2.p.a.b a(c cVar, boolean z) {
        if (cVar == null) {
            return null;
        }
        com.netease.nimlib.team.b.a(cVar);
        if (!z || !com.netease.nimlib.c.m()) {
            return null;
        }
        com.netease.nimlib.v2.p.a.b bVarA = com.netease.nimlib.v2.p.a.b.a(cVar);
        d.a(bVarA);
        return bVarA;
    }

    public static V2NIMTeam b(c cVar, boolean z) {
        if (cVar == null) {
            return null;
        }
        com.netease.nimlib.team.b.a(cVar);
        if (!z || !com.netease.nimlib.c.m()) {
            return null;
        }
        com.netease.nimlib.v2.p.a.b bVarA = com.netease.nimlib.v2.p.a.b.a(cVar);
        d.c(bVarA);
        return bVarA;
    }

    public static V2NIMTeam c(c cVar, boolean z) {
        if (cVar == null) {
            return null;
        }
        com.netease.nimlib.team.b.a(cVar);
        if (!z || !com.netease.nimlib.c.m()) {
            return null;
        }
        com.netease.nimlib.v2.p.a.b bVarA = com.netease.nimlib.v2.p.a.b.a(cVar);
        d.d(bVarA);
        return bVarA;
    }

    public static void d(c cVar, boolean z) {
        if (cVar == null) {
            return;
        }
        c cVarA = com.netease.nimlib.team.b.a(cVar.getId(), false);
        if (z && com.netease.nimlib.c.m()) {
            d.a((V2NIMTeam) com.netease.nimlib.v2.p.a.b.a(cVarA), false);
        }
    }

    public static void e(c cVar, boolean z) {
        if (cVar == null) {
            return;
        }
        c cVarA = com.netease.nimlib.team.b.a(cVar.getId(), true);
        if (z && com.netease.nimlib.c.m()) {
            d.b(com.netease.nimlib.v2.p.a.b.a(cVarA));
        }
    }

    public static int f() {
        return SuperTeamDBHelper.queryTeamCount();
    }

    public static void d(com.netease.nimlib.superteam.b bVar, String str, boolean z) {
        if (bVar == null) {
            return;
        }
        com.netease.nimlib.superteam.b bVarA = com.netease.nimlib.superteam.a.a(bVar.getId(), str, false);
        if (z && com.netease.nimlib.c.m()) {
            d.a((V2NIMTeam) com.netease.nimlib.v2.p.a.b.a(bVarA), false);
        }
    }

    public static void e(com.netease.nimlib.superteam.b bVar, String str, boolean z) {
        if (bVar == null) {
            return;
        }
        com.netease.nimlib.superteam.b bVarA = com.netease.nimlib.superteam.a.a(bVar.getId(), str, true);
        if (z && com.netease.nimlib.c.m()) {
            d.b(com.netease.nimlib.v2.p.a.b.a(bVarA));
        }
    }

    public static com.netease.nimlib.v2.p.a.b a(com.netease.nimlib.superteam.b bVar, String str, boolean z) {
        if (bVar == null) {
            return null;
        }
        com.netease.nimlib.superteam.a.a(bVar, str);
        if (!z || !com.netease.nimlib.c.m()) {
            return null;
        }
        com.netease.nimlib.v2.p.a.b bVarA = com.netease.nimlib.v2.p.a.b.a(bVar);
        d.a(bVarA);
        return bVarA;
    }

    public static V2NIMTeam b(com.netease.nimlib.superteam.b bVar, String str, boolean z) {
        if (bVar == null) {
            return null;
        }
        com.netease.nimlib.superteam.a.a(bVar, str);
        if (!z || !com.netease.nimlib.c.m()) {
            return null;
        }
        com.netease.nimlib.v2.p.a.b bVarA = com.netease.nimlib.v2.p.a.b.a(bVar);
        d.c(bVarA);
        return bVarA;
    }

    public static V2NIMTeam c(com.netease.nimlib.superteam.b bVar, String str, boolean z) {
        if (bVar == null) {
            return null;
        }
        com.netease.nimlib.superteam.a.a(bVar, str);
        if (!z || !com.netease.nimlib.c.m()) {
            return null;
        }
        com.netease.nimlib.v2.p.a.b bVarA = com.netease.nimlib.v2.p.a.b.a(bVar);
        d.d(bVarA);
        return bVarA;
    }

    public static int d() {
        return e() + 0 + f();
    }

    public static int e() {
        return TeamDBHelper.queryTeamCount();
    }

    public static com.netease.nimlib.v2.p.a.b a(String str, com.netease.nimlib.push.packet.b.c cVar, boolean z) {
        c cVarA;
        if (TextUtils.isEmpty(str) || cVar == null || (cVarA = com.netease.nimlib.team.b.a(str, cVar, true, false)) == null || !z || !com.netease.nimlib.c.m()) {
            return null;
        }
        com.netease.nimlib.v2.p.a.b bVarA = com.netease.nimlib.v2.p.a.b.a(cVarA);
        d.d(bVarA);
        return bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(V2NIMTeam v2NIMTeam, V2NIMTeam v2NIMTeam2) {
        if (v2NIMTeam.getCreateTime() == v2NIMTeam2.getCreateTime()) {
            return 0;
        }
        return v2NIMTeam.getCreateTime() > v2NIMTeam2.getCreateTime() ? 1 : -1;
    }

    public static List<V2NIMTeam> c() {
        ArrayList arrayList = new ArrayList();
        Iterator<SuperTeam> it = SuperTeamDBHelper.queryAllTeams().iterator();
        while (it.hasNext()) {
            arrayList.add(com.netease.nimlib.v2.p.a.b.a((com.netease.nimlib.superteam.b) it.next()));
        }
        return arrayList;
    }

    public static List<V2NIMTeam> b() {
        ArrayList arrayList = new ArrayList();
        Iterator<Team> it = TeamDBHelper.queryAllTeams().iterator();
        while (it.hasNext()) {
            arrayList.add(com.netease.nimlib.v2.p.a.b.a((c) it.next()));
        }
        return arrayList;
    }

    public static com.netease.nimlib.v2.p.a.b a(String str, com.netease.nimlib.push.packet.b.c cVar, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || cVar == null) {
            return null;
        }
        com.netease.nimlib.superteam.b bVarA = com.netease.nimlib.superteam.a.a(str, cVar, str2, false);
        if (!z || !com.netease.nimlib.c.m()) {
            return null;
        }
        com.netease.nimlib.v2.p.a.b bVarA2 = com.netease.nimlib.v2.p.a.b.a(bVarA);
        d.d(bVarA2);
        return bVarA2;
    }

    public static int b(List<V2NIMTeamType> list) {
        if (f.c((Collection) list)) {
            return d();
        }
        int iF = list.contains(V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER) ? 0 + f() : 0;
        return list.contains(V2NIMTeamType.V2NIM_TEAM_TYPE_NORMAL) ? iF + e() : iF;
    }

    public static com.netease.nimlib.v2.p.a.b a(String str, V2NIMTeamType v2NIMTeamType) {
        if (TextUtils.isEmpty(str) || v2NIMTeamType == null || v2NIMTeamType == V2NIMTeamType.V2NIM_TEAM_TYPE_INVALID) {
            return null;
        }
        if (v2NIMTeamType == V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER) {
            com.netease.nimlib.superteam.b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(str);
            if (bVarQuerySuperTeam == null) {
                return null;
            }
            return com.netease.nimlib.v2.p.a.b.a(bVarQuerySuperTeam);
        }
        c cVarQueryTeam = TeamDBHelper.queryTeam(str);
        if (cVarQueryTeam == null) {
            return null;
        }
        return com.netease.nimlib.v2.p.a.b.a(cVarQueryTeam);
    }

    public static List<V2NIMTeam> a(List<String> list, V2NIMTeamType v2NIMTeamType) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty() && v2NIMTeamType != null && v2NIMTeamType != V2NIMTeamType.V2NIM_TEAM_TYPE_INVALID) {
            if (v2NIMTeamType == V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER) {
                Map<String, com.netease.nimlib.superteam.b> mapQueryTeamMapById = SuperTeamDBHelper.queryTeamMapById(list);
                if (mapQueryTeamMapById.isEmpty()) {
                    return arrayList;
                }
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    com.netease.nimlib.superteam.b bVar = mapQueryTeamMapById.get(it.next());
                    if (bVar != null) {
                        arrayList.add(com.netease.nimlib.v2.p.a.b.a(bVar));
                    }
                }
            } else {
                Map<String, c> mapQueryTeamMapById2 = TeamDBHelper.queryTeamMapById(list);
                if (mapQueryTeamMapById2.isEmpty()) {
                    return arrayList;
                }
                Iterator<String> it2 = list.iterator();
                while (it2.hasNext()) {
                    c cVar = mapQueryTeamMapById2.get(it2.next());
                    if (cVar != null) {
                        arrayList.add(com.netease.nimlib.v2.p.a.b.a(cVar));
                    }
                }
            }
        }
        return arrayList;
    }

    public static List<V2NIMTeam> a(List<V2NIMTeamType> list) {
        ArrayList arrayList = new ArrayList();
        if (f.c((Collection) list)) {
            return a();
        }
        if (list.contains(V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER)) {
            arrayList.addAll(c());
        }
        if (list.contains(V2NIMTeamType.V2NIM_TEAM_TYPE_NORMAL)) {
            arrayList.addAll(b());
        }
        Collections.sort(arrayList, new Comparator() { // from class: om4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return a.b((V2NIMTeam) obj, (V2NIMTeam) obj2);
            }
        });
        return arrayList;
    }

    public static List<V2NIMTeam> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(b());
        arrayList.addAll(c());
        Collections.sort(arrayList, new Comparator() { // from class: rl4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return a.a((V2NIMTeam) obj, (V2NIMTeam) obj2);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(V2NIMTeam v2NIMTeam, V2NIMTeam v2NIMTeam2) {
        if (v2NIMTeam.getCreateTime() == v2NIMTeam2.getCreateTime()) {
            return 0;
        }
        return v2NIMTeam.getCreateTime() > v2NIMTeam2.getCreateTime() ? 1 : -1;
    }

    public static void a(List<com.netease.nimlib.team.f> list, boolean z, boolean z2) {
        com.netease.nimlib.team.f next;
        List<com.netease.nimlib.team.f> listQueryMemberListByServerTeamMembers = TeamDBHelper.queryMemberListByServerTeamMembers(list);
        HashMap map = new HashMap();
        for (com.netease.nimlib.team.f fVar : list) {
            if (fVar.getAccount().equals(e.b())) {
                Iterator<com.netease.nimlib.team.f> it = listQueryMemberListByServerTeamMembers.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Objects.equals(fVar.getTid(), next.getTid()) && Objects.equals(fVar.getAccount(), next.getAccount())) {
                        break;
                    }
                }
                if (next != null && next.a() != fVar.a()) {
                    com.netease.nimlib.log.b.a("notifyTeamAsMemberBitsUpdated need update member.tid = %s,member.account = %s", fVar.getTid(), fVar.getAccount());
                    map.put(fVar.getTid(), fVar);
                }
            }
        }
        ArrayList<Team> arrayListQueryTeamListById = TeamDBHelper.queryTeamListById(new ArrayList(map.keySet()));
        ArrayList arrayList = new ArrayList();
        for (Team team : arrayListQueryTeamListById) {
            if (team != null) {
                c cVar = (c) team;
                com.netease.nimlib.team.f fVar2 = (com.netease.nimlib.team.f) map.get(cVar.getId());
                if (fVar2 != null) {
                    c.a(cVar, fVar2.a());
                    arrayList.add(cVar);
                    if (z2 && com.netease.nimlib.c.m()) {
                        d.d(com.netease.nimlib.v2.p.a.b.a(cVar));
                    }
                }
            }
        }
        com.netease.nimlib.i.c.k(arrayList);
        TeamDBHelper.saveTeamMembers(list);
        com.netease.nimlib.i.c.l(list);
        if (z2) {
            ArrayList arrayList2 = new ArrayList();
            if (z) {
                for (com.netease.nimlib.team.f fVar3 : list) {
                    if (!fVar3.getAccount().equals(e.b())) {
                        arrayList2.add(com.netease.nimlib.v2.p.a.e.a(fVar3));
                    }
                }
                d.a(arrayList2);
                return;
            }
            Iterator<com.netease.nimlib.team.f> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(com.netease.nimlib.v2.p.a.e.a(it2.next()));
            }
            d.c(arrayList2);
        }
    }

    public static void a(com.netease.nimlib.team.f fVar, boolean z) {
        c cVarQueryTeam;
        V2NIMTeamMessageMuteMode v2NIMTeamMessageMuteModeA = null;
        if (!fVar.getAccount().equals(e.b()) || TeamDBHelper.getMemberBits(fVar.getTid()) == fVar.a()) {
            cVarQueryTeam = null;
        } else {
            cVarQueryTeam = TeamDBHelper.queryTeam(fVar.getTid());
            if (cVarQueryTeam != null) {
                c.a(cVarQueryTeam, fVar.a());
                v2NIMTeamMessageMuteModeA = a(cVarQueryTeam.getMessageNotifyType());
                com.netease.nimlib.i.c.a(cVarQueryTeam);
            }
        }
        TeamDBHelper.saveTeamMember(fVar);
        com.netease.nimlib.i.c.a(fVar);
        if (z && com.netease.nimlib.c.m()) {
            if (v2NIMTeamMessageMuteModeA != null) {
                V2ConversationDBHelper.getInstance().completeDataByTeam(cVarQueryTeam.getName(), cVarQueryTeam, true);
                com.netease.nimlib.v2.k.c.a(fVar.getTid(), V2NIMTeamType.V2NIM_TEAM_TYPE_NORMAL, v2NIMTeamMessageMuteModeA);
            } else {
                d.c(f.a(com.netease.nimlib.v2.p.a.e.a(fVar)));
            }
        }
    }

    public static void a(com.netease.nimlib.push.packet.b.c cVar, boolean z) {
        com.netease.nimlib.log.c.b.a.d("V2TeamHelper", String.format("updateTeamMember, member property: %s", cVar));
        com.netease.nimlib.team.f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(cVar.c(1), cVar.c(3));
        if (fVarQueryTeamMember != null) {
            if (cVar.g(5)) {
                fVarQueryTeamMember.c(cVar.c(5));
            }
            if (cVar.g(7)) {
                fVarQueryTeamMember.a(cVar.e(7));
            }
            if (cVar.g(12)) {
                fVarQueryTeamMember.e(cVar.c(12));
            }
            if (cVar.g(13)) {
                fVarQueryTeamMember.c(cVar.d(13));
            }
            if (cVar.g(11)) {
                fVarQueryTeamMember.c(cVar.e(11));
            }
            a(fVarQueryTeamMember, z);
        }
    }

    public static void a(List<com.netease.nimlib.superteam.c> list, String str, boolean z, boolean z2) {
        com.netease.nimlib.superteam.c next;
        List<com.netease.nimlib.superteam.c> listQueryMemberListByServerTeamMembers = SuperTeamDBHelper.queryMemberListByServerTeamMembers(list);
        HashMap map = new HashMap();
        for (com.netease.nimlib.superteam.c cVar : list) {
            if (cVar.getAccount().equals(e.b())) {
                Iterator<com.netease.nimlib.superteam.c> it = listQueryMemberListByServerTeamMembers.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Objects.equals(cVar.getTid(), next.getTid()) && Objects.equals(cVar.getAccount(), next.getAccount())) {
                        break;
                    }
                }
                if (next != null && next.a() != cVar.a()) {
                    com.netease.nimlib.log.b.a("superTeam notifyTeamAsMemberBitsUpdated need update member.tid = %s,member.account = %s", cVar.getTid(), cVar.getAccount());
                    map.put(cVar.getTid(), cVar);
                }
            }
        }
        ArrayList<SuperTeam> arrayListQuerySuperTeamListById = SuperTeamDBHelper.querySuperTeamListById(new ArrayList(map.keySet()));
        ArrayList arrayList = new ArrayList();
        for (SuperTeam superTeam : arrayListQuerySuperTeamListById) {
            if (superTeam != null) {
                com.netease.nimlib.superteam.b bVar = (com.netease.nimlib.superteam.b) superTeam;
                com.netease.nimlib.superteam.c cVar2 = (com.netease.nimlib.superteam.c) map.get(superTeam.getId());
                if (cVar2 != null) {
                    com.netease.nimlib.superteam.b.a(bVar, cVar2.a());
                    arrayList.add(bVar);
                    if (z2 && com.netease.nimlib.c.m()) {
                        d.d(com.netease.nimlib.v2.p.a.b.a(bVar));
                    }
                }
            }
        }
        com.netease.nimlib.i.c.a(arrayList, str);
        SuperTeamDBHelper.saveTeamMembers(list);
        com.netease.nimlib.i.c.b(list, str);
        if (z2) {
            ArrayList arrayList2 = new ArrayList();
            if (z) {
                for (com.netease.nimlib.superteam.c cVar3 : list) {
                    if (!cVar3.getAccount().equals(e.b())) {
                        arrayList2.add(com.netease.nimlib.v2.p.a.e.a(cVar3));
                    }
                }
                d.a(arrayList2);
                return;
            }
            Iterator<com.netease.nimlib.superteam.c> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(com.netease.nimlib.v2.p.a.e.a(it2.next()));
            }
            d.c(arrayList2);
        }
    }

    public static void a(com.netease.nimlib.superteam.c cVar, String str, boolean z) {
        com.netease.nimlib.superteam.b bVarQuerySuperTeam;
        V2NIMTeamMessageMuteMode v2NIMTeamMessageMuteModeA = null;
        if (!cVar.getAccount().equals(e.b()) || SuperTeamDBHelper.getMemberBits(cVar.getTid()) == cVar.a()) {
            bVarQuerySuperTeam = null;
        } else {
            bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(cVar.getTid());
            if (bVarQuerySuperTeam != null) {
                com.netease.nimlib.superteam.b.a(bVarQuerySuperTeam, cVar.a());
                v2NIMTeamMessageMuteModeA = a(bVarQuerySuperTeam.getMessageNotifyType());
                com.netease.nimlib.i.c.a(bVarQuerySuperTeam, str);
            }
        }
        SuperTeamDBHelper.saveTeamMember(cVar);
        com.netease.nimlib.i.c.a(cVar, str);
        if (z && com.netease.nimlib.c.m()) {
            if (v2NIMTeamMessageMuteModeA != null) {
                V2ConversationDBHelper.getInstance().completeDataBySuperTeam(bVarQuerySuperTeam.getName(), bVarQuerySuperTeam, true);
                com.netease.nimlib.v2.k.c.a(cVar.getTid(), V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER, v2NIMTeamMessageMuteModeA);
            } else {
                d.c(f.a(com.netease.nimlib.v2.p.a.e.a(cVar)));
            }
        }
    }

    public static void a(com.netease.nimlib.push.packet.b.c cVar, String str, boolean z) {
        com.netease.nimlib.superteam.c cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(cVar.c(1), cVar.c(3));
        if (cVarQueryTeamMember != null) {
            if (cVar.g(5)) {
                cVarQueryTeamMember.c(cVar.c(5));
            }
            if (cVar.g(7)) {
                cVarQueryTeamMember.a(cVar.e(7));
            }
            if (cVar.g(12)) {
                cVarQueryTeamMember.e(cVar.c(12));
            }
            if (cVar.g(13)) {
                cVarQueryTeamMember.c(cVar.d(13));
            }
            if (cVar.g(11)) {
                cVarQueryTeamMember.c(cVar.e(11));
            }
            a(cVarQueryTeamMember, str, z);
        }
    }

    public static void a(String str, String str2, boolean z, boolean z2) {
        com.netease.nimlib.team.f fVarA = com.netease.nimlib.team.b.a(str, str2, z);
        if (z2 && com.netease.nimlib.c.m()) {
            d.c(f.a(com.netease.nimlib.v2.p.a.e.a(fVarA)));
        }
    }

    public static void a(String str, List<String> list, boolean z, String str2, boolean z2) {
        List<com.netease.nimlib.superteam.c> listA = com.netease.nimlib.superteam.a.a(str, list, z, str2);
        if (z2 && com.netease.nimlib.c.m()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.netease.nimlib.superteam.c> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(com.netease.nimlib.v2.p.a.e.a(it.next()));
            }
            d.c(arrayList);
        }
    }

    public static List<V2NIMTeamMember> a(String str, V2NIMTeamType v2NIMTeamType, List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str) || v2NIMTeamType == null || v2NIMTeamType == V2NIMTeamType.V2NIM_TEAM_TYPE_INVALID || f.c((Collection) list)) {
            return arrayList;
        }
        if (v2NIMTeamType == V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER) {
            Iterator<com.netease.nimlib.superteam.c> it = SuperTeamDBHelper.queryMemberByIds(str, list).iterator();
            while (it.hasNext()) {
                arrayList.add(com.netease.nimlib.v2.p.a.e.a(it.next()));
            }
        } else {
            Iterator<com.netease.nimlib.team.f> it2 = TeamDBHelper.queryMemberByIds(str, list).iterator();
            while (it2.hasNext()) {
                arrayList.add(com.netease.nimlib.v2.p.a.e.a(it2.next()));
            }
        }
        return arrayList;
    }

    public static void a(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        TeamDBHelper.deleteTeamMember(str, str2);
        com.netease.nimlib.team.f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(str, str2);
        if (fVarQueryTeamMember == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(fVarQueryTeamMember);
        com.netease.nimlib.i.c.m(arrayList);
        if (!z || str2.equals(e.b())) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(com.netease.nimlib.v2.p.a.e.a(fVarQueryTeamMember));
        d.b(arrayList2);
    }

    public static void a(String str, String str2, List<String> list, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || f.c((Collection) list)) {
            return;
        }
        List<com.netease.nimlib.team.f> listQueryMemberListByAccids = TeamDBHelper.queryMemberListByAccids(str, list);
        if (f.c((Collection) listQueryMemberListByAccids)) {
            return;
        }
        TeamDBHelper.deleteTeamMembers(str, list);
        com.netease.nimlib.i.c.m(listQueryMemberListByAccids);
        if (z) {
            String strB = e.b();
            ArrayList arrayList = new ArrayList();
            for (com.netease.nimlib.team.f fVar : listQueryMemberListByAccids) {
                if (!fVar.getAccount().equals(strB)) {
                    arrayList.add(com.netease.nimlib.v2.p.a.e.a(fVar));
                }
            }
            d.a(str2, arrayList);
        }
    }

    public static void a(String str, String str2, String str3, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SuperTeamDBHelper.deleteTeamMember(str, str2);
        com.netease.nimlib.superteam.c cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(str, str2);
        if (cVarQueryTeamMember == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(cVarQueryTeamMember);
        com.netease.nimlib.i.c.c(arrayList, str3);
        if (!z || str2.equals(e.b())) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(com.netease.nimlib.v2.p.a.e.a(cVarQueryTeamMember));
        d.b(arrayList2);
    }

    public static void a(String str, String str2, List<String> list, String str3, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || f.c((Collection) list)) {
            return;
        }
        List<com.netease.nimlib.superteam.c> listQueryTeamMembers = SuperTeamDBHelper.queryTeamMembers(str, list);
        if (f.c((Collection) listQueryTeamMembers)) {
            return;
        }
        SuperTeamDBHelper.deleteTeamMembers(str, list);
        com.netease.nimlib.i.c.c(listQueryTeamMembers, str3);
        if (z) {
            String strB = e.b();
            ArrayList arrayList = new ArrayList();
            for (com.netease.nimlib.superteam.c cVar : listQueryTeamMembers) {
                if (!cVar.getAccount().equals(strB)) {
                    arrayList.add(com.netease.nimlib.v2.p.a.e.a(cVar));
                }
            }
            d.a(str2, arrayList);
        }
    }

    public static V2NIMTeamMessageMuteMode a(TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnum) {
        if (teamMessageNotifyTypeEnum == null) {
            return null;
        }
        int i = AnonymousClass1.f17497a[teamMessageNotifyTypeEnum.ordinal()];
        if (i == 1) {
            return V2NIMTeamMessageMuteMode.V2NIM_TEAM_MESSAGE_MUTE_MODE_NORMAL_ON;
        }
        if (i != 2) {
            return V2NIMTeamMessageMuteMode.V2NIM_TEAM_MESSAGE_MUTE_MODE_OFF;
        }
        return V2NIMTeamMessageMuteMode.V2NIM_TEAM_MESSAGE_MUTE_MODE_ON;
    }

    public static List<V2NIMTeamJoinActionInfo> a(List<V2NIMTeamJoinActionType> list, long j, int i, List<V2NIMTeamJoinActionStatus> list2) {
        ArrayList arrayList = new ArrayList();
        if (f.c((Collection) list)) {
            arrayList.add(SystemMessageType.ApplyJoinTeam);
            arrayList.add(SystemMessageType.RejectTeamApply);
            arrayList.add(SystemMessageType.TeamInvite);
            arrayList.add(SystemMessageType.DeclineTeamInvite);
            arrayList.add(SystemMessageType.SuperTeamApply);
            arrayList.add(SystemMessageType.SuperTeamApplyReject);
            arrayList.add(SystemMessageType.SuperTeamInvite);
            arrayList.add(SystemMessageType.SuperTeamInviteReject);
        } else {
            Iterator<V2NIMTeamJoinActionType> it = list.iterator();
            while (it.hasNext()) {
                int i2 = AnonymousClass1.f17498b[it.next().ordinal()];
                if (i2 == 1) {
                    arrayList.add(SystemMessageType.ApplyJoinTeam);
                    arrayList.add(SystemMessageType.SuperTeamApply);
                } else if (i2 == 2) {
                    arrayList.add(SystemMessageType.RejectTeamApply);
                    arrayList.add(SystemMessageType.SuperTeamApplyReject);
                } else if (i2 == 3) {
                    arrayList.add(SystemMessageType.TeamInvite);
                    arrayList.add(SystemMessageType.SuperTeamInvite);
                } else if (i2 == 4) {
                    arrayList.add(SystemMessageType.DeclineTeamInvite);
                    arrayList.add(SystemMessageType.SuperTeamInviteReject);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (f.c((Collection) list2)) {
            arrayList2.add(SystemMessageStatus.init);
            arrayList2.add(SystemMessageStatus.passed);
            arrayList2.add(SystemMessageStatus.declined);
            arrayList2.add(SystemMessageStatus.expired);
        } else {
            Iterator<V2NIMTeamJoinActionStatus> it2 = list2.iterator();
            while (it2.hasNext()) {
                SystemMessageStatus systemMessageStatusA = a(it2.next());
                if (systemMessageStatusA != null) {
                    arrayList2.add(systemMessageStatusA);
                }
            }
        }
        ArrayList<SystemMessage> arrayListQuerySystemMessage = MsgDBHelper.querySystemMessage(arrayList, arrayList2, j, i);
        ArrayList arrayList3 = new ArrayList();
        if (f.d((Collection) arrayListQuerySystemMessage)) {
            Iterator<SystemMessage> it3 = arrayListQuerySystemMessage.iterator();
            while (it3.hasNext()) {
                com.netease.nimlib.v2.p.a.c cVarA = com.netease.nimlib.v2.p.a.c.a(it3.next());
                if (cVarA != null) {
                    arrayList3.add(cVarA);
                }
            }
        }
        return arrayList3;
    }

    public static void a(V2NIMTeamJoinActionInfo v2NIMTeamJoinActionInfo, V2NIMTeamJoinActionStatus v2NIMTeamJoinActionStatus) {
        SystemMessageStatus systemMessageStatusA;
        if (v2NIMTeamJoinActionInfo == null || v2NIMTeamJoinActionStatus == null || (systemMessageStatusA = a(v2NIMTeamJoinActionStatus)) == null) {
            return;
        }
        MsgDBHelper.updateSystemMessageStatus(v2NIMTeamJoinActionInfo.getTeamId(), a(v2NIMTeamJoinActionInfo.getActionType(), v2NIMTeamJoinActionInfo.getTeamType()), SystemMessageStatus.init, systemMessageStatusA);
    }

    public static V2NIMTeamJoinActionStatus a(SystemMessageStatus systemMessageStatus) {
        if (systemMessageStatus == null) {
            return null;
        }
        int i = AnonymousClass1.f17499c[systemMessageStatus.ordinal()];
        if (i == 1) {
            return V2NIMTeamJoinActionStatus.V2NIM_TEAM_JOIN_ACTION_STATUS_INIT;
        }
        if (i == 2) {
            return V2NIMTeamJoinActionStatus.V2NIM_TEAM_JOIN_ACTION_STATUS_AGREED;
        }
        if (i == 3) {
            return V2NIMTeamJoinActionStatus.V2NIM_TEAM_JOIN_ACTION_STATUS_REJECTED;
        }
        if (i != 4) {
            return null;
        }
        return V2NIMTeamJoinActionStatus.V2NIM_TEAM_JOIN_ACTION_STATUS_EXPIRED;
    }

    private static SystemMessageStatus a(V2NIMTeamJoinActionStatus v2NIMTeamJoinActionStatus) {
        if (v2NIMTeamJoinActionStatus == null) {
            return null;
        }
        int i = AnonymousClass1.d[v2NIMTeamJoinActionStatus.ordinal()];
        if (i == 1) {
            return SystemMessageStatus.init;
        }
        if (i == 2) {
            return SystemMessageStatus.passed;
        }
        if (i == 3) {
            return SystemMessageStatus.declined;
        }
        if (i != 4) {
            return null;
        }
        return SystemMessageStatus.expired;
    }

    private static SystemMessageType a(V2NIMTeamJoinActionType v2NIMTeamJoinActionType, V2NIMTeamType v2NIMTeamType) {
        if (v2NIMTeamJoinActionType == null || v2NIMTeamType == null) {
            return null;
        }
        int i = AnonymousClass1.f17498b[v2NIMTeamJoinActionType.ordinal()];
        if (i == 1) {
            if (v2NIMTeamType == V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER) {
                return SystemMessageType.SuperTeamApply;
            }
            return SystemMessageType.ApplyJoinTeam;
        }
        if (i == 2) {
            if (v2NIMTeamType == V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER) {
                return SystemMessageType.SuperTeamApplyReject;
            }
            return SystemMessageType.RejectTeamApply;
        }
        if (i == 3) {
            if (v2NIMTeamType == V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER) {
                return SystemMessageType.SuperTeamInvite;
            }
            return SystemMessageType.TeamInvite;
        }
        if (i != 4) {
            return null;
        }
        if (v2NIMTeamType == V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER) {
            return SystemMessageType.SuperTeamInviteReject;
        }
        return SystemMessageType.DeclineTeamInvite;
    }
}
