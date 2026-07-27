package com.xiaomi.push;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
public class en extends Notification.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19440a;

    public en(Context context) {
        super(context);
        this.f19440a = context;
    }

    public int a(Resources resources, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return resources.getIdentifier(str, str2, str3);
    }

    protected Context a() {
        return this.f19440a;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public en addExtras(Bundle bundle) {
        super.addExtras(bundle);
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public en setCustomContentView(RemoteViews remoteViews) {
        if (Build.VERSION.SDK_INT >= 24) {
            super.setCustomContentView(remoteViews);
        } else {
            super.setContent(remoteViews);
        }
        return this;
    }

    public en a(Map<String, String> map) {
        return this;
    }

    /* JADX INFO: renamed from: a */
    protected void mo418a() {
    }

    @Override // android.app.Notification.Builder
    public Notification build() {
        mo418a();
        return super.build();
    }
}
