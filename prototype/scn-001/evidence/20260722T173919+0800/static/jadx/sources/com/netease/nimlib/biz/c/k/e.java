package com.netease.nimlib.biz.c.k;

import android.text.TextUtils;
import com.netease.nimlib.team.TeamDBHelper;
import com.netease.nimlib.user.UserInfoDBHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.team.c cVarQueryTeam;
        if (aVar.n()) {
            boolean z = aVar.j().k() == 111;
            com.netease.nimlib.biz.e.l.f fVar = (com.netease.nimlib.biz.e.l.f) aVar;
            String strA = fVar.a();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (fVar.d()) {
                HashSet<String> hashSet = new HashSet();
                Iterator<com.netease.nimlib.push.packet.b.c> it = fVar.b().iterator();
                while (it.hasNext()) {
                    com.netease.nimlib.team.f fVarA = com.netease.nimlib.team.f.a(it.next());
                    arrayList.add(fVarA);
                    hashSet.add(fVarA.getAccount());
                    if (fVarA.getAccount().equals(a()) && TeamDBHelper.getMemberBits(fVarA.getTid()) != fVarA.a() && (cVarQueryTeam = TeamDBHelper.queryTeam(fVarA.getTid())) != null) {
                        com.netease.nimlib.team.c.a(cVarQueryTeam, fVarA.a());
                        TeamDBHelper.saveTeam(cVarQueryTeam);
                        com.netease.nimlib.i.c.a(cVarQueryTeam);
                    }
                }
                if (z) {
                    com.netease.nimlib.log.b.L(b() + " isRefresh getUpdateTimeTags account = " + hashSet);
                    Map<String, Long> updateTimeTags = UserInfoDBHelper.getUpdateTimeTags(hashSet);
                    com.netease.nimlib.log.b.L(b() + " isRefresh getUpdateTimeTags = " + updateTimeTags);
                    for (String str : hashSet) {
                        Long l = updateTimeTags.get(str);
                        if (!TextUtils.isEmpty(str) && !str.equals(a()) && (l == null || l.longValue() <= 0)) {
                            arrayList3.add(str);
                        }
                    }
                }
                for (com.netease.nimlib.team.f fVar2 : TeamDBHelper.queryMemberList(strA)) {
                    if (!hashSet.contains(fVar2.getAccount())) {
                        fVar2.b(0);
                        arrayList2.add(fVar2);
                    }
                }
                TeamDBHelper.refreshAllTeamMembers(strA, arrayList, arrayList2);
                com.netease.nimlib.i.c.l(arrayList);
            } else {
                HashSet<String> hashSet2 = new HashSet();
                Iterator<com.netease.nimlib.push.packet.b.c> it2 = fVar.b().iterator();
                while (it2.hasNext()) {
                    com.netease.nimlib.team.f fVarA2 = com.netease.nimlib.team.f.a(it2.next());
                    if (fVarA2.b() == 1) {
                        fVarA2.a(strA);
                        arrayList.add(fVarA2);
                        hashSet2.add(fVarA2.getAccount());
                    } else if (TeamDBHelper.queryTeamMember(strA, fVarA2.getAccount()) != null) {
                        TeamDBHelper.deleteTeamMember(strA, fVarA2.getAccount());
                        arrayList2.add(fVarA2);
                    }
                }
                if (z) {
                    com.netease.nimlib.log.b.L(b() + " getUpdateTimeTags account = " + hashSet2);
                    Map<String, Long> updateTimeTags2 = UserInfoDBHelper.getUpdateTimeTags(hashSet2);
                    com.netease.nimlib.log.b.L(b() + " getUpdateTimeTags = " + updateTimeTags2);
                    for (String str2 : hashSet2) {
                        Long l2 = updateTimeTags2.get(str2);
                        if (!TextUtils.isEmpty(str2) && !str2.equals(a()) && (l2 == null || l2.longValue() <= 0)) {
                            arrayList3.add(str2);
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    com.netease.nimlib.v2.p.a.a((List<com.netease.nimlib.team.f>) arrayList, false, false);
                }
            }
            com.netease.nimlib.i.c.m(arrayList2);
            com.netease.nimlib.biz.l.a(strA, fVar.c());
            if (z && !arrayList3.isEmpty() && com.netease.nimlib.c.q()) {
                com.netease.nimlib.log.b.L(b() + " fetchUserInfo account = " + arrayList3);
                com.netease.nimlib.user.c.a(arrayList3);
            }
            com.netease.nimlib.log.c.b.a.d(b(), "refresh =  " + fVar.d() + " , sync = " + z + " , tid = " + strA + " , member size = " + arrayList.size() + " , time = " + fVar.c());
        }
    }

    protected String b() {
        return "GetMemberListResponseHandler";
    }
}
