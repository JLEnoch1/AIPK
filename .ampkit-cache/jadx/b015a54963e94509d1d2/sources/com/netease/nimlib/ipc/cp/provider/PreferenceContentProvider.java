package com.netease.nimlib.ipc.cp.provider;

import android.content.Context;
import com.netease.nimlib.a.b;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.c;
import com.netease.nimlib.e;
import com.netease.nimlib.ipc.a.f;
import com.netease.nimlib.ipc.cp.b.a;
import com.netease.nimlib.sdk.ReconnectStrategy;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.auth.AuthProvider;
import com.netease.nimlib.sdk.auth.LoginExtProvider;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.taobao.accs.common.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@b
public class PreferenceContentProvider extends AbsContentProvider {
    @Override // com.netease.nimlib.ipc.cp.provider.AbsContentProvider
    public com.netease.nimlib.ipc.cp.b.b a(Context context, final String str) {
        return "PARAMS".equals(str) ? new a() { // from class: com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final SDKOptions f15247a = c.f();

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.netease.nimlib.ipc.cp.b.a, com.netease.nimlib.ipc.cp.b.b
            public String a(String str2, String str3) {
                str2.hashCode();
                byte b2 = -1;
                switch (str2.hashCode()) {
                    case -2024764641:
                        if (str2.equals("KEY_GET_LOGIN_INFO_AND_SDK_OPTIONS")) {
                            b2 = 0;
                        }
                        break;
                    case 426010914:
                        if (str2.equals("KEY_GET_DYNAMIC_LOGIN_EXT")) {
                            b2 = 1;
                        }
                        break;
                    case 1388173498:
                        if (str2.equals("KEY_GET_DYNAMIC_LOGIN_TOKEN")) {
                            b2 = 2;
                        }
                        break;
                }
                Object objValueOf = "null";
                switch (b2) {
                    case 0:
                        return new com.netease.nimlib.b(i.a().g() ? null : e.a(), c.f()).c().toString();
                    case 2:
                        AuthProvider authProvider = this.f15247a.authProvider;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("JSON_KEY_PROVIDER_EXIST", authProvider != null);
                            if (authProvider != null) {
                                String token = authProvider.getToken(e.b());
                                StringBuilder sb = new StringBuilder();
                                sb.append("KEY_GET_DYNAMIC_LOGIN_TOKEN ");
                                sb.append(token == null ? "null" : Integer.valueOf(token.length()));
                                com.netease.nimlib.log.c.b.a.d("PreferenceContentProvider", sb.toString());
                                jSONObject.put("JSON_KEY_LOGIN_TOKEN", token);
                            } else {
                                com.netease.nimlib.log.c.b.a.d("PreferenceContentProvider", "KEY_GET_DYNAMIC_LOGIN_TOKEN provider == null");
                            }
                            return jSONObject.toString();
                        } catch (Throwable th) {
                            com.netease.nimlib.log.c.b.a.f("PreferenceContentProvider", "get dynamic token with exception " + th);
                            break;
                        }
                    case 1:
                        LoginExtProvider loginExtProvider = this.f15247a.loginExtProvider;
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("JSON_KEY_PROVIDER_EXIST", loginExtProvider != null);
                            if (loginExtProvider != null) {
                                String loginExt = loginExtProvider.getLoginExt(e.b());
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("KEY_GET_DYNAMIC_LOGIN_EXT %s");
                                if (loginExt != null) {
                                    objValueOf = Integer.valueOf(loginExt.length());
                                }
                                sb2.append(objValueOf);
                                com.netease.nimlib.log.c.b.a.d("PreferenceContentProvider", sb2.toString());
                                jSONObject2.put("JSON_KEY_LOGIN_EXT", loginExt);
                            } else {
                                com.netease.nimlib.log.c.b.a.d("PreferenceContentProvider", "KEY_GET_DYNAMIC_LOGIN_EXT provider == null");
                            }
                            return jSONObject2.toString();
                        } catch (Throwable th2) {
                            com.netease.nimlib.log.c.b.a.f("PreferenceContentProvider", "get dynamic login extension with exception " + th2);
                            break;
                        }
                    default:
                        return String.format("String value from ParamsContentProvider, key=%s, defaultValue = %s", str2, str3);
                }
            }

            @Override // com.netease.nimlib.ipc.cp.b.a, com.netease.nimlib.ipc.cp.b.b
            public boolean a(String str2) {
                return true;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
            @Override // com.netease.nimlib.ipc.cp.b.a, com.netease.nimlib.ipc.cp.b.b
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public int a(String str2, int i) {
                str2.hashCode();
                switch (str2) {
                    case "KEY_AB_REAL_REACHABILITY":
                        return com.netease.nimlib.abtest.c.a().b() ? 1 : 0;
                    case "AB_LINK_KEEP_EXCEPTION_REPORT":
                        return com.netease.nimlib.abtest.c.a().c() ? 1 : 0;
                    case "KEY_RECONNECT_STRATEGY":
                        ReconnectStrategy reconnectStrategy = this.f15247a.reconnectStrategy;
                        if (reconnectStrategy == null) {
                            return -1;
                        }
                        return Math.max(reconnectStrategy.reconnectDelay(), 0);
                    default:
                        return i;
                }
            }
        } : new com.netease.nimlib.ipc.cp.b.c(context, str) { // from class: com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider.2
            @Override // com.netease.nimlib.ipc.cp.b.c, com.netease.nimlib.ipc.cp.b.b
            public String a(String str2, String str3) {
                boolean z;
                if ("KEY_LOGIN_INFO".equals(str2)) {
                    LoginInfo loginInfoA = e.a();
                    if (loginInfoA == null) {
                        return str3;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("account", loginInfoA.getAccount());
                        jSONObject.put("token", loginInfoA.getToken());
                        jSONObject.put("authType", loginInfoA.getAuthType());
                        jSONObject.put("loginExt", loginInfoA.getLoginExt());
                        jSONObject.put(Constants.KEY_APP_KEY, loginInfoA.getAppKey());
                        jSONObject.put("customClientType", loginInfoA.getCustomClientType());
                        jSONObject.put("isManualLogging", i.a().g());
                        return jSONObject.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return str3;
                    }
                }
                if (!"k_sync_time_tag".equals(str2)) {
                    return super.a(str2, str3);
                }
                f fVar = new f();
                boolean zH = l.H();
                boolean zI = l.I();
                boolean z2 = true;
                if (!zH || zI) {
                    z = false;
                } else {
                    l.f(true);
                    com.netease.nimlib.log.b.v("SqlCipherResetTimetag save true" + e.b());
                    z = true;
                }
                if (!c.f().clearTimeTagAtBeginning || l.J()) {
                    z2 = z;
                } else {
                    l.g(true);
                }
                com.netease.nimlib.log.b.I("syncData before load Data");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (z2) {
                    fVar.b();
                } else {
                    fVar.a();
                }
                com.netease.nimlib.log.b.I("syncData after load Data,cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                String strC = fVar.c();
                com.netease.nimlib.log.b.I("syncData after toJson Data,cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                return strC;
            }

            @Override // com.netease.nimlib.ipc.cp.b.b
            public void b(String str2, String str3) {
                PreferenceContentProvider.this.a(str, str2, str3);
            }
        };
    }

    protected void a(String str, String str2, String str3) {
    }
}
