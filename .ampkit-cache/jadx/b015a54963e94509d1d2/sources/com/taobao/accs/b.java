package com.taobao.accs;

import android.app.Notification;
import com.taobao.accs.ChannelService;
import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: classes5.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ChannelService.KernelService f17909a;

    b(ChannelService.KernelService kernelService) {
        this.f17909a = kernelService;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ChannelService channelService = ChannelService.getInstance();
            int i = this.f17909a.f17902b.getPackageManager().getPackageInfo(this.f17909a.getPackageName(), 0).applicationInfo.icon;
            if (i != 0) {
                Notification.Builder builder = new Notification.Builder(this.f17909a.f17902b);
                builder.setSmallIcon(i);
                channelService.startForeground(9371, builder.build());
                Notification.Builder builder2 = new Notification.Builder(this.f17909a.f17902b);
                builder2.setSmallIcon(i);
                ChannelService.KernelService.f17901a.startForeground(9371, builder2.build());
                ChannelService.KernelService.f17901a.stopForeground(true);
            }
            ChannelService.KernelService.f17901a.stopSelf();
        } catch (Throwable th) {
            ALog.e("ChannelService", " onStartCommand run", th, new Object[0]);
        }
    }
}
