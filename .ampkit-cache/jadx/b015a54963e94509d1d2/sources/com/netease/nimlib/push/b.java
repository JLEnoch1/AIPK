package com.netease.nimlib.push;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nim.highavailable.NativeHighAvailableGetLbsResponseCallback;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.n.l;
import com.netease.nimlib.o.o;
import com.netease.nimlib.o.p;
import com.netease.nimlib.o.v;
import com.netease.nimlib.o.y;
import com.netease.nimlib.plugin.interact.IMixPushInteract;
import com.netease.nimlib.push.b;
import com.netease.nimlib.push.b.c;
import com.netease.nimlib.push.net.d;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.util.NIMUtil;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b implements c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f15926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f15927c;
    private com.netease.nimlib.push.net.d d;
    private com.netease.nimlib.network.d e;
    private com.netease.nimlib.push.b.c f;
    private com.netease.nimlib.push.a.b.c h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<StatusCode> f15925a = new AtomicReference<>(StatusCode.UNLOGIN);
    private boolean g = true;
    private volatile String i = null;

    @NonNull
    private final a j = new a() { // from class: com.netease.nimlib.push.b.3
        @Override // java.lang.Runnable
        public void run() {
            com.netease.nimlib.net.trace.a.c().a();
            com.netease.nimlib.push.a.b.c cVar = b.this.h;
            if (b.this.f15925a.get() != StatusCode.LOGINING || cVar == null) {
                return;
            }
            com.netease.nimlib.log.c.b.a.O("login request 30s timeout");
            l.a().c();
            h.k().a(a.C0543a.a(cVar.i(), TTAdConstant.INTERACTION_TYPE_CODE));
            if (b.this.d != null) {
                b.this.d.c();
            }
        }
    };

    /* JADX INFO: renamed from: com.netease.nimlib.push.b$1, reason: invalid class name */
    class AnonymousClass1 implements NativeHighAvailableGetLbsResponseCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f15928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LoginInfo f15929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.netease.nimlib.push.a.c.d f15930c;
        final /* synthetic */ String d;

        AnonymousClass1(boolean z, LoginInfo loginInfo, com.netease.nimlib.push.a.c.d dVar, String str) {
            this.f15928a = z;
            this.f15929b = loginInfo;
            this.f15930c = dVar;
            this.d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(LoginInfo loginInfo, int i, com.netease.nimlib.push.a.c.d dVar) {
            try {
                b.this.a(loginInfo, false, true);
            } catch (Throwable th) {
                com.netease.nimlib.log.b.b(String.format("retry manual login with %s error", Integer.valueOf(i)), th);
                b.this.c(dVar);
            }
        }

        @Override // com.netease.nim.highavailable.NativeHighAvailableGetLbsResponseCallback
        public void onGetLbsResponse(final int i, String str) {
            LoginInfo loginInfo;
            if (com.netease.nimlib.d.b()) {
                com.netease.nimlib.d.a(false);
                if (!this.f15928a && (loginInfo = this.f15929b) != null && loginInfo.valid() && !com.netease.nimlib.d.c(399, com.netease.nimlib.c.d(), this.f15929b.getAccount())) {
                    Handler handlerA = com.netease.nimlib.c.b.a.a(b.this.f15926b);
                    final LoginInfo loginInfo2 = this.f15929b;
                    final com.netease.nimlib.push.a.c.d dVar = this.f15930c;
                    handlerA.post(new Runnable() { // from class: com.netease.nimlib.push.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15969a.a(loginInfo2, i, dVar);
                        }
                    });
                } else if (!this.f15928a) {
                    b.this.c(this.f15930c);
                }
                LoginInfo loginInfo3 = this.f15929b;
                if (loginInfo3 == null || !loginInfo3.valid()) {
                    com.netease.nimlib.log.c.b.a.O(String.format("cancel recording met %s, login info is not valid", (short) 398));
                } else {
                    com.netease.nimlib.d.a(399, this.d, this.f15929b);
                }
            }
        }
    }

    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f15933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f15934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f15935c;

        public a() {
            int iA = com.netease.nimlib.c.h().a();
            this.f15934b = iA;
            this.f15935c = iA / 2;
            this.f15933a = y.a();
        }

        public void a() {
            this.f15933a = y.a();
        }

        public int b() {
            return this.f15934b;
        }
    }

    b() {
    }

    private void g() {
        try {
            if (this.h != null) {
                com.netease.nimlib.log.c.b.a.O("login is close");
                com.netease.nimlib.push.a.b.c cVar = this.h;
                this.h = null;
                m().removeCallbacks(this.j);
                l lVarA = l.a();
                com.netease.nimlib.n.b.e eVar = com.netease.nimlib.n.b.e.CLOSE;
                lVarA.a(TTAdConstant.VIDEO_COVER_URL_CODE, eVar);
                h.k().a(a.C0543a.a(cVar.i(), TTAdConstant.INTERACTION_TYPE_CODE));
                com.netease.nimlib.n.e.a(cVar.i(), TTAdConstant.VIDEO_COVER_URL_CODE, com.netease.nimlib.n.b.b.kSendAwaitablePacket, eVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("AuthManager", "logoutCloseLogin error", th);
        }
    }

    private void h() {
        if (l()) {
            i();
        }
    }

    private void i() {
        a(StatusCode.LOGINING);
        l.a().b();
        this.h = new com.netease.nimlib.push.a.b.c();
        com.netease.nimlib.push.packet.b.c cVarA = a(this.f15926b, this.g, com.netease.nimlib.d.e());
        if (cVarA == null) {
            com.netease.nimlib.push.a.c.d dVar = new com.netease.nimlib.push.a.c.d();
            com.netease.nimlib.push.packet.a aVarI = this.h.i();
            aVarI.a(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND);
            dVar.a(aVarI);
            dVar.a(this.h.k());
            h.k().a((com.netease.nimlib.push.a.c.b) dVar);
            return;
        }
        this.h.a(cVarA);
        h.k().a(this.h);
        m().removeCallbacks(this.j);
        this.j.a();
        m().postDelayed(this.j, r1.b());
    }

    private synchronized boolean j() {
        if (!l()) {
            com.netease.nimlib.log.c.b.a.O("cancel connect, as auth info is invalid!");
            return false;
        }
        com.netease.nimlib.push.net.d dVar = this.d;
        if (dVar == null) {
            com.netease.nimlib.log.c.b.a.O("auth connect, linkClient===null!!");
            return false;
        }
        dVar.c();
        a(StatusCode.CONNECTING, false);
        com.netease.nimlib.push.b.c cVar = this.f;
        if (cVar != null) {
            cVar.b(this.f15926b);
        }
        com.netease.nimlib.push.net.lbs.c.a().a(new com.netease.nimlib.c.a<com.netease.nimlib.push.net.lbs.b>() { // from class: com.netease.nimlib.push.b.2
            @Override // com.netease.nimlib.c.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onCallback(com.netease.nimlib.push.net.lbs.b bVar) {
                StringBuilder sb = new StringBuilder();
                sb.append("connect server ");
                sb.append(bVar);
                sb.append(", rel=");
                sb.append(!com.netease.nimlib.d.e.a());
                com.netease.nimlib.log.c.b.a.O(sb.toString());
                b.this.d.a(bVar);
            }
        });
        return true;
    }

    private void k() {
        com.netease.nimlib.push.b.c cVar;
        com.netease.nimlib.push.net.d dVar;
        final com.netease.nimlib.push.net.lbs.b bVarA;
        boolean zC = p.c(this.f15926b);
        String str = "on connection broken, network connected=" + zC;
        com.netease.nimlib.log.c.b.a.O(str);
        if (zC) {
            if (this.e != null && (dVar = this.d) != null && (bVarA = dVar.a()) != null) {
                com.netease.nimlib.network.d dVar2 = this.e;
                String str2 = bVarA.f16022b;
                dVar2.a(str2, 2, str2, bVarA.f16023c, 5, new com.netease.nimlib.network.b() { // from class: ls4
                    @Override // com.netease.nimlib.network.b
                    public final void onNetworkCheckResult(boolean z) {
                        b.a(bVarA, z);
                    }
                });
            }
            com.netease.nimlib.net.trace.a.c().b();
        }
        if (this.h != null) {
            com.netease.nimlib.log.c.b.a.O("login is broken");
            this.h = null;
            m().removeCallbacks(this.j);
            l.a().a(TTAdConstant.VIDEO_COVER_URL_CODE, com.netease.nimlib.n.b.e.BROKEN);
        } else {
            com.netease.nimlib.n.j jVarA = com.netease.nimlib.n.j.a();
            com.netease.nimlib.push.net.d dVar3 = this.d;
            l.a().b(jVarA.a(str, dVar3 != null ? dVar3.a() : null, d.b.MAIN));
            l.a().a(TTAdConstant.VIDEO_COVER_URL_CODE, str);
        }
        a(zC ? StatusCode.UNLOGIN : StatusCode.NET_BROKEN);
        if (this.g || (cVar = this.f) == null) {
            return;
        }
        cVar.i();
    }

    private boolean l() {
        return com.netease.nimlib.d.e() != null && com.netease.nimlib.d.e().valid();
    }

    private Handler m() {
        if (this.f15927c == null) {
            this.f15927c = new Handler(Looper.getMainLooper());
        }
        return this.f15927c;
    }

    private static String n() {
        IMixPushInteract iMixPushInteract = (IMixPushInteract) com.netease.nimlib.plugin.interact.b.a().a(IMixPushInteract.class);
        return iMixPushInteract != null ? iMixPushInteract.f() : d.a();
    }

    @Override // com.netease.nimlib.v2.a.a.InterfaceC0578a
    public void e() {
        if (this.f15925a.get() == StatusCode.LOGINING || this.f15925a.get() == StatusCode.LOGINED) {
            com.netease.nimlib.log.c.b.a.O("should not reconnect");
            return;
        }
        l.a().a(com.netease.nimlib.d.e(), true, true, false);
        com.netease.nimlib.log.c.b.a.O("reconnect task run, do reconnect... " + j());
    }

    @Override // com.netease.nimlib.push.b.c.a
    public void f() {
        com.netease.nimlib.log.c.b.a.O("on network unavailable");
        this.d.c();
        a(StatusCode.NET_BROKEN);
    }

    public String a() {
        return this.i;
    }

    public synchronized void b() {
        com.netease.nimlib.d.b(null);
        this.f15926b = null;
        this.d = null;
        com.netease.nimlib.network.d dVar = this.e;
        if (dVar != null) {
            dVar.d();
            this.e = null;
        }
        com.netease.nimlib.push.b.c cVar = this.f;
        if (cVar != null) {
            cVar.i();
            this.f = null;
        }
    }

    void c() {
        com.netease.nimlib.push.b.c cVar = this.f;
        if (cVar != null) {
            cVar.g();
        }
    }

    public void d() {
        this.i = null;
        com.netease.nimlib.d.b(null);
        g();
        com.netease.nimlib.push.net.d dVar = this.d;
        if (dVar != null) {
            dVar.b(true, "normal logout");
        }
        h.k().a(new com.netease.nimlib.push.a.b.d());
        a(StatusCode.UNLOGIN);
        com.netease.nimlib.job.a.a().b(com.netease.nimlib.c.b());
    }

    public void a(com.netease.nimlib.push.net.d dVar) {
        this.f = new com.netease.nimlib.push.b.c(this);
        this.f15926b = com.netease.nimlib.c.b();
        this.d = dVar;
        this.e = new com.netease.nimlib.network.d();
        if (com.netease.nimlib.c.n()) {
            com.netease.nimlib.log.c.b.a.d("AuthManager", "V2 startup nothing to do");
        } else if (l()) {
            a(com.netease.nimlib.d.e(), true, false);
        }
    }

    void c(@NonNull com.netease.nimlib.push.a.c.d dVar) {
        a.C0543a c0543a = new a.C0543a();
        c0543a.f14604a = dVar.j();
        c0543a.f14605b = dVar.a();
        c0543a.f14606c = dVar.l();
        com.netease.nimlib.ipc.e.a(c0543a);
    }

    public void a(LoginInfo loginInfo, boolean z, boolean z2) {
        if (loginInfo != null && loginInfo.valid()) {
            if (z) {
                com.netease.nimlib.log.c.b.a.O("do SDK auto login, account=" + loginInfo.getAccount() + ", customClientType=" + loginInfo.getCustomClientType());
            } else {
                this.i = null;
                com.netease.nimlib.log.c.b.a.O("do user manual login, account=" + loginInfo.getAccount() + ", customClientType=" + loginInfo.getCustomClientType());
            }
            l.a().a(loginInfo, z, z2, false);
            if (this.f15925a.get() == StatusCode.LOGINED) {
                com.netease.nimlib.log.c.b.a.O("SDK status is LOGINED, current account=" + com.netease.nimlib.d.f() + ", reset !!!");
                com.netease.nimlib.d.b(null);
                h.k().c();
            }
            this.f15925a.set(StatusCode.UNLOGIN);
            this.g = z;
            com.netease.nimlib.d.b(loginInfo);
            com.netease.nimlib.a.a(this.f15926b, com.netease.nimlib.c.d());
            o.c();
            j();
            return;
        }
        throw new IllegalArgumentException("LoginInfo is invalid!");
    }

    void b(@NonNull com.netease.nimlib.push.a.c.d dVar) {
        if (dVar.r() != 399) {
            return;
        }
        LoginInfo loginInfoE = com.netease.nimlib.d.e();
        String strD = com.netease.nimlib.c.d();
        com.netease.nimlib.push.net.lbs.c.a().a(new AnonymousClass1(this.g, loginInfoE, dVar, strD));
        com.netease.nimlib.d.a(true);
        com.netease.nimlib.push.net.lbs.c.a().h();
    }

    private void b(StatusCode statusCode) {
        com.netease.nimlib.k.a(statusCode);
        com.netease.nimlib.ipc.e.a(statusCode);
    }

    @Nullable
    public static String b(Context context, String str) {
        com.netease.nimlib.log.c.b.a.d("AuthManager", "getDynamicLoginExt account " + str);
        if (context == null) {
            return null;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(String.format("content://%s/string/%s/%s", context.getPackageName() + ".ipc.provider.preference", "PARAMS", "KEY_GET_DYNAMIC_LOGIN_EXT")), null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(0);
                cursorQuery.close();
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf(string == null ? 0 : string.length());
                com.netease.nimlib.log.c.b.a.d("AuthManager", String.format("getDynamicLoginExt get length %s", objArr));
                return string;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        com.netease.nimlib.log.c.b.a.d("AuthManager", "getDynamicLoginExt value null");
        return null;
    }

    void a(int i, int i2, String str, int i3) {
        this.i = null;
        StatusCode statusCode = StatusCode.KICKOUT;
        if (i == 2) {
            statusCode = StatusCode.FORBIDDEN;
        } else if (i == 3) {
            statusCode = StatusCode.KICK_BY_OTHER_CLIENT;
        }
        statusCode.setDesc(str);
        com.netease.nimlib.k.a(i2);
        com.netease.nimlib.k.b(i3);
        a(statusCode);
    }

    void a(int i) {
        if (i == 0) {
            com.netease.nimlib.log.c.b.a.d("core", "on connection changed to DISCONNECTED");
            k();
        } else {
            if (i != 2) {
                return;
            }
            com.netease.nimlib.log.c.b.a.d("core", "on connection changed to CONNECTED");
            h();
        }
    }

    void a(@NonNull com.netease.nimlib.biz.e.a aVar) {
        int iR = aVar.r();
        m().removeCallbacks(this.j);
        this.h = null;
        if (iR == 200) {
            com.netease.nimlib.push.net.lbs.c.a().a(this.d.a());
        }
        if (aVar instanceof com.netease.nimlib.push.a.c.d) {
            com.netease.nimlib.push.a.c.d dVar = (com.netease.nimlib.push.a.c.d) aVar;
            if (iR == 200) {
                this.i = dVar.b().d();
            }
            a(dVar);
            b(dVar);
        }
        if (!this.g && iR != 200) {
            com.netease.nimlib.push.b.c cVar = this.f;
            if (cVar != null) {
                cVar.i();
            }
            com.netease.nimlib.d.b(null);
        }
        this.g = true;
        StatusCode statusCodeStatusOfResCode = StatusCode.statusOfResCode(iR);
        if (statusCodeStatusOfResCode.wontAutoLogin()) {
            this.d.c();
            com.netease.nimlib.d.b(null);
        }
        a(statusCodeStatusOfResCode);
        if (statusCodeStatusOfResCode == StatusCode.LOGINED) {
            com.netease.nimlib.job.a.a().a(com.netease.nimlib.c.b());
        }
        if (com.netease.nimlib.c.f().enableLoseConnection && statusCodeStatusOfResCode == StatusCode.FORBIDDEN) {
            a(StatusCode.UNLOGIN, true);
        }
    }

    void a(@NonNull final com.netease.nimlib.push.a.c.d dVar) {
        if (dVar.r() != 398) {
            return;
        }
        final LoginInfo loginInfoE = com.netease.nimlib.d.e();
        String strD = com.netease.nimlib.c.d();
        boolean z = this.g;
        if (!z && loginInfoE != null && loginInfoE.valid() && !com.netease.nimlib.d.c(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, strD, loginInfoE.getAccount())) {
            com.netease.nimlib.c.b.a.a(this.f15926b).postDelayed(new Runnable() { // from class: qs4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25696a.a(loginInfoE, dVar);
                }
            }, new Random().nextInt(10000) + 5000);
        } else if (!z) {
            c(dVar);
        }
        if (loginInfoE == null || !loginInfoE.valid()) {
            com.netease.nimlib.log.c.b.a.O(String.format("cancel recording met %s, login info is not valid", (short) 398));
        } else {
            com.netease.nimlib.d.a(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, strD, loginInfoE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(LoginInfo loginInfo, com.netease.nimlib.push.a.c.d dVar) {
        try {
            a(loginInfo, false, true);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.b(String.format("retry manual login with %s error", (short) 398), th);
            c(dVar);
        }
    }

    private void a(StatusCode statusCode) {
        a(statusCode, false);
    }

    public void a(StatusCode statusCode, boolean z) {
        com.netease.nimlib.push.b.c cVar;
        if (this.f15925a.get() != statusCode) {
            if (z || !this.f15925a.get().wontAutoLogin()) {
                if (statusCode.wontAutoLogin() && (cVar = this.f) != null) {
                    cVar.i();
                }
                this.f15925a.set(statusCode);
                com.netease.nimlib.push.b.c cVar2 = this.f;
                if (cVar2 != null) {
                    cVar2.a(statusCode);
                }
                b(statusCode);
                com.netease.nimlib.log.c.b.a.O("SDK status change to " + statusCode);
                if (statusCode == StatusCode.LOGINED || statusCode == StatusCode.NET_BROKEN || statusCode == StatusCode.UNLOGIN) {
                    com.netease.nimlib.log.c.b.a.b();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.netease.nimlib.push.net.lbs.b bVar, boolean z) {
        com.netease.nimlib.log.c.b.a.d("AuthManager", "onConnectionBroken networkChecker linkAddress:" + bVar + " isConnected:" + z);
    }

    public static void a(com.netease.nimlib.push.packet.b.c cVar, Context context, boolean z) {
        if (com.netease.nimlib.d.c() != null) {
            cVar.a(1, com.netease.nimlib.d.c().intValue());
        }
        int i = 3;
        cVar.a(3, 1);
        cVar.a(18, com.netease.nimlib.c.d());
        cVar.a(6, 100206);
        com.netease.nimlib.log.c.b.a.c("AuthManager", String.format("clientVersion:%s", 100206));
        cVar.a(25, com.netease.nimlib.c.c());
        cVar.a(9, 1);
        cVar.a(26, com.netease.nimlib.d.d());
        cVar.a(114, com.netease.nimlib.c.f().customPushContentType);
        cVar.a(4, v.b());
        cVar.a(13, c.c());
        cVar.a(14, p.k(context));
        cVar.a(27, v.a());
        String strC = v.c();
        if (!TextUtils.isEmpty(strC)) {
            cVar.a(28, strC);
        }
        cVar.a(31, v.e());
        cVar.a(32, n());
        if (z) {
            cVar.a(8, 0);
            String strB = c.b();
            com.netease.nimlib.log.c.b.a.d("AuthManager", "make pres: auto login, oldDeviceIdTag is " + strB);
            if (!TextUtils.isEmpty(strB)) {
                cVar.a(117, strB);
            }
        } else {
            com.netease.nimlib.log.c.b.a.d("AuthManager", "make pres: manual login");
            cVar.a(8, 1);
        }
        cVar.a(33, com.netease.nimlib.p.a.a());
        int iJ = p.j(context);
        if (iJ == 1) {
            i = 1;
        } else if (iJ == 2) {
            i = 2;
        } else if (iJ != 3) {
            i = iJ != 10 ? -1 : 4;
        }
        cVar.a(16, i);
        String str = com.netease.nimlib.c.f().loginCustomTag;
        if (!TextUtils.isEmpty(str)) {
            cVar.a(38, str);
        }
        String strA = com.netease.nimlib.biz.l.a();
        if (!TextUtils.isEmpty(strA)) {
            cVar.a(43, strA);
        }
        String strE = com.netease.nimlib.c.e();
        if (TextUtils.isEmpty(strE)) {
            cVar.a(40, "10.2.6-beta");
            cVar.a(41, 1);
            com.netease.nimlib.log.c.b.a.c("AuthManager", String.format("login with SdkType %s HumanVersion:%s", 1, "10.2.6-beta"));
        } else {
            cVar.a(40, strE);
            cVar.a(41, 4);
            com.netease.nimlib.log.c.b.a.c("AuthManager", String.format("login with SdkType %s HumanVersion:%s", 4, strE));
        }
        cVar.a(42, "Native/10.2.6-beta.14430");
        com.netease.nimlib.log.c.b.a.c("AuthManager", String.format("login with UserAgent %s", "Native/10.2.6-beta.14430"));
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015e  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static com.netease.nimlib.push.packet.b.c a(Context context, boolean z, LoginInfo loginInfo) {
        String string;
        boolean z2;
        String string2;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        a(cVar, context, z);
        if (loginInfo != null) {
            String account = loginInfo.getAccount();
            cVar.a(19, account);
            boolean z3 = false;
            com.netease.nimlib.log.c.b.a.c("AuthManager", String.format("appAccount:%s", loginInfo.getAccount()));
            int customClientType = loginInfo.getCustomClientType();
            if (customClientType > 0) {
                cVar.a(39, customClientType);
            }
            int authType = loginInfo.getAuthType();
            cVar.a(115, authType);
            com.netease.nimlib.log.c.b.a.c("AuthManager", String.format("authType:%s", Integer.valueOf(authType)));
            String strB = b(context, account);
            if (strB != null) {
                try {
                    JSONObject jSONObject = new JSONObject(strB);
                    z2 = jSONObject.getBoolean("JSON_KEY_PROVIDER_EXIST");
                    try {
                        string = jSONObject.has("JSON_KEY_LOGIN_EXT") ? jSONObject.getString("JSON_KEY_LOGIN_EXT") : null;
                        try {
                            StringBuilder sb = new StringBuilder();
                            sb.append("getDynamicLoginExt with length ");
                            sb.append(string == null ? 0 : string.length());
                            com.netease.nimlib.log.c.b.a.d("AuthManager", sb.toString());
                            String loginExt = z2 ? string : loginInfo.getLoginExt();
                            if (loginExt != null) {
                                com.netease.nimlib.log.c.b.a.d("AuthManager", String.format("loginExt length:%s", Integer.valueOf(loginExt.length())));
                                cVar.a(116, loginExt);
                            }
                        } catch (Throwable th) {
                            th = th;
                            com.netease.nimlib.log.c.b.a.f("AuthManager", "get login ext with exception " + th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        string = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    string = null;
                    z2 = false;
                }
            } else {
                string = null;
                z2 = false;
            }
            if (NIMUtil.isEnableDynamicLoginToken(authType)) {
                String strA = a(context, account);
                if (strA != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(strA);
                        boolean z4 = jSONObject2.getBoolean("JSON_KEY_PROVIDER_EXIST");
                        try {
                            string2 = jSONObject2.has("JSON_KEY_LOGIN_TOKEN") ? jSONObject2.getString("JSON_KEY_LOGIN_TOKEN") : null;
                            try {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("getDynamicLoginToken with length ");
                                sb2.append(string2 == null ? 0 : string2.length());
                                com.netease.nimlib.log.c.b.a.d("AuthManager", sb2.toString());
                                String token = z4 ? string2 : loginInfo.getToken();
                                if (token != null) {
                                    com.netease.nimlib.log.c.b.a.d("AuthManager", String.format("loginToken length:%s", Integer.valueOf(token.length())));
                                    cVar.a(1000, token);
                                }
                                z3 = z4;
                            } catch (Throwable th4) {
                                th = th4;
                                z3 = z4;
                                com.netease.nimlib.log.c.b.a.f("AuthManager", "get login ext with exception " + th);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z3 = z4;
                            string2 = null;
                            com.netease.nimlib.log.c.b.a.f("AuthManager", "get login ext with exception " + th);
                            if (authType != 1) {
                            }
                            if (authType == 2) {
                            }
                            return cVar;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } else {
                    string2 = null;
                }
                if (authType != 1 && z3 && string2 == null) {
                    return null;
                }
                if (authType == 2) {
                    if (z2 && string == null) {
                        return null;
                    }
                    if (z3 && string2 == null) {
                        return null;
                    }
                }
            } else {
                String token2 = loginInfo.getToken();
                if (token2 != null) {
                    com.netease.nimlib.log.c.b.a.d("AuthManager", String.format("static loginToken length:%s", Integer.valueOf(token2.length())));
                    cVar.a(1000, token2);
                }
            }
        }
        return cVar;
    }

    @Nullable
    public static String a(Context context, String str) {
        com.netease.nimlib.log.c.b.a.d("AuthManager", "getDynamicLoginToken account " + str);
        if (context == null) {
            return null;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(String.format("content://%s/string/%s/%s", context.getPackageName() + ".ipc.provider.preference", "PARAMS", "KEY_GET_DYNAMIC_LOGIN_TOKEN")), null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(0);
                cursorQuery.close();
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf(string == null ? 0 : string.length());
                com.netease.nimlib.log.c.b.a.d("AuthManager", String.format("getDynamicLoginToken get length %s", objArr));
                return string;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        com.netease.nimlib.log.c.b.a.d("AuthManager", "getDynamicLoginToken value null");
        return null;
    }

    public void a(com.netease.nimlib.ipc.a.a aVar) {
        com.netease.nimlib.push.b.c cVar = this.f;
        if (cVar != null) {
            cVar.a(aVar);
            if (aVar.a()) {
                this.f.a();
            }
        }
    }
}
