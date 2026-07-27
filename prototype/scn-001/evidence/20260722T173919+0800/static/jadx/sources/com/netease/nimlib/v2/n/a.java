package com.netease.nimlib.v2.n;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f17489b;

    public a(Context context, String str) {
        this.f17488a = str;
        this.f17489b = context.getSharedPreferences("NIMSDK_Config_UI" + str, 0);
    }

    @NonNull
    public com.netease.nimlib.b.a a() {
        com.netease.nimlib.b.a aVar = new com.netease.nimlib.b.a();
        String strA = a("k_client_antispam");
        if (TextUtils.isEmpty(strA)) {
            a(aVar);
            return aVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(strA);
            aVar.a(jSONObject.optInt("version"));
            aVar.a(jSONObject.optString(FileAttachment.KEY_MD5));
            aVar.b(jSONObject.optString("url"));
        } catch (Exception e) {
            e.printStackTrace();
            a(aVar);
        }
        return aVar;
    }

    SharedPreferences b() {
        return this.f17489b;
    }

    public void a(com.netease.nimlib.b.a aVar) {
        if (aVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", aVar.a());
            jSONObject.put(FileAttachment.KEY_MD5, aVar.b());
            jSONObject.put("url", aVar.c());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        a("k_client_antispam", jSONObject.toString());
    }

    private void a(String str, String str2) {
        SharedPreferences.Editor editorEdit = b().edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    private String a(String str) {
        return b().getString(str, null);
    }
}
