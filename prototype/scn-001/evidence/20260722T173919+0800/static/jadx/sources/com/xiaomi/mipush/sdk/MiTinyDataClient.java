package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xiaomi.push.hf;
import com.xiaomi.push.hj;
import com.xiaomi.push.hs;
import com.xiaomi.push.ie;
import com.xiaomi.push.service.bm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class MiTinyDataClient {
    public static final String PENDING_REASON_APPID = "com.xiaomi.xmpushsdk.tinydataPending.appId";
    public static final String PENDING_REASON_CHANNEL = "com.xiaomi.xmpushsdk.tinydataPending.channel";
    public static final String PENDING_REASON_INIT = "com.xiaomi.xmpushsdk.tinydataPending.init";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static volatile a f19202a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Context f191a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Boolean f193a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f194a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private C0663a f192a = new C0663a();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final ArrayList<hj> f195a = new ArrayList<>();

        /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a$a, reason: collision with other inner class name */
        public class C0663a {

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private ScheduledFuture<?> f198a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private ScheduledThreadPoolExecutor f199a = new ScheduledThreadPoolExecutor(1);

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            public final ArrayList<hj> f197a = new ArrayList<>();

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private final Runnable f196a = new aa(this);

            public C0663a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a() {
                if (this.f198a == null) {
                    this.f198a = this.f199a.scheduleAtFixedRate(this.f196a, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b() {
                hj hjVarRemove = this.f197a.remove(0);
                for (ie ieVar : bm.a(Arrays.asList(hjVarRemove), a.this.f191a.getPackageName(), b.m189a(a.this.f191a).m190a(), 30720)) {
                    com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification)." + hjVarRemove.d());
                    an.a(a.this.f191a).a(ieVar, hf.Notification, true, (hs) null);
                }
            }

            public void a(hj hjVar) {
                this.f199a.execute(new z(this, hjVar));
            }
        }

        public static a a() {
            if (f19202a == null) {
                synchronized (a.class) {
                    if (f19202a == null) {
                        f19202a = new a();
                    }
                }
            }
            return f19202a;
        }

        private void a(hj hjVar) {
            synchronized (this.f195a) {
                if (!this.f195a.contains(hjVar)) {
                    this.f195a.add(hjVar);
                    if (this.f195a.size() > 100) {
                        this.f195a.remove(0);
                    }
                }
            }
        }

        private boolean a(Context context) {
            if (!an.a(context).m182a()) {
                return true;
            }
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
                if (packageInfo == null) {
                    return false;
                }
                return packageInfo.versionCode >= 108;
            } catch (Exception unused) {
                return false;
            }
        }

        private boolean b(Context context) {
            return b.m189a(context).m190a() == null && !a(this.f191a);
        }

        private boolean b(hj hjVar) {
            if (bm.a(hjVar, false)) {
                return false;
            }
            if (!this.f193a.booleanValue()) {
                this.f192a.a(hjVar);
                return true;
            }
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem)." + hjVar.d());
            an.a(this.f191a).a(hjVar);
            return true;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public void m162a(Context context) {
            if (context == null) {
                com.xiaomi.channel.commonutils.logger.b.m148a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f191a = context;
            this.f193a = Boolean.valueOf(a(context));
            b(MiTinyDataClient.PENDING_REASON_INIT);
        }

        public synchronized void a(String str) {
            if (TextUtils.isEmpty(str)) {
                com.xiaomi.channel.commonutils.logger.b.m148a("channel is null, MiTinyDataClientImp.setChannel(String) failed.");
            } else {
                this.f194a = str;
                b(MiTinyDataClient.PENDING_REASON_CHANNEL);
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m163a() {
            return this.f191a != null;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public synchronized boolean m164a(hj hjVar) {
            String str;
            if (hjVar == null) {
                return false;
            }
            if (bm.a(hjVar, true)) {
                return false;
            }
            boolean z = TextUtils.isEmpty(hjVar.m513a()) && TextUtils.isEmpty(this.f194a);
            boolean z2 = !m163a();
            Context context = this.f191a;
            boolean z3 = context == null || b(context);
            if (!z2 && !z && !z3) {
                com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item immediately." + hjVar.d());
                if (TextUtils.isEmpty(hjVar.d())) {
                    hjVar.f(com.xiaomi.push.service.at.a());
                }
                if (TextUtils.isEmpty(hjVar.m513a())) {
                    hjVar.a(this.f194a);
                }
                if (TextUtils.isEmpty(hjVar.c())) {
                    hjVar.e(this.f191a.getPackageName());
                }
                if (hjVar.a() <= 0) {
                    hjVar.b(System.currentTimeMillis());
                }
                return b(hjVar);
            }
            if (z) {
                str = "MiTinyDataClient Pending " + hjVar.b() + " reason is " + MiTinyDataClient.PENDING_REASON_CHANNEL;
            } else {
                if (!z2) {
                    if (z3) {
                        str = "MiTinyDataClient Pending " + hjVar.b() + " reason is " + MiTinyDataClient.PENDING_REASON_APPID;
                    }
                    a(hjVar);
                    return true;
                }
                str = "MiTinyDataClient Pending " + hjVar.b() + " reason is " + MiTinyDataClient.PENDING_REASON_INIT;
            }
            com.xiaomi.channel.commonutils.logger.b.c(str);
            a(hjVar);
            return true;
        }

        public void b(String str) {
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.processPendingList(" + str + ")");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f195a) {
                arrayList.addAll(this.f195a);
                this.f195a.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m164a((hj) it.next());
            }
        }
    }

    public static void init(Context context, String str) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.m148a("context is null, MiTinyDataClient.init(Context, String) failed.");
            return;
        }
        a.a().m162a(context);
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("channel is null or empty, MiTinyDataClient.init(Context, String) failed.");
        } else {
            a.a().a(str);
        }
    }

    public static boolean upload(Context context, hj hjVar) {
        com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.upload " + hjVar.d());
        if (!a.a().m163a()) {
            a.a().m162a(context);
        }
        return a.a().m164a(hjVar);
    }

    public static boolean upload(Context context, String str, String str2, long j, String str3) {
        hj hjVar = new hj();
        hjVar.d(str);
        hjVar.c(str2);
        hjVar.a(j);
        hjVar.b(str3);
        hjVar.a(true);
        hjVar.a("push_sdk_channel");
        return upload(context, hjVar);
    }

    public static boolean upload(String str, String str2, long j, String str3) {
        hj hjVar = new hj();
        hjVar.d(str);
        hjVar.c(str2);
        hjVar.a(j);
        hjVar.b(str3);
        return a.a().m164a(hjVar);
    }
}
