package com.aliyun.ams.emas.push.a;

import android.app.NotificationManager;
import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f3634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List<Integer> f3635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap<String, List<com.aliyun.ams.emas.push.notification.a>> f3636c = new ConcurrentHashMap<>();

    private a() {
        f3635b = new ArrayList();
    }

    public static a a() {
        if (f3634a == null) {
            f3634a = new a();
        }
        return f3634a;
    }

    private void b() {
        ConcurrentHashMap<String, List<com.aliyun.ams.emas.push.notification.a>> concurrentHashMap = f3636c;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        try {
            Iterator<Map.Entry<String, List<com.aliyun.ams.emas.push.notification.a>>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                List<com.aliyun.ams.emas.push.notification.a> value = it.next().getValue();
                if (value != null) {
                    value.clear();
                }
            }
            f3636c.clear();
        } catch (Exception unused) {
        }
    }

    public void a(int i) {
        f3635b.add(Integer.valueOf(i));
    }

    public void a(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
        while (!f3635b.isEmpty()) {
            notificationManager.cancel(f3635b.get(r0.size() - 1).intValue());
            f3635b.remove(r0.size() - 1);
        }
        b();
    }

    public void a(String str, com.aliyun.ams.emas.push.notification.a aVar) {
        ConcurrentHashMap<String, List<com.aliyun.ams.emas.push.notification.a>> concurrentHashMap = f3636c;
        List<com.aliyun.ams.emas.push.notification.a> list = concurrentHashMap.get(str);
        if (list != null && !list.isEmpty()) {
            list.add(aVar);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        concurrentHashMap.put(str, arrayList);
    }

    public void a(String str) {
        ConcurrentHashMap<String, List<com.aliyun.ams.emas.push.notification.a>> concurrentHashMap = f3636c;
        List<com.aliyun.ams.emas.push.notification.a> list = concurrentHashMap.get(str);
        if (list != null) {
            list.clear();
            concurrentHashMap.remove(str);
        }
    }
}
