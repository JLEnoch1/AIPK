package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.en;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class aj {
    abstract en a(Context context, int i, String str, Map<String, String> map);

    abstract void a(Map<String, String> map, int i, Notification notification);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    abstract boolean m720a(Context context, int i, String str, Map<String, String> map);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    abstract boolean m721a(Map<String, String> map, int i, Notification notification);
}
