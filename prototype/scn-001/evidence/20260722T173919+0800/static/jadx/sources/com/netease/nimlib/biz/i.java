package com.netease.nimlib.biz;

import android.content.Context;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nimlib.app.AppForegroundWatcherCompat;
import com.netease.nimlib.biz.a.a;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.friend.FriendDBHelper;
import com.netease.nimlib.n.p;
import com.netease.nimlib.n.s;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.o;
import com.netease.nimlib.o.w;
import com.netease.nimlib.robot.RobotDBHelper;
import com.netease.nimlib.sdk.ModeCode;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.auth.constant.LoginSyncStatus;
import com.netease.nimlib.sdk.msg.model.CaptureDeviceInfoConfig;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.netease.nimlib.sdk.util.NIMUtil;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.auth.V2NIMReconnectDelayProvider;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginStatus;
import com.netease.nimlib.sdk.v2.auth.option.V2NIMLoginOption;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.t;
import com.netease.nimlib.session.u;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import com.netease.nimlib.user.UserDBHelper;
import com.netease.nimlib.v2.l.b.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class i implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i f14852b = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V2NIMReconnectDelayProvider f14853a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.i.l f14854c;
    private LoginInfo d;
    private com.netease.nimlib.i.l f;
    private com.netease.nimlib.o.j h;
    private AppForegroundWatcherCompat.a i;
    private AppForegroundWatcherCompat.a j;
    private com.netease.nimlib.biz.c.d q;
    private long e = 0;
    private volatile String g = null;
    private boolean k = true;
    private final com.netease.nimlib.ipc.b l = new com.netease.nimlib.ipc.b(com.netease.nimlib.c.b());
    private final com.netease.nimlib.biz.g.e m = new com.netease.nimlib.biz.g.e();
    private final com.netease.nimlib.m.d n = new com.netease.nimlib.m.d(this, new com.netease.nimlib.m.a(30, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, 10, 1800000));
    private final com.netease.nimlib.c.b.b o = new com.netease.nimlib.c.b.b("Response", com.netease.nimlib.c.b.b.f14874c, false);
    private final com.netease.nimlib.biz.c.h p = new com.netease.nimlib.biz.c.h() { // from class: com.netease.nimlib.biz.i.1
        @Override // com.netease.nimlib.biz.c.h
        public boolean a(com.netease.nimlib.biz.e.a aVar) {
            return i.this.m.a(aVar);
        }

        @Override // com.netease.nimlib.biz.c.h
        public boolean b(com.netease.nimlib.biz.e.a aVar) {
            return i.this.m.b(aVar);
        }
    };

    private void l() {
        try {
            if (l.y() == 0) {
                FriendDBHelper.clearAll();
                com.netease.nimlib.log.c.b.a.N("clear friend list dirty data");
            }
            if (l.z() == 0) {
                UserDBHelper.clearAll();
                com.netease.nimlib.log.c.b.a.N("clear relation dirty data");
            }
            if (l.v() == 0) {
                List<String> listQueryAllTeamId = TeamDBHelper.queryAllTeamId();
                Iterator<String> it = listQueryAllTeamId.iterator();
                while (it.hasNext()) {
                    l.a(it.next(), 0L);
                }
                TeamDBHelper.clearAllTeams();
                com.netease.nimlib.log.c.b.a.N("clear team info dirty data ， dirty size = " + listQueryAllTeamId.size());
            }
            if (l.i() == 0) {
                RobotDBHelper.clearAll();
                com.netease.nimlib.log.c.b.a.N("clear robot list dirty data");
            }
            if (l.w() == 0) {
                List<String> listQueryAllSuperTeamId = SuperTeamDBHelper.queryAllSuperTeamId();
                Iterator<String> it2 = listQueryAllSuperTeamId.iterator();
                while (it2.hasNext()) {
                    l.b(it2.next(), 0L);
                }
                SuperTeamDBHelper.clearAllSuperTeams();
                com.netease.nimlib.log.c.b.a.N("clear team info dirty data ， dirty size = " + listQueryAllSuperTeamId.size());
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.N("clear dirty data error, e=" + th.getMessage());
        }
    }

    private void m() {
        p();
        com.netease.nimlib.e.b((String) null);
    }

    private void n() {
        com.netease.nimlib.plugin.c.a().c(com.netease.nimlib.c.b());
        g.b().a();
        if (com.netease.nimlib.c.f().enableTeamMsgAck) {
            com.netease.nimlib.team.g.c().a();
            com.netease.nimlib.team.i.b().a();
            com.netease.nimlib.team.j.b().a();
        }
        com.netease.nimlib.v2.conversation.cache.a.a().l();
        com.netease.nimlib.net.a.b.a.a().c();
        f();
        e();
    }

    private synchronized void o() {
        c(com.netease.nimlib.e.b());
    }

    private void p() {
        com.netease.nimlib.database.f.a().e();
    }

    private void q() {
        com.netease.nimlib.e.i();
        com.netease.nimlib.session.e.b().a();
        u.c().a();
        com.netease.nimlib.friend.c.b();
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.v2.conversation.cache.a.a().k();
        }
        t.c().a();
        com.netease.nimlib.i.c.a();
    }

    private void r() {
        this.k = l.g();
    }

    private void s() {
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.v2.h.a((com.netease.nimlib.v2.a<Boolean>) new com.netease.nimlib.v2.a() { // from class: o75
                @Override // com.netease.nimlib.v2.a
                public final void onCallback(Object obj) {
                    i.a((Boolean) obj);
                }
            });
        }
        com.netease.nimlib.i.c.a(LoginSyncStatus.BEGIN_SYNC);
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.netease.nimlib.log.b.I("syncDataV1 before get Data");
        com.netease.nimlib.ipc.a.f fVarP = l.P();
        com.netease.nimlib.log.b.I("syncDataV1 after get Data,cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        cVar.a(a.EnumC0540a.UNREAD_MESSAGE.a(), fVarP.e());
        cVar.a(a.EnumC0540a.YSF_UNREAD_MSG.a(), 0);
        cVar.a(a.EnumC0540a.TINFO.a(), fVarP.f());
        cVar.a(a.EnumC0540a.DND_PUSH.a(), fVarP.g());
        cVar.a(a.EnumC0540a.AVCHAT.a(), fVarP.h());
        cVar.a(a.EnumC0540a.ROAMING_MSG.a(), fVarP.i());
        cVar.a(a.EnumC0540a.BLACK_AND_MUTE.a(), fVarP.j());
        cVar.a(a.EnumC0540a.FREIND_LIST.a(), fVarP.k());
        cVar.a(a.EnumC0540a.MY_INFO.a(), fVarP.d());
        cVar.a(a.EnumC0540a.FRIEND_INFO.a(), fVarP.l());
        cVar.a(a.EnumC0540a.MSG_READ.a(), fVarP.m());
        cVar.a(a.EnumC0540a.DONNOP_PUSH.a(), fVarP.o());
        cVar.a(a.EnumC0540a.MY_TLIST.a(), fVarP.n());
        cVar.a(a.EnumC0540a.ROAM_DELETE_MSG.a(), fVarP.p());
        if (com.netease.nimlib.c.f().sessionReadAck) {
            long jQ = fVarP.q();
            cVar.a(a.EnumC0540a.SESSION_ACK_LIST.a(), jQ);
            com.netease.nimlib.log.b.y("sync session ack list, syncTimeTag=" + jQ);
        }
        cVar.a(a.EnumC0540a.ROBOT_LIST.a(), fVarP.r());
        cVar.a(a.EnumC0540a.BROADCAST_MSG.a(), fVarP.s());
        cVar.a(a.EnumC0540a.SIGNALLING_MSG.a(), fVarP.t());
        cVar.a(a.EnumC0540a.SUPER_TINFO.a(), fVarP.u());
        cVar.a(a.EnumC0540a.MY_SUPER_TLIST.a(), fVarP.v());
        if (com.netease.nimlib.c.f().sessionReadAck) {
            long jY = fVarP.y();
            com.netease.nimlib.log.b.y("sync super team session ack list, syncTimeTag=" + jY);
            cVar.a(a.EnumC0540a.SUPERTEAM_SESSION_ACK_LIST.a(), jY);
        }
        cVar.a(a.EnumC0540a.MSG_DELETE_SELF.a(), fVarP.z());
        if (com.netease.nimlib.c.f().notifyStickTopSession) {
            cVar.a(a.EnumC0540a.STICK_TOP_SESSION.a(), fVarP.A());
        }
        cVar.a(a.EnumC0540a.SESSION_HISTORY_MSGS_DELETE.a(), fVarP.B());
        cVar.a(a.EnumC0540a.SUPER_ROAMING_MSG.a(), fVarP.w());
        cVar.a(a.EnumC0540a.ROAM_SUPERTEAM_DELETE_MSG.a(), fVarP.x());
        com.netease.nimlib.log.b.I("syncDataV1 before send request,cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        p.a();
        com.netease.nimlib.log.c.b.a.O("request sync time tags : " + fVarP);
        com.netease.nimlib.push.a.b.g gVar = new com.netease.nimlib.push.a.b.g();
        gVar.a(cVar);
        a(false, new com.netease.nimlib.biz.g.b(gVar));
        com.netease.nimlib.log.c.b.a.O("SDK send login v1 sync data request");
    }

    private void t() {
        com.netease.nimlib.log.b.I("syncDataV2 before get Data");
        com.netease.nimlib.v2.h.a();
        com.netease.nimlib.log.b.I("syncDataV2 after get Data");
    }

    public com.netease.nimlib.c.b.b c() {
        return this.o;
    }

    public String d() {
        return this.g;
    }

    public void e() {
        this.m.a();
        this.o.a();
        this.q = new com.netease.nimlib.biz.c.d(this.o, this.p);
        o();
        com.netease.nimlib.o.j jVar = new com.netease.nimlib.o.j(PushUIConfig.dismissTime, 0);
        this.h = jVar;
        jVar.a();
        r();
        e(true);
    }

    public void f() {
        try {
            com.netease.nimlib.log.c.b.a.N("shutdown");
        } catch (Throwable unused) {
            Log.i("ui", "shutdown");
        }
        com.netease.nimlib.e.b((LoginInfo) null);
        com.netease.nimlib.e.b((String) null);
        com.netease.nimlib.session.d.a().b();
        this.o.b();
        this.m.b();
        p();
        d(false);
        e(false);
        com.netease.nimlib.log.c.b.a.b();
    }

    public boolean g() {
        return this.f14854c != null;
    }

    public void h() {
        this.l.a(-163, (Parcelable) null);
    }

    public void i() {
        com.netease.nimlib.o.j jVar = this.h;
        if (jVar == null || !jVar.b()) {
            return;
        }
        this.l.c();
        this.h.a();
    }

    public com.netease.nimlib.ipc.b j() {
        return this.l;
    }

    public void k() {
        n();
    }

    /* JADX INFO: renamed from: com.netease.nimlib.biz.i$2, reason: invalid class name */
    class AnonymousClass2 implements AppForegroundWatcherCompat.a {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c() {
            try {
                com.netease.nimlib.log.c.b.a.N("current unread: " + MsgDBHelper.queryUnreadMsgCount() + " comes from " + com.netease.nimlib.o.f.a(MsgDBHelper.queryAllUnreadRecentContact(), ", ", "{", "}", new f.b() { // from class: com.netease.nimlib.biz.n
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return i.AnonymousClass2.a((RecentContact) obj);
                    }
                }));
            } catch (Throwable th) {
                com.netease.nimlib.log.b.a("log unread when in background error", th);
            }
        }

        @Override // com.netease.nimlib.app.AppForegroundWatcherCompat.a
        public void a() {
            i.this.f(false);
            com.netease.nimlib.log.c.b.a.b();
        }

        @Override // com.netease.nimlib.app.AppForegroundWatcherCompat.a
        public void b() {
            i.this.f(true);
            com.netease.nimlib.log.c.b.a.b();
            com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: com.netease.nimlib.biz.m
                @Override // java.lang.Runnable
                public final void run() {
                    i.AnonymousClass2.c();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String a(RecentContact recentContact) {
            return recentContact == null ? "" : String.format("%s-%s: %s", recentContact.getSessionType(), recentContact.getContactId(), Integer.valueOf(recentContact.getUnreadCount()));
        }
    }

    private void d(boolean z) {
        if (!z) {
            AppForegroundWatcherCompat.b(this.i);
            return;
        }
        if (this.i == null) {
            this.i = new AnonymousClass2();
        }
        AppForegroundWatcherCompat.a(this.i);
    }

    private void g(boolean z) {
        if (z) {
            t();
        } else {
            s();
        }
    }

    public com.netease.nimlib.m.d b() {
        return this.n;
    }

    public com.netease.nimlib.biz.d.a c(com.netease.nimlib.biz.e.a aVar) {
        return this.m.c(aVar);
    }

    public static i a() {
        return f14852b;
    }

    private synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !com.netease.nimlib.database.f.a().b()) {
            synchronized (com.netease.nimlib.database.f.a()) {
                com.netease.nimlib.log.c.b.a.N(String.format("before open database. %s %s", com.netease.nimlib.database.f.a(), NIMUtil.getProcessName(com.netease.nimlib.c.b())));
                boolean zA = com.netease.nimlib.database.f.a().a(com.netease.nimlib.c.b(), str);
                com.netease.nimlib.log.c.b.a.N(String.format("after open database, opened %s. %s %s", Boolean.valueOf(zA), com.netease.nimlib.database.f.a(), NIMUtil.getProcessName(com.netease.nimlib.c.b())));
                if (zA) {
                    q();
                }
            }
        }
    }

    public void b(boolean z) {
        com.netease.nimlib.log.c.b.a.d("UICore", "setNetworkConnectedChanged isConnected=" + z);
        this.l.b(Boolean.valueOf(z));
    }

    public void a(String str) {
        this.g = str;
    }

    public void a(boolean z) {
        com.netease.nimlib.log.c.b.a.d("UICore", "setABRealReachability isOpen=" + z);
        this.l.a(Boolean.valueOf(z));
    }

    public boolean b(com.netease.nimlib.biz.e.a aVar) {
        return this.m.b(aVar);
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(com.netease.nimlib.e.b()) && !com.netease.nimlib.e.b().equals(str)) {
            com.netease.nimlib.log.c.b.a.N("open local cache failed : account is different from manual login account");
            return false;
        }
        String strP = com.netease.nimlib.e.p();
        if (!TextUtils.isEmpty(strP) && !strP.equals(str)) {
            m();
        }
        c(str);
        boolean zB = com.netease.nimlib.database.f.a().b();
        StringBuilder sb = new StringBuilder();
        sb.append("open local cache ");
        sb.append(zB ? com.taobao.agoo.a.a.b.JSON_SUCCESS : "failed");
        com.netease.nimlib.log.c.b.a.N(sb.toString());
        if (zB) {
            com.netease.nimlib.e.b(str);
            com.netease.nimlib.e.b(new LoginInfo(str, null));
        }
        return zB;
    }

    public synchronized void a(com.netease.nimlib.i.l lVar, LoginInfo loginInfo) {
        a(lVar, loginInfo, new V2NIMLoginOption());
    }

    private void e(boolean z) {
        if (z) {
            if (this.j == null) {
                this.j = new AppForegroundWatcherCompat.a() { // from class: com.netease.nimlib.biz.i.3
                    @Override // com.netease.nimlib.app.AppForegroundWatcherCompat.a
                    public void a() {
                        com.netease.nimlib.network.h.a().a(true);
                        i.this.l.a(new com.netease.nimlib.ipc.a.a(true));
                    }

                    @Override // com.netease.nimlib.app.AppForegroundWatcherCompat.a
                    public void b() {
                        com.netease.nimlib.network.h.a().a(false);
                        i.this.l.a(new com.netease.nimlib.ipc.a.a(false));
                    }
                };
            }
            AppForegroundWatcherCompat.a(this.j);
            return;
        }
        AppForegroundWatcherCompat.b(this.j);
    }

    public synchronized void a(com.netease.nimlib.i.l lVar, LoginInfo loginInfo, V2NIMLoginOption v2NIMLoginOption) {
        if (com.netease.nimlib.c.n()) {
            if (loginInfo == null || TextUtils.isEmpty(loginInfo.getAccount())) {
                throw new IllegalArgumentException("LoginInfo is invalid!");
            }
        } else if (loginInfo == null || !loginInfo.valid() || !a(loginInfo)) {
            throw new IllegalArgumentException("LoginInfo is invalid!");
        }
        if (com.netease.nimlib.c.f().rollbackSQLCipher) {
            com.netease.nimlib.database.encrypt.c.a(loginInfo);
        } else {
            com.netease.nimlib.database.encrypt.d.a(loginInfo);
        }
        if (com.netease.nimlib.l.c() == StatusCode.DATA_UPGRADE) {
            com.netease.nimlib.l.a(StatusCode.UNLOGIN);
        }
        String appKey = loginInfo.getAppKey();
        String strD = com.netease.nimlib.c.d();
        String strP = com.netease.nimlib.e.p();
        if (!TextUtils.isEmpty(strP)) {
            if (!strP.equals(loginInfo.getAccount())) {
                m();
            } else if (!TextUtils.isEmpty(appKey) && !appKey.equals(strD)) {
                m();
            }
        }
        String strB = com.netease.nimlib.e.b();
        String account = loginInfo.getAccount();
        s.a().a(account);
        if (!TextUtils.isEmpty(strB)) {
            if (strB != null && !strB.equals(account)) {
                com.netease.nimlib.l.a(StatusCode.UNLOGIN);
                com.netease.nimlib.l.a((ArrayList<f>) null);
                n();
            } else if (!TextUtils.isEmpty(appKey) && !appKey.equals(strD)) {
                com.netease.nimlib.l.a(StatusCode.UNLOGIN);
                com.netease.nimlib.l.a((ArrayList<f>) null);
                n();
            }
        }
        if (com.netease.nimlib.database.f.a().b() && (!TextUtils.equals(account, com.netease.nimlib.database.f.a().h()) || (!TextUtils.isEmpty(appKey) && !appKey.equals(strD)))) {
            p();
        }
        com.netease.nimlib.e.b(loginInfo);
        s.a().a(strD, com.netease.nimlib.c.d());
        com.netease.nimlib.a.a(com.netease.nimlib.c.b(), com.netease.nimlib.c.d());
        if (!TextUtils.isEmpty(appKey) && !appKey.equals(strD)) {
            try {
                com.netease.nimlib.apm.a.a("app_key", appKey);
                com.netease.nimlib.log.b.H("login change appkey ,appkey = " + appKey);
            } catch (Exception unused) {
            }
        }
        com.netease.nimlib.log.c.b.a.N("user manual login, account=" + loginInfo.getAccount() + ", customClientType=" + loginInfo.getCustomClientType());
        if (!com.netease.nimlib.c.n()) {
            a((String) null);
        }
        this.f14854c = lVar;
        this.d = loginInfo;
        this.e = SystemClock.elapsedRealtime();
        this.f = null;
        a.a(com.netease.nimlib.c.b());
        com.netease.nimlib.session.a.d.a().b();
        if (com.netease.nimlib.c.n()) {
            this.l.a(new com.netease.nimlib.v2.a.e(loginInfo.getAccount(), loginInfo.getToken(), v2NIMLoginOption));
        } else {
            this.l.a(loginInfo);
        }
    }

    public static com.netease.nimlib.biz.d.m.e c(boolean z) {
        if (com.netease.nimlib.c.n()) {
            return new x(z);
        }
        return new com.netease.nimlib.biz.d.m.e(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(final boolean z) {
        if (this.k ^ z) {
            this.k = z;
            com.netease.nimlib.log.c.b.a.d("UICore", "updateAPPStatus isBackground " + z);
            a(new com.netease.nimlib.biz.g.c(c(z)) { // from class: com.netease.nimlib.biz.i.4
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar) {
                    if (aVar.n()) {
                        l.c(z);
                    }
                }
            });
        }
    }

    public boolean a(LoginInfo loginInfo) {
        if (loginInfo == null) {
            return false;
        }
        String token = loginInfo.getToken();
        String loginExt = loginInfo.getLoginExt();
        int authType = loginInfo.getAuthType();
        if (authType == 0) {
            return w.b((CharSequence) token);
        }
        if (authType == 1) {
            return (com.netease.nimlib.c.f().authProvider == null && token == null) ? false : true;
        }
        if (authType != 2) {
            return false;
        }
        return (com.netease.nimlib.c.f().authProvider == null && token == null && com.netease.nimlib.c.f().loginExtProvider == null && loginExt == null) ? false : true;
    }

    public void a(com.netease.nimlib.i.l lVar) {
        a((String) null);
        if (this.f14854c != null && com.netease.nimlib.c.n()) {
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_CANCELLED;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription(), true);
            com.netease.nimlib.i.c.a(new com.netease.nimlib.v2.f.a(v2NIMErrorCode.getCode()));
        }
        this.f14854c = null;
        this.f = lVar;
        this.l.a();
        List<com.netease.nimlib.biz.g.d> listE = this.m.e();
        if (listE != null && !listE.isEmpty()) {
            com.netease.nimlib.log.c.b.a.N("logout,pending task size = " + listE.size());
            for (com.netease.nimlib.biz.g.d dVar : listE) {
                com.netease.nimlib.biz.d.a aVarB = dVar.b();
                if (aVarB != null) {
                    com.netease.nimlib.n.e.a(aVarB.i(), com.netease.nimlib.v2.f.b(aVarB.i()), com.netease.nimlib.n.b.b.kSendAwaitablePacket, com.netease.nimlib.n.b.e.CLOSE);
                    dVar.a(com.netease.nimlib.v2.f.d(aVarB.i()), false);
                }
            }
        }
        com.netease.nimlib.l.a(ModeCode.INIT);
        com.netease.nimlib.l.a(StatusCode.UNLOGIN);
        com.netease.nimlib.l.a((ArrayList<f>) null);
        com.netease.nimlib.session.a.d.a().c();
        n();
        com.netease.nimlib.i.c.a(StatusCode.LOGOUT);
        com.netease.nimlib.biz.b.b.a().d();
    }

    public void a(CaptureDeviceInfoConfig captureDeviceInfoConfig) {
        this.l.a(21, captureDeviceInfoConfig);
    }

    public synchronized void a(int i) {
        a(i, "", false);
    }

    public synchronized void a(int i, boolean z) {
        a(i, "", z);
    }

    public synchronized void a(int i, String str, boolean z) {
        com.netease.nimlib.log.c.b.a.d("UICore", String.format("onLoginDone %s %s %s %s", Integer.valueOf(i), this.f14854c, this.d, com.netease.nimlib.e.a()));
        if (com.netease.nimlib.c.n() || i != 417) {
            com.netease.nimlib.i.l lVar = this.f14854c;
            if (lVar != null) {
                if (this.d == null || (com.netease.nimlib.e.a() != null && !this.d.equals(com.netease.nimlib.e.a()))) {
                    com.netease.nimlib.log.c.b.a.f("UICore", String.format("SDKCache.getAuthInfo() == %s && loginInfo == %s", com.netease.nimlib.e.a(), this.d));
                    i = com.netease.nimlib.v2.f.a((byte) 26);
                }
                lVar.a(i, str);
            } else {
                lVar = null;
            }
            if (i == 200) {
                o();
                com.netease.nimlib.log.c.b.a.N("notify LoginSyncDataStatus: BEGIN_SYNC");
                l();
                g(com.netease.nimlib.c.n());
                com.netease.nimlib.plugin.c.a().a(com.netease.nimlib.c.b(), lVar == null, z);
            }
            if (lVar != null) {
                if (i == 200) {
                    if (com.netease.nimlib.c.n()) {
                        lVar.a((Object) null);
                    } else {
                        lVar.a(this.d);
                    }
                } else {
                    n();
                }
                s.a().a(i);
                lVar.o();
                this.f14854c = null;
                this.d = null;
                if (com.netease.nimlib.v2.f.a(i, com.netease.nimlib.c.n())) {
                    o.a().b();
                }
            } else {
                s.a().a(i);
            }
        }
    }

    public synchronized void a(int i, String str) {
        com.netease.nimlib.log.c.b.a.d("UICore", String.format("onLogoutDone: %s %s", Integer.valueOf(i), str));
        com.netease.nimlib.i.l lVar = this.f;
        if (lVar != null) {
            lVar.a(i, str);
            lVar.o();
            this.f = null;
        }
    }

    public boolean a(com.netease.nimlib.biz.d.a aVar) {
        return a(aVar, com.netease.nimlib.biz.g.a.f14839a);
    }

    public boolean a(com.netease.nimlib.biz.d.a aVar, com.netease.nimlib.biz.g.a aVar2) {
        return a(new com.netease.nimlib.biz.g.c(aVar, aVar2));
    }

    @Override // com.netease.nimlib.biz.j
    public boolean a(com.netease.nimlib.biz.g.d dVar) {
        boolean zA;
        Context contextB;
        if (dVar == null) {
            return false;
        }
        com.netease.nimlib.biz.d.a aVarB = dVar.b();
        aVarB.i().a(h.a(false));
        com.netease.nimlib.n.e.a(aVarB);
        com.netease.nimlib.n.g.a().a(aVarB);
        boolean zD = com.netease.nimlib.l.d();
        com.netease.nimlib.log.c.b.a.O("add send task: " + aVarB);
        if (dVar.e() > 0) {
            zA = this.m.a(dVar);
            com.netease.nimlib.log.c.b.a.O("pend task: " + aVarB);
        } else {
            zA = zD;
        }
        if (zD) {
            try {
                if (g.b().a(aVarB)) {
                    this.l.a(new com.netease.nimlib.ipc.a.d(aVarB));
                }
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.d("UICore", "send request exception " + e, e);
                dVar.a(com.netease.nimlib.v2.f.a(com.netease.nimlib.v2.f.a(aVarB.i())));
            }
        }
        if (!zA) {
            com.netease.nimlib.log.c.b.a.O("pend task failed");
            dVar.a(com.netease.nimlib.v2.f.c(aVarB.i()));
        } else if (!zD && (contextB = com.netease.nimlib.c.b()) != null && !com.netease.nimlib.o.p.c(contextB)) {
            com.netease.nimlib.log.c.b.a.O("send task failed,because network is not connected");
            dVar.a(com.netease.nimlib.v2.f.b(aVarB.i()));
            return false;
        }
        return zA;
    }

    public boolean a(com.netease.nimlib.biz.g.b bVar) {
        return a(true, bVar);
    }

    public boolean a(boolean z, com.netease.nimlib.biz.g.b bVar) {
        Context contextB;
        if (bVar == null) {
            return false;
        }
        com.netease.nimlib.biz.d.a aVarB = bVar.b();
        aVarB.i().a(h.a(false));
        com.netease.nimlib.n.e.a(aVarB);
        com.netease.nimlib.n.g.a().a(aVarB);
        boolean z2 = true;
        if (z && !com.netease.nimlib.l.d()) {
            z2 = false;
        }
        com.netease.nimlib.log.c.b.a.O("add send task: " + aVarB);
        boolean zA = this.m.a(bVar);
        if (z2) {
            try {
                if (g.b().a(aVarB)) {
                    this.l.a(new com.netease.nimlib.ipc.a.d(aVarB));
                }
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.d("UICore", "send request exception " + e, e);
                bVar.a(com.netease.nimlib.v2.f.a(com.netease.nimlib.v2.f.a(aVarB.i())));
            }
        }
        if (!zA) {
            com.netease.nimlib.log.c.b.a.O("pend task failed");
            bVar.a(com.netease.nimlib.v2.f.c(aVarB.i()));
        } else if (!z2 && (contextB = com.netease.nimlib.c.b()) != null && !com.netease.nimlib.o.p.c(contextB)) {
            com.netease.nimlib.log.c.b.a.O("send task failed,because network is not connected");
            bVar.a(com.netease.nimlib.v2.f.b(aVarB.i()));
            return false;
        }
        return zA;
    }

    public boolean a(com.netease.nimlib.biz.e.a aVar) {
        return this.m.a(aVar);
    }

    public void a(a.C0543a c0543a) {
        a(c0543a, true);
    }

    public void a(a.C0543a c0543a, boolean z) {
        this.q.a(c0543a);
        if (z) {
            this.l.b();
        }
    }

    public void a(com.netease.nimlib.ipc.a.d dVar) {
        a.C0543a c0543a = new a.C0543a();
        com.netease.nimlib.push.packet.a aVarB = dVar.b();
        c0543a.f14604a = aVarB;
        if (aVarB != null) {
            aVarB.a(dVar.f());
        }
        if (dVar.c() != null) {
            c0543a.f14605b = new com.netease.nimlib.push.packet.c.f(dVar.c());
        }
        c0543a.f14606c = dVar.e();
        g.b().a(c0543a);
        this.q.a(c0543a);
    }

    public void a(com.netease.nimlib.ipc.a.e eVar) {
        List<com.netease.nimlib.biz.g.d> listE;
        com.netease.nimlib.l.a(eVar.f15221c);
        com.netease.nimlib.l.b(eVar.d);
        StatusCode status = eVar.f15219a.getStatus();
        if (TextUtils.isEmpty(com.netease.nimlib.e.p()) && status != StatusCode.NEED_CHANGE_LBS && status != StatusCode.NEED_RECONNECT) {
            com.netease.nimlib.e.b(eVar.f15220b);
        }
        status.setDesc(eVar.f15219a.getDesc());
        StatusCode statusCodeC = com.netease.nimlib.l.c();
        if (status == statusCodeC) {
            com.netease.nimlib.log.c.b.a.N("status not change，status =" + status);
            return;
        }
        if (statusCodeC == StatusCode.DATA_UPGRADE) {
            com.netease.nimlib.log.c.b.a.N("return because old == StatusCode.DATA_UPGRADE");
            return;
        }
        if ((status == StatusCode.CONNECTING || status == StatusCode.LOGINING) && statusCodeC == StatusCode.LOGINED) {
            return;
        }
        com.netease.nimlib.log.c.b.a.N("set status from " + statusCodeC + " to " + status);
        if (p.a(status)) {
            com.netease.nimlib.e.d(false);
        }
        com.netease.nimlib.l.a(status);
        com.netease.nimlib.apm.b.a().b();
        if (status != StatusCode.KICKOUT && status != StatusCode.KICK_BY_OTHER_CLIENT) {
            if ((status == StatusCode.UNLOGIN || status == StatusCode.NET_BROKEN) && (listE = this.m.e()) != null && !listE.isEmpty()) {
                com.netease.nimlib.log.c.b.a.N("connect broken,pending task size = " + listE.size());
                for (com.netease.nimlib.biz.g.d dVar : listE) {
                    com.netease.nimlib.biz.d.a aVarB = dVar.b();
                    if (aVarB != null) {
                        com.netease.nimlib.n.e.a(aVarB.i(), com.netease.nimlib.v2.f.b(aVarB.i()), com.netease.nimlib.n.b.b.kSendAwaitablePacket, com.netease.nimlib.n.b.e.BROKEN);
                    }
                    dVar.a(TTAdConstant.INTERACTION_TYPE_CODE, false);
                }
            }
        } else {
            a((String) null);
            List<com.netease.nimlib.biz.g.d> listE2 = this.m.e();
            if (listE2 != null && !listE2.isEmpty()) {
                com.netease.nimlib.log.c.b.a.N("kick out,pending task size = " + listE2.size());
                for (com.netease.nimlib.biz.g.d dVar2 : listE2) {
                    com.netease.nimlib.biz.d.a aVarB2 = dVar2.b();
                    if (aVarB2 != null) {
                        com.netease.nimlib.n.e.a(aVarB2.i(), com.netease.nimlib.v2.f.b(aVarB2.i()), com.netease.nimlib.n.b.b.kSendAwaitablePacket, com.netease.nimlib.n.b.e.KICKED);
                    }
                    dVar2.a(TTAdConstant.INTERACTION_TYPE_CODE, false);
                }
            }
        }
        StatusCode statusCode = StatusCode.LOGINED;
        if (statusCodeC == statusCode) {
            this.m.c();
        } else if (status == statusCode) {
            this.m.d();
            o();
            com.netease.nimlib.search.b.g().b();
            d(true);
            f(AppForegroundWatcherCompat.isBackground());
            com.netease.nimlib.l.a(ModeCode.IM);
        }
        if (status.wontAutoLogin()) {
            n();
        } else if (status != StatusCode.NEED_RECONNECT && status != StatusCode.NEED_CHANGE_LBS && this.f14854c != null && !statusCodeC.shouldReLogin() && status.shouldReLogin()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.e;
            com.netease.nimlib.log.c.b.a.d("UICore", "login failed, cost time = " + jElapsedRealtime);
            if (jElapsedRealtime >= com.netease.nimlib.c.h().b()) {
                a(TTAdConstant.INTERACTION_TYPE_CODE);
            } else {
                a(TTAdConstant.VIDEO_COVER_URL_CODE);
            }
        }
        if (status.shouldReLogin() && com.netease.nimlib.c.f().enableTeamMsgAck) {
            com.netease.nimlib.team.g.c().b();
        }
        com.netease.nimlib.i.c.a(status);
    }

    public void a(ArrayList<f> arrayList) {
        com.netease.nimlib.l.a(arrayList);
        com.netease.nimlib.i.c.a(arrayList);
    }

    public void a(com.netease.nimlib.v2.h.a aVar) {
        com.netease.nimlib.log.c.b.a.N("onLoginStateV2 data:" + aVar);
        if (com.netease.nimlib.v2.c.e().g() == aVar.a().a() && com.netease.nimlib.v2.c.e().h() == aVar.a().b()) {
            return;
        }
        com.netease.nimlib.apm.b.a().b();
        if (com.netease.nimlib.v2.c.e().g() != aVar.a().a()) {
            com.netease.nimlib.log.c.b.a.N("onLoginStateV2 LoginStatus from " + com.netease.nimlib.v2.c.e().g() + " to " + aVar.a().a());
            if (aVar.a().a() == V2NIMLoginStatus.V2NIM_LOGIN_STATUS_LOGINED) {
                this.m.d();
                o();
                com.netease.nimlib.search.b.g().b();
                d(true);
                f(AppForegroundWatcherCompat.isBackground());
                com.netease.nimlib.l.a(ModeCode.IM);
            } else if (aVar.a().a() == V2NIMLoginStatus.V2NIM_LOGIN_STATUS_LOGOUT && aVar.b() && com.netease.nimlib.c.f().enableTeamMsgAck) {
                com.netease.nimlib.team.g.c().b();
            }
            com.netease.nimlib.i.c.a(aVar.a().a());
        }
        if (com.netease.nimlib.v2.c.e().h() != aVar.a().b()) {
            com.netease.nimlib.log.c.b.a.N("onLoginStateV2 ConnectStatus from " + com.netease.nimlib.v2.c.e().h() + " to " + aVar.a().b());
            com.netease.nimlib.i.c.a(aVar.a().b());
        }
        com.netease.nimlib.v2.c.e().a(aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Boolean bool) {
        if (Boolean.FALSE.equals(bool)) {
            return;
        }
        if (com.netease.nimlib.e.m()) {
            com.netease.nimlib.log.c.b.a.d("UICore", "conversation sync end, but 5-1 is syncing, ignore");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("UICore", "conversation sync end, and 5-1 sync end, complete data");
        com.netease.nimlib.v2.conversation.cache.a.a().e();
        com.netease.nimlib.v2.conversation.cache.a.a().f();
        com.netease.nimlib.v2.conversation.cache.a.a().g();
    }
}
