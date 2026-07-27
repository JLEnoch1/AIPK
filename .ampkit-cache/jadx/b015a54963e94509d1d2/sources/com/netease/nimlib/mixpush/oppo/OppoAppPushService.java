package com.netease.nimlib.mixpush.oppo;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.heytap.msp.push.service.DataMessageCallbackService;
import com.netease.nimlib.mixpush.c.d;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.mixpush.OppoAppPushMessageService;
import com.netease.nimlib.sdk.mixpush.OppoPushMessageService;
import defpackage.s70;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class OppoAppPushService extends DataMessageCallbackService {
    public static boolean alreadySearch = false;
    public static OppoAppPushMessageService delegate;

    private OppoAppPushMessageService searchService(Context context) {
        OppoAppPushMessageService oppoAppPushMessageService = delegate;
        if (oppoAppPushMessageService != null) {
            return oppoAppPushMessageService;
        }
        if (context == null || alreadySearch) {
            return null;
        }
        alreadySearch = true;
        Intent intent = new Intent("com.heytap.mcs.action.RECEIVE_MCS_MESSAGE");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 64);
            if (listQueryIntentServices == null) {
                return null;
            }
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                if (serviceInfo != null && serviceInfo.packageName.equals(context.getPackageName())) {
                    String str = resolveInfo.serviceInfo.name;
                    if (OppoPushMessageService.class.isAssignableFrom(Class.forName(str))) {
                        return (OppoAppPushMessageService) Class.forName(str).newInstance();
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.heytap.msp.push.service.DataMessageCallbackService, defpackage.bf1
    public void processMessage(Context context, s70 s70Var) {
        super.processMessage(context, s70Var);
        String strB = s70Var.b();
        HashMap map = new HashMap();
        String string = "0";
        if (w.b((CharSequence) strB)) {
            try {
                JSONObject jSONObject = new JSONObject(strB);
                string = jSONObject.getString("nim");
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (TextUtils.equals(string, "1")) {
            d.a(10).onNotificationClick(context, map);
            return;
        }
        OppoAppPushMessageService oppoAppPushMessageServiceSearchService = searchService(context);
        if (oppoAppPushMessageServiceSearchService != null) {
            oppoAppPushMessageServiceSearchService.processMessage(context, s70Var);
        }
    }
}
