package com.aliyun.ams.emas.push;

import android.app.Notification;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.sdk.android.logger.ILog;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f3643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.aliyun.ams.emas.push.notification.a f3644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.aliyun.ams.emas.push.notification.b f3645c;
    final /* synthetic */ Context d;
    final /* synthetic */ IAgooPushCallback e;

    e(Map map, com.aliyun.ams.emas.push.notification.a aVar, com.aliyun.ams.emas.push.notification.b bVar, Context context, IAgooPushCallback iAgooPushCallback) {
        this.f3643a = map;
        this.f3644b = aVar;
        this.f3645c = bVar;
        this.d = context;
        this.e = iAgooPushCallback;
    }

    @Override // com.aliyun.ams.emas.push.g
    public void a(Notification notification, Notification notification2) {
        String str = (String) this.f3643a.get(AgooConstants.MESSAGE_BODY_EMAS_GROUP);
        if (!TextUtils.isEmpty(str)) {
            this.f3644b.m(str);
        }
        ILog iLog = h.importantLogger;
        iLog.d("push created notification" + this.f3644b.b());
        this.f3645c.a(this.d, notification, notification2, this.f3644b);
        iLog.d("push onNotificationShow " + this.f3644b.b());
        this.e.onNotificationShow(this.d, this.f3644b.b(), this.f3644b.c(), this.f3644b.e());
    }
}
