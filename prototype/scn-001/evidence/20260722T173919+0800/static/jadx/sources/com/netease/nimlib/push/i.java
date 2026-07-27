package com.netease.nimlib.push;

import android.content.Context;
import com.netease.nimlib.o.x;
import com.netease.nimlib.service.NimReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    public static void a(Context context) {
        b(context);
        x.a(context);
    }

    public static void b(Context context) {
        com.netease.nimlib.job.a.a().b(context.getApplicationContext());
        NimReceiver.b(context);
        com.netease.nimlib.push.net.a.c();
    }
}
