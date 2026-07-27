package com.netease.nimlib.sdk.mixpush;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import defpackage.s70;

/* JADX INFO: loaded from: classes4.dex */
public class OppoAppPushMessageService extends Service {
    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void processMessage(Context context, s70 s70Var) {
    }
}
