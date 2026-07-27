package com.netease.nimlib.user;

import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.uinfo.constant.GenderEnum;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.netease.nimlib.session.j;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b implements NimUserInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16826c;
    private String d;
    private Integer e;
    private String f;
    private String g;
    private String h;
    private String i;
    private long j = 0;
    private long k = 0;

    public static b a(com.netease.nimlib.push.packet.b.c cVar) {
        b bVar = new b();
        bVar.a(cVar.c(1));
        bVar.b(cVar.c(3));
        bVar.c(cVar.c(4));
        bVar.d(cVar.c(5));
        bVar.a(Integer.valueOf(cVar.d(6)));
        bVar.e(cVar.c(7));
        bVar.f(cVar.c(8));
        bVar.g(cVar.c(9));
        bVar.h(cVar.c(10));
        bVar.a(cVar.e(12));
        bVar.b(cVar.e(13));
        return bVar;
    }

    public void b(String str) {
        this.f16825b = str;
    }

    public void c(String str) {
        this.f16826c = str;
    }

    public void d(String str) {
        this.d = str;
    }

    public void e(String str) {
        this.f = str;
    }

    public void f(String str) {
        this.g = str;
    }

    public void g(String str) {
        this.h = str;
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.UserInfo
    public String getAccount() {
        return this.f16824a;
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.UserInfo
    public String getAvatar() {
        return this.f16826c;
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.NimUserInfo
    public String getBirthday() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.NimUserInfo
    public String getEmail() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.NimUserInfo
    public String getExtension() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.NimUserInfo
    public Map<String, Object> getExtensionMap() {
        return j.b(this.i);
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.NimUserInfo
    public GenderEnum getGenderEnum() {
        return GenderEnum.genderOfValue(this.e.intValue());
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.NimUserInfo
    public String getMobile() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.UserInfo
    public String getName() {
        return this.f16825b;
    }

    @Override // com.netease.nimlib.sdk.uinfo.model.NimUserInfo
    public String getSignature() {
        return this.d;
    }

    public void h(String str) {
        this.i = str;
    }

    public String toString() {
        return "NimUserInfoImpl{accid='" + this.f16824a + "', name='" + this.f16825b + "', icon='" + this.f16826c + "', sign='" + this.d + "', gender=" + this.e + ", email='" + this.f + "', birth='" + this.g + "', mobile='" + this.h + "', ex='" + this.i + "', createTimeTag=" + this.j + ", updateTimeTag=" + this.k + '}';
    }

    public long b() {
        return this.j;
    }

    public long c() {
        return this.k;
    }

    public com.netease.nimlib.v2.r.a.a d() {
        return new com.netease.nimlib.v2.r.a.a(getAccount(), getName(), getAvatar(), getSignature(), getEmail(), getBirthday(), getMobile(), a() == null ? 0 : a().intValue(), getExtension(), b(), c());
    }

    public void b(long j) {
        this.k = j;
    }

    public static b a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        String strValueOf = String.valueOf(1);
        if (jSONObject.has(strValueOf)) {
            bVar.a(jSONObject.getString(strValueOf));
        }
        String strValueOf2 = String.valueOf(3);
        if (jSONObject.has(strValueOf2)) {
            bVar.b(jSONObject.getString(strValueOf2));
        }
        String strValueOf3 = String.valueOf(4);
        if (jSONObject.has(strValueOf3)) {
            bVar.c(jSONObject.getString(strValueOf3));
        }
        String strValueOf4 = String.valueOf(5);
        if (jSONObject.has(strValueOf4)) {
            bVar.d(jSONObject.getString(strValueOf4));
        }
        String strValueOf5 = String.valueOf(6);
        if (jSONObject.has(strValueOf5)) {
            bVar.a(Integer.valueOf(jSONObject.getInt(strValueOf5)));
        }
        String strValueOf6 = String.valueOf(7);
        if (jSONObject.has(strValueOf6)) {
            bVar.e(jSONObject.getString(strValueOf6));
        }
        String strValueOf7 = String.valueOf(8);
        if (jSONObject.has(strValueOf7)) {
            bVar.f(jSONObject.getString(strValueOf7));
        }
        String strValueOf8 = String.valueOf(9);
        if (jSONObject.has(strValueOf8)) {
            bVar.g(jSONObject.getString(strValueOf8));
        }
        String strValueOf9 = String.valueOf(10);
        if (jSONObject.has(strValueOf9)) {
            bVar.h(jSONObject.getString(strValueOf9));
        }
        String strValueOf10 = String.valueOf(12);
        if (jSONObject.has(strValueOf10)) {
            bVar.a(l.b(jSONObject, strValueOf10));
        }
        String strValueOf11 = String.valueOf(13);
        if (jSONObject.has(strValueOf11)) {
            bVar.b(l.b(jSONObject, strValueOf11));
        }
        return bVar;
    }

    public void a(String str) {
        this.f16824a = str;
    }

    public Integer a() {
        return this.e;
    }

    public void a(Integer num) {
        this.e = num;
    }

    public void a(long j) {
        this.j = j;
    }
}
