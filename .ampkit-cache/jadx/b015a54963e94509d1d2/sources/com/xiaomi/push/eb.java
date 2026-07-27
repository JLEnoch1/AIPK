package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class eb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19429a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ea f459a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f19431c;

    eb(ea eaVar, String str, Context context, String str2, String str3) {
        this.f459a = eaVar;
        this.f460a = str;
        this.f19429a = context;
        this.f19430b = str2;
        this.f19431c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        String str;
        String str2;
        Context context2;
        String str3;
        String str4;
        ea eaVar;
        Context context3;
        ea eaVar2;
        ec ecVar;
        Context context4;
        if (TextUtils.isEmpty(this.f460a)) {
            context = this.f19429a;
            str = "null";
            str2 = "A receive a incorrect message with empty info";
        } else {
            try {
                dw.a(this.f19429a, this.f460a, 1001, "get message");
                JSONObject jSONObject = new JSONObject(this.f460a);
                String strOptString = jSONObject.optString(com.umeng.ccg.a.z);
                String strOptString2 = jSONObject.optString("awakened_app_packagename");
                String strOptString3 = jSONObject.optString("awake_app_packagename");
                String strOptString4 = jSONObject.optString("awake_app");
                String strOptString5 = jSONObject.optString("awake_type");
                int iOptInt = jSONObject.optInt("awake_foreground", 0);
                if (this.f19430b.equals(strOptString3) && this.f19431c.equals(strOptString4)) {
                    if (!TextUtils.isEmpty(strOptString5) && !TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString2)) {
                        this.f459a.b(strOptString3);
                        this.f459a.a(strOptString4);
                        dz dzVar = new dz();
                        dzVar.b(strOptString);
                        dzVar.a(strOptString2);
                        dzVar.a(iOptInt);
                        dzVar.d(this.f460a);
                        if ("service".equals(strOptString5)) {
                            if (TextUtils.isEmpty(strOptString)) {
                                dzVar.c("com.xiaomi.mipush.sdk.PushMessageHandler");
                                eaVar2 = this.f459a;
                                ecVar = ec.SERVICE_COMPONENT;
                                context4 = this.f19429a;
                            } else {
                                eaVar2 = this.f459a;
                                ecVar = ec.SERVICE_ACTION;
                                context4 = this.f19429a;
                            }
                            eaVar2.a(ecVar, context4, dzVar);
                            return;
                        }
                        ec ecVar2 = ec.ACTIVITY;
                        if (ecVar2.f462a.equals(strOptString5)) {
                            eaVar = this.f459a;
                            context3 = this.f19429a;
                        } else {
                            ecVar2 = ec.PROVIDER;
                            if (ecVar2.f462a.equals(strOptString5)) {
                                eaVar = this.f459a;
                                context3 = this.f19429a;
                            } else {
                                context2 = this.f19429a;
                                str3 = this.f460a;
                                str4 = "A receive a incorrect message with unknown type " + strOptString5;
                            }
                        }
                        eaVar.a(ecVar2, context3, dzVar);
                        return;
                    }
                    context2 = this.f19429a;
                    str3 = this.f460a;
                    str4 = "A receive a incorrect message with empty type";
                    dw.a(context2, str3, PointerIconCompat.TYPE_TEXT, str4);
                    return;
                }
                dw.a(this.f19429a, this.f460a, PointerIconCompat.TYPE_TEXT, "A receive a incorrect message with incorrect package info" + strOptString3);
                return;
            } catch (JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                context = this.f19429a;
                str = this.f460a;
                str2 = "A meet a exception when receive the message";
            }
        }
        dw.a(context, str, PointerIconCompat.TYPE_TEXT, str2);
    }
}
