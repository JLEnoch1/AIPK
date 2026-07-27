package com.netease.nimlib.mixpush.oppo;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.heytap.msp.push.service.CompatibleDataMessageCallbackService;
import com.netease.nimlib.log.b;
import com.netease.nimlib.mixpush.c.d;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.mixpush.OppoPushMessageService;
import defpackage.s70;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class OppoPushService extends CompatibleDataMessageCallbackService {
    public static boolean alreadySearch = false;
    public static OppoPushMessageService delegate;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        r0 = (com.netease.nimlib.sdk.mixpush.OppoPushMessageService) java.lang.Class.forName(r2).newInstance();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private OppoPushMessageService searchService(Context context) {
        OppoPushMessageService oppoPushMessageService = delegate;
        if (oppoPushMessageService != null) {
            return oppoPushMessageService;
        }
        OppoPushMessageService oppoPushMessageService2 = null;
        if (context == null || alreadySearch) {
            return null;
        }
        alreadySearch = true;
        Intent intent = new Intent("com.coloros.mcs.action.RECEIVE_MCS_MESSAGE");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 64);
            if (listQueryIntentServices != null) {
                Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ResolveInfo next = it.next();
                    ServiceInfo serviceInfo = next.serviceInfo;
                    if (serviceInfo != null && serviceInfo.packageName.equals(context.getPackageName())) {
                        String str = next.serviceInfo.name;
                        if (OppoPushMessageService.class.isAssignableFrom(Class.forName(str))) {
                            break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        delegate = oppoPushMessageService2;
        return oppoPushMessageService2;
    }

    @Override // com.heytap.msp.push.service.CompatibleDataMessageCallbackService, defpackage.bf1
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
            } catch (JSONException unused) {
                b.l("process message error. content is " + strB);
            }
        }
        if (TextUtils.equals(string, "1")) {
            d.a(10).onNotificationClick(context, map);
            return;
        }
        OppoPushMessageService oppoPushMessageServiceSearchService = searchService(context);
        if (oppoPushMessageServiceSearchService != null) {
            oppoPushMessageServiceSearchService.processMessage(context, s70Var);
        }
    }
}
