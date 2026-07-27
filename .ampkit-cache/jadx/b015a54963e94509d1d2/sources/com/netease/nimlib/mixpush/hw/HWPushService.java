package com.netease.nimlib.mixpush.hw;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import com.netease.nimlib.c;
import com.netease.nimlib.log.b;
import com.netease.nimlib.mixpush.c.d;
import com.netease.nimlib.sdk.mixpush.HWPushMessageService;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class HWPushService extends HmsMessageService {
    private static final String TAG = "HWPushService";
    public static boolean alreadySearch = false;
    public static HWPushMessageService delegate;

    private static HWPushMessageService queryIntentService(String str, Context context) {
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        HWPushMessageService hWPushMessageService = null;
        try {
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 64);
            if (listQueryIntentServices == null) {
                return null;
            }
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                if (serviceInfo != null && serviceInfo.packageName.equals(context.getPackageName())) {
                    String str2 = resolveInfo.serviceInfo.name;
                    if (HWPushMessageService.class.isAssignableFrom(Class.forName(str2))) {
                        HWPushMessageService hWPushMessageService2 = (HWPushMessageService) Class.forName(str2).newInstance();
                        try {
                            hWPushMessageService2.onCreate(context);
                            return hWPushMessageService2;
                        } catch (Exception e) {
                            e = e;
                            hWPushMessageService = hWPushMessageService2;
                        }
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
        e.printStackTrace();
        return hWPushMessageService;
    }

    public static HWPushMessageService searchService(Context context) {
        HWPushMessageService hWPushMessageService = delegate;
        if (hWPushMessageService != null) {
            return hWPushMessageService;
        }
        if (context == null || alreadySearch) {
            return null;
        }
        alreadySearch = true;
        HWPushMessageService hWPushMessageServiceQueryIntentService = queryIntentService("com.netease.nimlib.mixpush.hw.action.MESSAGING_EVENT", context);
        if (hWPushMessageServiceQueryIntentService == null) {
            hWPushMessageServiceQueryIntentService = queryIntentService("com.huawei.push.action.MESSAGING_EVENT", context);
        }
        delegate = hWPushMessageServiceQueryIntentService;
        return hWPushMessageServiceQueryIntentService;
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onDeletedMessages() {
        b.l("HWPushService onDeletedMessages");
        HWPushMessageService hWPushMessageServiceSearchService = searchService(c.b());
        if (hWPushMessageServiceSearchService != null) {
            hWPushMessageServiceSearchService.onDeletedMessages();
        }
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        b.l("HWPushService onMessageReceived");
        HWPushMessageService hWPushMessageServiceSearchService = searchService(c.b());
        if (hWPushMessageServiceSearchService != null) {
            hWPushMessageServiceSearchService.onMessageReceived(remoteMessage);
        }
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageSent(String str) {
        b.l("HWPushService onMessageSent");
        HWPushMessageService hWPushMessageServiceSearchService = searchService(c.b());
        if (hWPushMessageServiceSearchService != null) {
            hWPushMessageServiceSearchService.onMessageSent(str);
        }
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onNewToken(String str) {
        b.l("HWPushService onNewToken");
        d.a(6).onToken(str);
        HWPushMessageService hWPushMessageServiceSearchService = searchService(c.b());
        if (hWPushMessageServiceSearchService != null) {
            hWPushMessageServiceSearchService.onNewToken(str);
        }
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onSendError(String str, Exception exc) {
        b.l("HWPushService onSendError");
        HWPushMessageService hWPushMessageServiceSearchService = searchService(c.b());
        if (hWPushMessageServiceSearchService != null) {
            hWPushMessageServiceSearchService.onSendError(str, exc);
        }
    }
}
