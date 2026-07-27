package anetwork.channel.aidl.adapter;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import anet.channel.util.ALog;
import anetwork.channel.aidl.IRemoteNetworkGetter;
import anetwork.channel.aidl.NetworkService;
import anetwork.channel.config.NetworkConfigCenter;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile IRemoteNetworkGetter f1791a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile boolean f1792b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile boolean f1793c = false;
    static volatile CountDownLatch d;
    static Handler e = new Handler(Looper.getMainLooper());
    private static ServiceConnection f = new e();

    public static void a(Context context, boolean z) {
        if (f1791a == null && !f1792b) {
            a(context);
            if (f1792b || !z) {
                return;
            }
            try {
                synchronized (d.class) {
                    if (f1791a != null) {
                        return;
                    }
                    if (d == null) {
                        d = new CountDownLatch(1);
                    }
                    ALog.i("anet.RemoteGetter", "[initRemoteGetterAndWait]begin to wait", null, new Object[0]);
                    if (d.await(NetworkConfigCenter.getServiceBindWaitTime(), TimeUnit.SECONDS)) {
                        ALog.i("anet.RemoteGetter", "mServiceBindLock count down to 0", null, new Object[0]);
                    } else {
                        ALog.i("anet.RemoteGetter", "mServiceBindLock wait timeout", null, new Object[0]);
                    }
                }
            } catch (InterruptedException unused) {
                ALog.e("anet.RemoteGetter", "mServiceBindLock wait interrupt", null, new Object[0]);
            }
        }
    }

    public static IRemoteNetworkGetter a() {
        return f1791a;
    }

    private static void a(Context context) {
        if (ALog.isPrintLog(2)) {
            ALog.i("anet.RemoteGetter", "[asyncBindService] mContext:" + context + " bBindFailed:" + f1792b + " bBinding:" + f1793c, null, new Object[0]);
        }
        if (context == null || f1792b || f1793c) {
            return;
        }
        f1793c = true;
        Intent intent = new Intent(context, (Class<?>) NetworkService.class);
        intent.setAction(IRemoteNetworkGetter.class.getName());
        intent.addCategory("android.intent.category.DEFAULT");
        f1792b = !context.bindService(intent, f, 1);
        if (f1792b) {
            f1793c = false;
            ALog.e("anet.RemoteGetter", "[asyncBindService]ANet_Service start not success. ANet run with local mode!", null, new Object[0]);
        }
        e.postDelayed(new f(), ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
    }
}
