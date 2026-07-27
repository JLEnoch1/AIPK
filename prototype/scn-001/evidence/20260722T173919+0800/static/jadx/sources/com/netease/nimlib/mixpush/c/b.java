package com.netease.nimlib.mixpush.c;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public interface b {
    boolean clearNotification(Context context);

    void onNotificationClick(Context context, Object obj);

    void onToken(String str);

    void register(Context context, String str, String str2, String str3);
}
