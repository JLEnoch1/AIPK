package com.netease.nimlib.mixpush.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b<T extends BroadcastReceiver> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<T> f15419a;

    private void b(Context context, String str, Class cls) {
        this.f15419a = new ArrayList();
        if (context == null) {
            return;
        }
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 64);
            if (listQueryBroadcastReceivers == null) {
                return;
            }
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.packageName.equals(context.getPackageName())) {
                    String str2 = resolveInfo.activityInfo.name;
                    if (cls.isAssignableFrom(Class.forName(str2))) {
                        this.f15419a.add((T) ((BroadcastReceiver) Class.forName(str2).newInstance()));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public T a(Context context, String str, Class cls) {
        if (this.f15419a == null) {
            b(context, str, cls);
        }
        if (this.f15419a.size() > 0) {
            return this.f15419a.get(0);
        }
        return null;
    }
}
