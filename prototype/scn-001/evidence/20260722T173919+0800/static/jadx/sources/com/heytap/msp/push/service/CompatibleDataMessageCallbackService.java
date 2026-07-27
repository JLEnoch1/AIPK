package com.heytap.msp.push.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import defpackage.bf1;
import defpackage.s70;
import defpackage.sw4;

/* JADX INFO: loaded from: classes4.dex */
public class CompatibleDataMessageCallbackService extends Service implements bf1 {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        sw4.a(getApplicationContext(), intent, this);
        return 2;
    }

    @Override // defpackage.bf1
    public void processMessage(Context context, s70 s70Var) {
    }
}
