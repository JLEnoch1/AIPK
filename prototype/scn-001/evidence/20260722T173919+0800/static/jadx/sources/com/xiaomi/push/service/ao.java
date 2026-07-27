package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.hk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f19747a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f1036a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static WeakHashMap<Integer, ao> f1037a = new WeakHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f1038a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f1039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19748b;

    private ao(String str) {
        this.f1039a = str;
    }

    private static int a(String str) {
        if (Build.VERSION.SDK_INT < 24) {
            return -1;
        }
        try {
            return f19747a.getPackageManager().getPackageUid(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    private static NotificationManager a() {
        return (NotificationManager) f19747a.getSystemService(RemoteMessageConst.NOTIFICATION);
    }

    public static ao a(Context context, String str) {
        a(context);
        int iHashCode = str.hashCode();
        ao aoVar = f1037a.get(Integer.valueOf(iHashCode));
        if (aoVar != null) {
            return aoVar;
        }
        ao aoVar2 = new ao(str);
        f1037a.put(Integer.valueOf(iHashCode), aoVar2);
        return aoVar2;
    }

    private static <T> T a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return (T) obj.getClass().getMethod("getList", new Class[0]).invoke(obj, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Object a(List list) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = a("mipush|%s|%s", str2, "");
        return str.startsWith(strA) ? a("mipush_%s_%s", str2, str.replace(strA, "")) : str;
    }

    private static String a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    private static void a(Context context) {
        if (f19747a == null) {
            f19747a = context.getApplicationContext();
            NotificationManager notificationManagerA = a();
            Boolean bool = (Boolean) com.xiaomi.push.bh.a((Object) notificationManagerA, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            m726a("fwk is support.init:" + bool);
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            f1038a = zBooleanValue;
            if (zBooleanValue) {
                f1036a = com.xiaomi.push.bh.a((Object) notificationManagerA, "getService", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m726a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m148a("NMHelper:" + str);
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m727a() {
        if (com.xiaomi.push.l.m674a() && aq.a(f19747a).a(hk.NotificationBelongToAppSwitch.a(), true)) {
            return f1038a;
        }
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m728a(Context context) {
        a(context);
        return m727a();
    }

    private String b(String str) {
        return a(m727a() ? "mipush|%s|%s" : "mipush_%s_%s", this.f1039a, str);
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public NotificationChannel m729a(String str) {
        NotificationChannel notificationChannel = null;
        try {
            if (m727a()) {
                List<NotificationChannel> listM733a = m733a();
                if (listM733a != null) {
                    Iterator<NotificationChannel> it = listM733a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            NotificationChannel next = it.next();
                            if (str.equals(next.getId())) {
                                notificationChannel = next;
                                break;
                            }
                        }
                    }
                }
            } else {
                notificationChannel = a().getNotificationChannel(str);
            }
            break;
        } catch (Exception e) {
            m726a("getNotificationChannel error" + e);
        }
        return notificationChannel;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Context m730a() {
        return f19747a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m731a() {
        return this.f1039a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m732a(String str) {
        return TextUtils.isEmpty(str) ? b() : com.xiaomi.push.l.m674a() ? b(str) : str;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @TargetApi(26)
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    List<NotificationChannel> m733a() {
        String str;
        String str2 = this.f1039a;
        List<NotificationChannel> notificationChannels = null;
        try {
            if (m727a()) {
                int iA = a(str2);
                if (iA != -1) {
                    Object obj = f1036a;
                    Object[] objArr = {str2, Integer.valueOf(iA), Boolean.FALSE};
                    str = "mipush|%s|%s";
                    notificationChannels = (List) a(com.xiaomi.push.bh.a(obj, "getNotificationChannelsForPackage", objArr));
                } else {
                    str = null;
                }
            } else {
                notificationChannels = a().getNotificationChannels();
                str = "mipush_%s_%s";
            }
            if (!com.xiaomi.push.l.m674a() || notificationChannels == null) {
                return notificationChannels;
            }
            ArrayList arrayList = new ArrayList();
            String strA = a(str, str2, "");
            for (NotificationChannel notificationChannel : notificationChannels) {
                if (notificationChannel.getId().startsWith(strA)) {
                    arrayList.add(notificationChannel);
                }
            }
            return arrayList;
        } catch (Exception e) {
            m726a("getNotificationChannels error " + e);
            return notificationChannels;
        }
    }

    public void a(int i) {
        String str = this.f1039a;
        try {
            if (!m727a()) {
                a().cancel(i);
                return;
            }
            int iA = com.xiaomi.push.i.a();
            String packageName = m730a().getPackageName();
            if (Build.VERSION.SDK_INT >= 30) {
                com.xiaomi.push.bh.b(f1036a, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i), Integer.valueOf(iA));
            } else {
                com.xiaomi.push.bh.b(f1036a, "cancelNotificationWithTag", str, null, Integer.valueOf(i), Integer.valueOf(iA));
            }
            m726a("cancel succ:" + i);
        } catch (Exception e) {
            m726a("cancel error" + e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e A[Catch: Exception -> 0x0021, TRY_LEAVE, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0006, B:5:0x000e, B:7:0x0019, B:8:0x001e), top: B:12:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r6, android.app.Notification r7) {
        /*
            r5 = this;
            java.lang.String r0 = r5.f1039a
            android.app.NotificationManager r1 = a()
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L21
            boolean r3 = m727a()     // Catch: java.lang.Exception -> L21
            if (r3 == 0) goto L1e
            android.os.Bundle r3 = r7.extras     // Catch: java.lang.Exception -> L21
            java.lang.String r4 = "xmsf_target_package"
            r3.putString(r4, r0)     // Catch: java.lang.Exception -> L21
            r3 = 29
            if (r2 < r3) goto L1e
            r2 = 0
            defpackage.fr4.a(r1, r0, r2, r6, r7)     // Catch: java.lang.Exception -> L21
            goto L21
        L1e:
            r1.notify(r6, r7)     // Catch: java.lang.Exception -> L21
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ao.a(int, android.app.Notification):void");
    }

    @TargetApi(26)
    void a(NotificationChannel notificationChannel) {
        String str = this.f1039a;
        try {
            if (m727a()) {
                int iA = a(str);
                if (iA != -1) {
                    com.xiaomi.push.bh.b(f1036a, "createNotificationChannelsForPackage", str, Integer.valueOf(iA), a(Arrays.asList(notificationChannel)));
                }
            } else {
                a().createNotificationChannel(notificationChannel);
            }
        } catch (Exception e) {
            m726a("createNotificationChannel error" + e);
        }
    }

    void a(NotificationChannel notificationChannel, boolean z) {
        String str = this.f1039a;
        try {
            if (z) {
                int iA = a(str);
                if (iA != -1) {
                    com.xiaomi.push.bh.b(f1036a, "updateNotificationChannelForPackage", str, Integer.valueOf(iA), notificationChannel);
                }
            } else {
                a(notificationChannel);
            }
        } catch (Exception e) {
            m726a("updateNotificationChannel error " + e);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m734a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(b(""));
    }

    String b() {
        if (TextUtils.isEmpty(this.f19748b)) {
            this.f19748b = b("default");
        }
        return this.f19748b;
    }

    String b(String str, String str2) {
        return m727a() ? str : str2;
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public List<StatusBarNotification> m735b() {
        String str = this.f1039a;
        NotificationManager notificationManagerA = a();
        List<StatusBarNotification> list = null;
        try {
            if (m727a()) {
                int iA = com.xiaomi.push.i.a();
                if (iA != -1) {
                    list = (List) a(com.xiaomi.push.bh.a(f1036a, "getAppActiveNotifications", str, Integer.valueOf(iA)));
                }
            } else {
                StatusBarNotification[] activeNotifications = notificationManagerA.getActiveNotifications();
                boolean zM674a = com.xiaomi.push.l.m674a();
                if (activeNotifications != null && activeNotifications.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        for (StatusBarNotification statusBarNotification : activeNotifications) {
                            if (!zM674a || str.equals(ap.a(statusBarNotification.getNotification()))) {
                                arrayList.add(statusBarNotification);
                            }
                        }
                        list = arrayList;
                    } catch (Exception e) {
                        e = e;
                        list = arrayList;
                        m726a("getActiveNotifications error " + e);
                    }
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return list;
    }

    public String toString() {
        return "NotificationManagerHelper{" + this.f1039a + "}";
    }
}
