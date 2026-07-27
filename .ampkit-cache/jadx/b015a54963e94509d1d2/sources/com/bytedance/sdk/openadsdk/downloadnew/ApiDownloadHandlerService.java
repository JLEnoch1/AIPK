package com.bytedance.sdk.openadsdk.downloadnew;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.umeng.analytics.pro.bt;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ApiDownloadHandlerService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        cw cwVarJ = cw.j();
        if (cwVarJ != null) {
            HashMap map = new HashMap();
            map.put("s", this);
            cwVarJ.j(map, 157);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        cw cwVarJ = cw.j();
        if (cwVarJ != null) {
            HashMap map = new HashMap();
            map.put(bt.aA, intent);
            map.put(bt.aD, this);
            cwVarJ.j(map, 158);
        }
        stopSelf();
        return 2;
    }
}
