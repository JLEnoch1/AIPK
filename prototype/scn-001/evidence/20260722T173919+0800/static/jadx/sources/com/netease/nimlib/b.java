package com.netease.nimlib;

import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.auth.LoginInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final LoginInfo f14323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final SDKOptions f14324b;

    public b(@Nullable LoginInfo loginInfo, @Nullable SDKOptions sDKOptions) {
        this.f14323a = loginInfo;
        this.f14324b = sDKOptions;
    }

    @Nullable
    public LoginInfo a() {
        return this.f14323a;
    }

    @Nullable
    public SDKOptions b() {
        return this.f14324b;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            LoginInfo loginInfo = this.f14323a;
            jSONObject.putOpt("KEY_LOGIN_INFO", loginInfo == null ? null : loginInfo.toJson());
            h hVarA = h.a(this.f14324b);
            if (hVarA != null) {
                jSONObject.putOpt("KEY_SDK_OPTIONS_INIT_PUSH", hVarA.a());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Nullable
    public static b a(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new b(LoginInfo.fromJson(jSONObject.optJSONObject("KEY_LOGIN_INFO")), h.a(h.a(jSONObject.optJSONObject("KEY_SDK_OPTIONS_INIT_PUSH"))));
    }
}
