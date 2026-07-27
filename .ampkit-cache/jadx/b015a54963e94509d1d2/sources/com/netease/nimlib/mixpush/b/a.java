package com.netease.nimlib.mixpush.b;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.c;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.mixpush.model.MixPushToken;
import com.netease.nimlib.sdk.mixpush.model.MixPushTypeEnum;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a implements MixPushToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile int f15423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f15424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile String f15425c;
    private volatile String d;

    public a() {
        a();
    }

    private int f() {
        return 0;
    }

    public void a() {
        this.f15423a = 0;
        this.f15424b = "";
        this.f15425c = "";
        this.d = "";
    }

    public boolean b() {
        return this.f15423a != 0 && w.b((CharSequence) this.f15424b) && w.b((CharSequence) this.f15425c);
    }

    public boolean c() {
        return !b();
    }

    public int d() {
        return this.f15423a;
    }

    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f15423a == aVar.f15423a && this.f15424b.equals(aVar.f15424b) && this.f15425c.equals(aVar.f15425c) && this.d.equals(aVar.d);
    }

    @Override // com.netease.nimlib.sdk.mixpush.model.MixPushToken
    public MixPushTypeEnum getPushType() {
        return MixPushTypeEnum.typeOfValue(this.f15423a);
    }

    @Override // com.netease.nimlib.sdk.mixpush.model.MixPushToken
    public String getToken() {
        return this.f15424b;
    }

    @Override // com.netease.nimlib.sdk.mixpush.model.MixPushToken
    public String getTokenName() {
        return this.f15425c;
    }

    public int hashCode() {
        if (c()) {
            return -1;
        }
        return this.f15424b.hashCode() + this.f15425c.hashCode() + this.d.hashCode() + this.f15423a;
    }

    public String toString() {
        return "type " + this.f15423a + " tokenName " + this.f15425c + " token " + this.f15424b;
    }

    public static String b(a aVar) {
        if (aVar != null && !aVar.c()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", aVar.f15425c);
                jSONObject.put("token", aVar.f15424b);
                jSONObject.put("pushkit", aVar.f());
                if (!TextUtils.isEmpty(aVar.d)) {
                    jSONObject.put("customPushContentType", aVar.d);
                }
                return aVar.f15423a + "+" + jSONObject.toString();
            } catch (JSONException unused) {
            }
        }
        return "";
    }

    public a(int i, String str, String str2) {
        this(i, str, str2, c.f().customPushContentType);
    }

    private a(int i, String str, String str2, String str3) {
        this.f15423a = i;
        this.f15424b = str2;
        this.f15425c = str;
        this.d = str3;
    }

    public static void a(a aVar) {
        a(aVar, null);
    }

    public static void a(a aVar, @Nullable SharedPreferences sharedPreferences) {
        l.a(b(aVar), sharedPreferences);
    }
}
