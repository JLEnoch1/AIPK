package com.netease.nimlib.push.a.a;

import android.util.Pair;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.n.p;
import com.netease.nimlib.o.f;
import com.netease.nimlib.plugin.interact.IMixPushInteract;
import com.netease.nimlib.push.h;
import com.netease.nimlib.sdk.auth.constant.LoginSyncStatus;
import com.netease.nimlib.sdk.superteam.SuperTeam;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.biz.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15906a;

    public e(boolean z) {
        this.f15906a = z;
    }

    private void b() {
        if (!com.netease.nimlib.c.p()) {
            com.netease.nimlib.log.c.b.a.N("sync superTeam member disable");
            return;
        }
        ArrayList<SuperTeam> arrayListQueryAllSuperTeams = SuperTeamDBHelper.queryAllSuperTeams();
        ArrayList<Pair<String, Long>> arrayList = new ArrayList<>();
        ArrayList<Pair<String, Long>> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        for (SuperTeam superTeam : arrayListQueryAllSuperTeams) {
            long jE = l.e(superTeam.getId());
            if (jE == 0) {
                arrayList3.add(superTeam.getId());
            }
            if (jE == 0 || ((com.netease.nimlib.superteam.b) superTeam).d() > jE) {
                if (superTeam.getMemberLimit() > 2000) {
                    arrayList.add(new Pair<>(superTeam.getId(), Long.valueOf(jE)));
                } else {
                    arrayList2.add(new Pair<>(superTeam.getId(), Long.valueOf(jE)));
                }
            }
        }
        if (arrayList3.size() > 0 && SuperTeamDBHelper.clearTeamMembers(false, arrayList3) < 0) {
            com.netease.nimlib.log.c.b.a.N("clear super team member dirty data failed");
            com.netease.nimlib.i.c.b(false);
            return;
        }
        com.netease.nimlib.log.c.b.a.N("clear super team member dirty data, size =" + arrayList3.size() + " , data = " + arrayList3);
        List<Pair<String, Long>> listA = a(arrayList, arrayList2);
        if (listA == null || listA.isEmpty()) {
            com.netease.nimlib.i.c.b(true);
            com.netease.nimlib.log.c.b.a.N("no need to sync super team member info ");
            return;
        }
        a(listA, 0, 500);
        com.netease.nimlib.log.c.b.a.N("sync super team member info , request amount = " + listA.size() + " , data = " + listA);
    }

    private void c() {
        if (!com.netease.nimlib.c.o()) {
            com.netease.nimlib.log.c.b.a.N("sync team member disable");
            return;
        }
        ArrayList<Team> arrayListQueryAllTeams = TeamDBHelper.queryAllTeams();
        if (f.c((Collection) arrayListQueryAllTeams)) {
            com.netease.nimlib.i.c.a(true);
            return;
        }
        ArrayList arrayList = new ArrayList(arrayListQueryAllTeams.size());
        ArrayList arrayList2 = new ArrayList();
        for (Team team : arrayListQueryAllTeams) {
            long jD = l.d(team.getId());
            if (jD == 0) {
                arrayList2.add(team.getId());
            }
            if (jD == 0 || ((com.netease.nimlib.team.c) team).d() > jD) {
                arrayList.add(new Pair(team.getId(), Long.valueOf(jD)));
            }
        }
        if (arrayList2.size() > 0 && TeamDBHelper.clearTeamMembers(false, arrayList2) < 0) {
            com.netease.nimlib.log.c.b.a.N("clear team member dirty data failed");
            com.netease.nimlib.i.c.a(false);
            return;
        }
        com.netease.nimlib.log.c.b.a.N("clear team member dirty data, size =" + arrayList2.size() + " , data = " + arrayList2);
        if (arrayList.size() <= 0) {
            com.netease.nimlib.i.c.a(true);
            com.netease.nimlib.log.c.b.a.N("no need to sync team member info ");
            return;
        }
        i.a().a(new com.netease.nimlib.biz.d.i.c(arrayList), com.netease.nimlib.biz.g.a.d);
        com.netease.nimlib.log.c.b.a.N("sync team member info , size = " + arrayList.size() + " , data = " + arrayList);
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        p.a(aVar.n(), aVar.r());
        if (this.f15906a) {
            h.k().h();
            if (aVar.n()) {
                com.netease.nimlib.log.c.b.a.O("SDK login sync data succeed");
                return;
            }
            com.netease.nimlib.log.c.b.a.O("SDK login sync data failed, disconnect link! code=" + aVar.r());
            h.k().g();
            return;
        }
        a();
        long jA = ((com.netease.nimlib.push.a.c.i) aVar).a();
        if (jA == 0) {
            com.netease.nimlib.log.c.b.a.N("this is fake sync response in ui process");
            return;
        }
        if (!com.netease.nimlib.v2.conversation.cache.b.a().b()) {
            com.netease.nimlib.log.c.b.a.d("SyncResponseHandler", "5-1 sync end, and conversation sync end, complete data");
            com.netease.nimlib.v2.conversation.cache.a.a().e();
            com.netease.nimlib.v2.conversation.cache.a.a().f();
            com.netease.nimlib.v2.conversation.cache.a.a().g();
        }
        com.netease.nimlib.e.d(false);
        if (aVar.n()) {
            l.o(jA);
            com.netease.nimlib.session.a.d.a().a(jA);
        }
        com.netease.nimlib.log.c.b.a.N("SDK login sync data completed");
        com.netease.nimlib.e.i();
        com.netease.nimlib.i.c.a(LoginSyncStatus.SYNC_COMPLETED);
        c();
        b();
    }

    private void a() {
        IMixPushInteract iMixPushInteract = (IMixPushInteract) com.netease.nimlib.plugin.interact.b.a().a(IMixPushInteract.class);
        if (iMixPushInteract != null) {
            iMixPushInteract.a();
        }
    }

    private List<Pair<String, Long>> a(ArrayList<Pair<String, Long>> arrayList, ArrayList<Pair<String, Long>> arrayList2) {
        int size = arrayList.size();
        int size2 = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= size && i2 >= size2) {
                return arrayList3;
            }
            int iMin = Math.min(size - i, 10);
            if (i < size) {
                int i3 = i + iMin;
                arrayList3.addAll(arrayList.subList(i, i3));
                i = i3;
            }
            int iMin2 = Math.min(size2 - i2, 500 - iMin);
            if (i2 < size2) {
                int i4 = i2 + iMin2;
                arrayList3.addAll(arrayList2.subList(i2, i4));
                i2 = i4;
            }
            int i5 = (500 - iMin2) - iMin;
            for (int i6 = 0; i6 < i5; i6++) {
                arrayList3.add(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final List<Pair<String, Long>> list, final int i, final int i2) {
        int size;
        if (list == null || i >= (size = list.size()) || i < 0 || i2 <= 0) {
            return;
        }
        final int iMin = Math.min(size, i + i2);
        final boolean z = iMin == size;
        List<Pair<String, Long>> listSubList = list.subList(i, iMin);
        int iIndexOf = listSubList.indexOf(null);
        if (iIndexOf != -1) {
            listSubList = listSubList.subList(0, iIndexOf);
        }
        i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.i.b(listSubList)) { // from class: com.netease.nimlib.push.a.a.e.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (z) {
                    com.netease.nimlib.i.c.b(aVar.n());
                    return;
                }
                com.netease.nimlib.log.c.b.a.N("sync super team, startIndex=" + i + ", stopIndex=" + iMin + ", code=" + aVar.r());
                e.this.a(list, iMin, i2);
            }
        });
    }
}
