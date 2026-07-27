package com.baidu.mapauto.auth.base;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f5191b;

    public b(String str) {
        JSONObject jSONObject;
        this.f5190a = str;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        this.f5191b = jSONObject;
    }
}
