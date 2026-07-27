package com.netease.nimlib.superteam.a;

import android.text.TextUtils;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.superteam.b.ag;
import com.netease.nimlib.user.UserInfoDBHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class y extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.superteam.b bVarQuerySuperTeam;
        if (aVar.n()) {
            ag agVar = (ag) aVar;
            String strA = agVar.a();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (agVar.d()) {
                HashSet<String> hashSet = new HashSet();
                Iterator<com.netease.nimlib.push.packet.b.c> it = agVar.b().iterator();
                while (it.hasNext()) {
                    com.netease.nimlib.superteam.c cVarA = com.netease.nimlib.superteam.c.a(it.next());
                    arrayList.add(cVarA);
                    hashSet.add(cVarA.getAccount());
                    if (cVarA.getAccount().equals(a()) && SuperTeamDBHelper.getMemberBits(cVarA.getTid()) != cVarA.a() && (bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(cVarA.getTid())) != null) {
                        com.netease.nimlib.superteam.b.a(bVarQuerySuperTeam, cVarA.a());
                        com.netease.nimlib.i.c.a(bVarQuerySuperTeam, com.netease.nimlib.superteam.c.a.f16772a);
                    }
                }
                com.netease.nimlib.log.b.L("SyncSuperTeamMemberListResponseHandler isRefresh getUpdateTimeTags account = " + hashSet);
                Map<String, Long> updateTimeTags = UserInfoDBHelper.getUpdateTimeTags(hashSet);
                com.netease.nimlib.log.b.L("SyncSuperTeamMemberListResponseHandler isRefresh getUpdateTimeTags = " + updateTimeTags);
                for (String str : hashSet) {
                    Long l = updateTimeTags.get(str);
                    if (!TextUtils.isEmpty(str) && !str.equals(a()) && (l == null || l.longValue() <= 0)) {
                        arrayList3.add(str);
                    }
                }
                for (com.netease.nimlib.superteam.c cVar : SuperTeamDBHelper.queryMemberList(strA)) {
                    if (!hashSet.contains(cVar.getAccount())) {
                        cVar.b(0);
                        arrayList2.add(cVar);
                    }
                }
                SuperTeamDBHelper.refreshAllTeamMembers(strA, arrayList, arrayList2);
                com.netease.nimlib.i.c.b(arrayList, com.netease.nimlib.superteam.c.a.f16772a);
            } else {
                HashSet<String> hashSet2 = new HashSet();
                Iterator<com.netease.nimlib.push.packet.b.c> it2 = agVar.b().iterator();
                while (it2.hasNext()) {
                    com.netease.nimlib.superteam.c cVarA2 = com.netease.nimlib.superteam.c.a(it2.next());
                    if (cVarA2.b() != 1) {
                        SuperTeamDBHelper.deleteTeamMember(strA, cVarA2.getAccount());
                        arrayList2.add(cVarA2);
                    } else {
                        cVarA2.a(strA);
                        arrayList.add(cVarA2);
                        hashSet2.add(cVarA2.getAccount());
                    }
                }
                com.netease.nimlib.log.b.L("SyncSuperTeamMemberListResponseHandler getUpdateTimeTags account = " + hashSet2);
                Map<String, Long> updateTimeTags2 = UserInfoDBHelper.getUpdateTimeTags(hashSet2);
                com.netease.nimlib.log.b.L("SyncSuperTeamMemberListResponseHandler getUpdateTimeTags = " + updateTimeTags2);
                for (String str2 : hashSet2) {
                    Long l2 = updateTimeTags2.get(str2);
                    if (!TextUtils.isEmpty(str2) && !str2.equals(a()) && (l2 == null || l2.longValue() <= 0)) {
                        arrayList3.add(str2);
                    }
                }
                if (arrayList.size() > 0) {
                    com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.superteam.c>) arrayList, com.netease.nimlib.superteam.c.a.f16772a, false, false);
                }
            }
            com.netease.nimlib.i.c.c(arrayList2, com.netease.nimlib.superteam.c.a.f16772a);
            com.netease.nimlib.biz.l.b(strA, agVar.c());
            if (!arrayList3.isEmpty() && com.netease.nimlib.c.r()) {
                com.netease.nimlib.log.b.L("SyncSuperTeamMemberListResponseHandler fetchUserInfo account = " + arrayList3);
                com.netease.nimlib.user.c.a(arrayList3);
            }
            com.netease.nimlib.log.c.b.a.d("SYNC_SUPER_TEAM_MEMBER", "refresh =  " + agVar.d() + ", tid = " + strA + " , member size = " + arrayList.size() + " , time = " + agVar.c());
        }
    }
}
