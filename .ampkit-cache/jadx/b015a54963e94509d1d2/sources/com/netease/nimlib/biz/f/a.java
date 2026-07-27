package com.netease.nimlib.biz.f;

import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.auth.AuthService;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.auth.OnlineClient;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.i.k implements AuthService {
    @Override // com.netease.nimlib.sdk.auth.AuthService
    public void exit() {
        killCore();
        killUI();
    }

    @Override // com.netease.nimlib.sdk.auth.AuthService
    public String getDeviceID() {
        return com.netease.nimlib.push.c.c();
    }

    @Override // com.netease.nimlib.sdk.auth.AuthService
    public int getKickedClientType() {
        if (a("AuthServiceRemote", "getKickedClientType")) {
            return -1;
        }
        return com.netease.nimlib.l.f();
    }

    @Override // com.netease.nimlib.sdk.auth.AuthService
    public int getKickedCustomClientType() {
        if (a("AuthServiceRemote", "getKickedCustomClientType")) {
            return -1;
        }
        return com.netease.nimlib.l.g();
    }

    @Override // com.netease.nimlib.sdk.auth.AuthService
    public InvocationFuture<Void> kickOtherClient(OnlineClient onlineClient) {
        if (!a("AuthServiceRemote", "kickOtherClient") && (onlineClient instanceof com.netease.nimlib.biz.f)) {
            com.netease.nimlib.biz.d.i.a aVar = new com.netease.nimlib.biz.d.i.a(((com.netease.nimlib.biz.f) onlineClient).a());
            aVar.a(b());
            com.netease.nimlib.biz.i.a().a(aVar);
        }
        return null;
    }

    @Override // com.netease.nimlib.sdk.auth.AuthService
    public void killCore() {
        com.netease.nimlib.biz.i.a().h();
    }

    @Override // com.netease.nimlib.sdk.auth.AuthService
    public void killUI() {
        System.exit(-163);
    }

    @Override // com.netease.nimlib.sdk.auth.AuthService
    public AbortableFuture login(LoginInfo loginInfo) {
        if (a("AuthServiceRemote", "login")) {
            return null;
        }
        com.netease.nimlib.biz.i.a().a(b(), loginInfo);
        return new com.netease.nimlib.i.i<LoginInfo>(loginInfo) { // from class: com.netease.nimlib.biz.f.a.1
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                a.this.logout();
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.auth.AuthService
    public void logout() {
        if (a("AuthServiceRemote", "logout")) {
            return;
        }
        com.netease.nimlib.biz.i.a().a((com.netease.nimlib.i.l) null);
    }

    @Override // com.netease.nimlib.sdk.auth.AuthService
    public boolean openLocalCache(String str) {
        return com.netease.nimlib.biz.i.a().b(str);
    }
}
