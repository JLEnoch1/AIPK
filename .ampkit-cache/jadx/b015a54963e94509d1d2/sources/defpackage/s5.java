package defpackage;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alibaba.sdk.android.push.CloudPushService;
import com.alibaba.sdk.android.push.CommonCallback;
import com.alibaba.sdk.android.push.noonesdk.PushInitConfig;
import com.alibaba.sdk.android.push.noonesdk.PushServiceFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes3.dex */
public class s5 implements s23 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k20 f26089a;

    class a implements CommonCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CloudPushService f26090a;

        a(CloudPushService cloudPushService) {
            this.f26090a = cloudPushService;
        }

        @Override // com.alibaba.sdk.android.push.CommonCallback
        public void onFailed(String str, String str2) {
            if (s5.this.f26089a != null) {
                s5.this.f26089a.onFailed(str, str2);
            }
        }

        @Override // com.alibaba.sdk.android.push.CommonCallback
        public void onSuccess(String str) {
            if (s5.this.f26089a != null) {
                s5.this.f26089a.a(str, this.f26090a.getDeviceId());
                Log.d("AliCloudPushService", "bind DeviceId:" + this.f26090a.getDeviceId());
            }
        }
    }

    private void d(Context context, String str, String str2) {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT < 26 || (notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION)) == null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel(str2, str, 4);
        notificationChannel.setDescription("通知管理中心");
        notificationChannel.enableLights(true);
        notificationChannel.setLightColor(-16711936);
        notificationChannel.enableVibration(true);
        notificationChannel.setShowBadge(true);
        notificationChannel.setLockscreenVisibility(1);
        notificationChannel.setVibrationPattern(new long[]{100, 200, 300, 400, 500, 400, 300, 200, 400});
        notificationManager.createNotificationChannel(notificationChannel);
    }

    private void e(@NonNull Context context, @NonNull String str) {
        PushServiceFactory.init(new PushInitConfig.Builder().application((Application) context).disableChannelProcess(false).disableChannelProcessHeartbeat(false).build());
        CloudPushService cloudPushService = PushServiceFactory.getCloudPushService();
        cloudPushService.register(context, new a(cloudPushService));
        d(context, "政采云通知管理中心", str);
        d(context, "IM消息", "zcy_im");
    }

    @Override // defpackage.s23
    public void a(k20 k20Var) {
        this.f26089a = k20Var;
    }

    @Override // defpackage.s23
    public void b(Context context) {
        e(context, "1");
    }
}
