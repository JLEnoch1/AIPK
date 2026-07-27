package com.netease.nimlib.v2.k;

import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.team.V2NIMTeamListener;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeam;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo;
import com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember;
import com.netease.nimlib.v2.k.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArraySet<V2NIMTeamListener> f17374a = new CopyOnWriteArraySet<>();

    public static boolean a(V2NIMTeamListener v2NIMTeamListener) {
        return f17374a.add(v2NIMTeamListener);
    }

    public static boolean b(V2NIMTeamListener v2NIMTeamListener) {
        return f17374a.remove(v2NIMTeamListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c() {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onSyncFinished();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d() {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onSyncStarted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(V2NIMTeam v2NIMTeam) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onTeamInfoUpdated(v2NIMTeam);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(V2NIMTeam v2NIMTeam) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onTeamJoined(v2NIMTeam);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(V2NIMTeam v2NIMTeam) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onTeamDismissed(v2NIMTeam);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(V2NIMTeam v2NIMTeam) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onTeamCreated(v2NIMTeam);
        }
    }

    public static void a() {
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onSyncStarted");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: h15
            @Override // java.lang.Runnable
            public final void run() {
                d.d();
            }
        });
    }

    public static void b() {
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onSyncFinished");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: yz4
            @Override // java.lang.Runnable
            public final void run() {
                d.c();
            }
        });
    }

    public static void c(final V2NIMTeam v2NIMTeam) {
        if (v2NIMTeam == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onTeamJoined, teams is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamJoined start,team: " + v2NIMTeam);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: x15
            @Override // java.lang.Runnable
            public final void run() {
                d.f(v2NIMTeam);
            }
        });
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamJoined end");
    }

    public static void d(final V2NIMTeam v2NIMTeam) {
        if (v2NIMTeam == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onTeamInfoUpdated, teams is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamInfoUpdated start, team: " + v2NIMTeam);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: x05
            @Override // java.lang.Runnable
            public final void run() {
                d.e(v2NIMTeam);
            }
        });
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamInfoUpdated end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(List list) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onTeamMemberLeft(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(List list) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onTeamMemberJoined(list);
        }
    }

    public static void a(final V2NIMError v2NIMError) {
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onSyncFailed, error: " + v2NIMError);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: l15
            @Override // java.lang.Runnable
            public final void run() {
                d.b(v2NIMError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(V2NIMError v2NIMError) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onSyncFailed(v2NIMError);
        }
    }

    public static void a(final V2NIMTeam v2NIMTeam) {
        if (v2NIMTeam == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onTeamCreated, teams is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamCreated start, team: " + v2NIMTeam);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: p15
            @Override // java.lang.Runnable
            public final void run() {
                d.h(v2NIMTeam);
            }
        });
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamCreated end");
    }

    public static void b(final V2NIMTeam v2NIMTeam) {
        if (v2NIMTeam == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onTeamDismissed, teams is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamDismissed start");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: m05
            @Override // java.lang.Runnable
            public final void run() {
                d.g(v2NIMTeam);
            }
        });
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamDismissed end");
    }

    public static void c(final List<V2NIMTeamMember> list) {
        if (f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onTeamMemberInfoUpdated, members is empty");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberInfoUpdated start");
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberInfoUpdated, members.size: " + list.size());
        Iterator<V2NIMTeamMember> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.log.c.b.a.c("V2NIMTeamNotificationCenter", "onTeamMemberInfoUpdated, member = " + it.next());
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberInfoUpdated end");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: j05
            @Override // java.lang.Runnable
            public final void run() {
                d.d(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(List list) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onTeamMemberInfoUpdated(list);
        }
    }

    public static void a(final V2NIMTeam v2NIMTeam, final boolean z) {
        if (v2NIMTeam == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onTeamLeft, team is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamLeft, team: " + v2NIMTeam + ", isKicked: " + z);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: d15
            @Override // java.lang.Runnable
            public final void run() {
                d.b(v2NIMTeam, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(V2NIMTeam v2NIMTeam, boolean z) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onTeamLeft(v2NIMTeam, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(String str, List list) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onTeamMemberKicked(str, list);
        }
    }

    public static void a(final List<V2NIMTeamMember> list) {
        if (f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onTeamMemberJoined, members is empty");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberJoined start");
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberJoined, members.size: " + list.size());
        Iterator<V2NIMTeamMember> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.log.c.b.a.c("V2NIMTeamNotificationCenter", "onTeamMemberJoined, member = " + it.next());
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberJoined end");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: t15
            @Override // java.lang.Runnable
            public final void run() {
                d.f(list);
            }
        });
    }

    public static void b(final List<V2NIMTeamMember> list) {
        if (f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onTeamMemberLeave, members is empty");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberLeave start");
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberLeave, members.size: " + list.size());
        Iterator<V2NIMTeamMember> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.log.c.b.a.c("V2NIMTeamNotificationCenter", "onTeamMemberLeave, member = " + it.next());
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberLeave end");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: v15
            @Override // java.lang.Runnable
            public final void run() {
                d.e(list);
            }
        });
    }

    public static void a(final String str, final List<V2NIMTeamMember> list) {
        if (f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onTeamMemberKicked, members is empty");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberKicked start");
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberKicked, operateAccountId: " + str + " members.size: " + list.size());
        Iterator<V2NIMTeamMember> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.log.c.b.a.c("V2NIMTeamNotificationCenter", "onTeamMemberKicked, member = " + it.next());
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onTeamMemberKicked end");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: p05
            @Override // java.lang.Runnable
            public final void run() {
                d.b(str, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(V2NIMTeamJoinActionInfo v2NIMTeamJoinActionInfo) {
        Iterator<V2NIMTeamListener> it = f17374a.iterator();
        while (it.hasNext()) {
            it.next().onReceiveTeamJoinActionInfo(v2NIMTeamJoinActionInfo);
        }
    }

    public static void a(final V2NIMTeamJoinActionInfo v2NIMTeamJoinActionInfo) {
        if (v2NIMTeamJoinActionInfo == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMTeamNotificationCenter", "onReceiveTeamJoinActionInfo, joinActionInfo is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMTeamNotificationCenter", "onReceiveTeamJoinActionInfo, joinActionInfo: " + v2NIMTeamJoinActionInfo);
        com.netease.nimlib.i.b.a(new Runnable() { // from class: z15
            @Override // java.lang.Runnable
            public final void run() {
                d.b(v2NIMTeamJoinActionInfo);
            }
        });
    }
}
