package com.baidu.lbsapi.auth;

import android.text.TextUtils;
import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* JADX INFO: loaded from: classes.dex */
class j extends Authenticator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3836a;

    j(i iVar) {
        this.f3836a = iVar;
    }

    @Override // java.net.Authenticator
    protected PasswordAuthentication getPasswordAuthentication() {
        if (!TextUtils.isEmpty(this.f3836a.g) && !TextUtils.isEmpty(this.f3836a.h)) {
            return new PasswordAuthentication(this.f3836a.g, this.f3836a.h.toCharArray());
        }
        b.a("Proxy Username or Password is null");
        return null;
    }
}
