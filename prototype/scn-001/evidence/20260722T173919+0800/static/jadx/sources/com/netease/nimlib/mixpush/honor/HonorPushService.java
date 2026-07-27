package com.netease.nimlib.mixpush.honor;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.hihonor.push.sdk.HonorMessageService;
import com.netease.nimlib.c;
import com.netease.nimlib.log.b;
import com.netease.nimlib.mixpush.c.d;
import com.netease.nimlib.sdk.mixpush.HonorPushMessageService;
import defpackage.yd1;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class HonorPushService extends HonorMessageService {
    protected static final String ACTION = "com.hihonor.push.action.MESSAGING_EVENT";
    private static final String TAG = "HonorPushService";
    public static boolean alreadySearch = false;
    public static HonorPushMessageService delegate;

    private static HonorPushMessageService queryIntentService(String str, Context context) {
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        HonorPushMessageService honorPushMessageService = null;
        try {
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 64);
            if (listQueryIntentServices == null) {
                return null;
            }
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                if (serviceInfo != null && serviceInfo.packageName.equals(context.getPackageName())) {
                    String str2 = resolveInfo.serviceInfo.name;
                    if (HonorPushMessageService.class.isAssignableFrom(Class.forName(str2))) {
                        HonorPushMessageService honorPushMessageService2 = (HonorPushMessageService) Class.forName(str2).newInstance();
                        try {
                            honorPushMessageService2.onCreate(context);
                            return honorPushMessageService2;
                        } catch (Throwable th) {
                            th = th;
                            honorPushMessageService = honorPushMessageService2;
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
        th.printStackTrace();
        return honorPushMessageService;
    }

    public static HonorPushMessageService searchService(Context context) {
        HonorPushMessageService honorPushMessageService = delegate;
        if (honorPushMessageService != null) {
            return honorPushMessageService;
        }
        if (context == null || alreadySearch) {
            return null;
        }
        alreadySearch = true;
        HonorPushMessageService honorPushMessageServiceQueryIntentService = queryIntentService(HonorPushMessageService.ACTION, context);
        delegate = honorPushMessageServiceQueryIntentService;
        return honorPushMessageServiceQueryIntentService;
    }

    @Override // com.hihonor.push.sdk.HonorMessageService
    public void onMessageReceived(yd1 yd1Var) {
        b.l("HonorPushService onMessageReceived");
        HonorPushMessageService honorPushMessageServiceSearchService = searchService(c.b());
        if (honorPushMessageServiceSearchService != null) {
            honorPushMessageServiceSearchService.onMessageReceived(yd1Var);
        }
    }

    @Override // com.hihonor.push.sdk.HonorMessageService
    public void onNewToken(String str) {
        b.l("HonorPushService onNewToken");
        d.a(11).onToken(str);
        HonorPushMessageService honorPushMessageServiceSearchService = searchService(c.b());
        if (honorPushMessageServiceSearchService != null) {
            honorPushMessageServiceSearchService.onNewToken(str);
        }
    }
}
