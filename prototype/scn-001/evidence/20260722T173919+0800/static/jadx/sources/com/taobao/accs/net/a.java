package com.taobao.accs.net;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
public class a extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PendingIntent f17981c;
    private AlarmManager d;

    public a(Context context) {
        super(context);
        try {
            this.d = (AlarmManager) this.f17994a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        } catch (Throwable th) {
            ALog.e("AlarmHeartBeatMgr", "AlarmHeartBeatMgr", th, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.f
    protected void a(int i) {
        if (this.d == null) {
            this.d = (AlarmManager) this.f17994a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        }
        if (this.d == null) {
            ALog.e("AlarmHeartBeatMgr", "setInner null", new Object[0]);
            return;
        }
        if (this.f17981c == null) {
            Intent intent = new Intent();
            intent.setPackage(this.f17994a.getPackageName());
            intent.setAction(Constants.ACTION_COMMAND);
            intent.putExtra("command", 201);
            if (Build.VERSION.SDK_INT >= 23) {
                this.f17981c = PendingIntent.getBroadcast(this.f17994a, 0, intent, TTAdConstant.KEY_CLICK_AREA);
            } else {
                this.f17981c = PendingIntent.getBroadcast(this.f17994a, 0, intent, 0);
            }
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(13, i);
        this.d.set(0, calendar.getTimeInMillis(), this.f17981c);
    }
}
