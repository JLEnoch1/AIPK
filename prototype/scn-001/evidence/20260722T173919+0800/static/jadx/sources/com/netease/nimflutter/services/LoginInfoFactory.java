package com.netease.nimflutter.services;

import com.netease.nimlib.sdk.auth.LoginInfo;
import defpackage.k14;
import defpackage.pn1;
import java.util.Map;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes4.dex */
public final class LoginInfoFactory {
    public static final LoginInfoFactory INSTANCE = new LoginInfoFactory();
    private static final int authTypeDefault = 0;
    private static final int authTypeDynamic = 1;
    private static final int authTypeThirdParty = 2;

    private LoginInfoFactory() {
    }

    public final LoginInfo fromMap(Map<String, ?> map) {
        pn1.f(map, "arguments");
        String str = (String) map.get("account");
        String str2 = (String) map.get("token");
        String str3 = (String) map.get("loginExt");
        Integer num = (Integer) map.get("customClientType");
        Object obj = map.get("authType");
        if (obj == null) {
            obj = 0;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        LoginInfo loginInfoBuild = (iIntValue != 1 ? iIntValue != 2 ? LoginInfo.LoginInfoBuilder.loginInfoDefault(str, str2) : LoginInfo.LoginInfoBuilder.loginInfoThirdParty(str, str2, str3) : LoginInfo.LoginInfoBuilder.loginInfoDynamic(str, str2)).withCustomClientType(num != null ? num.intValue() : 0).build();
        pn1.e(loginInfoBuild, "run {\n        val accoun…tType ?: 0).build()\n    }");
        return loginInfoBuild;
    }

    public final Map<String, Object> toMap(LoginInfo loginInfo) {
        pn1.f(loginInfo, "loginInfo");
        return b0.k(k14.a("account", loginInfo.getAccount()), k14.a("token", loginInfo.getToken()), k14.a("loginExt", loginInfo.getLoginExt()), k14.a("customClientType", Integer.valueOf(loginInfo.getCustomClientType())), k14.a("authType", Integer.valueOf(loginInfo.getAuthType())));
    }
}
