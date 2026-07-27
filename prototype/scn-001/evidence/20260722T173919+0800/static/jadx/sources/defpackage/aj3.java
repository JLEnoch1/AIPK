package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import me.leolin.shortcutbadger.impl.AdwHomeBadger;
import me.leolin.shortcutbadger.impl.ApexHomeBadger;
import me.leolin.shortcutbadger.impl.DefaultBadger;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import me.leolin.shortcutbadger.impl.NovaHomeBadger;
import me.leolin.shortcutbadger.impl.SonyHomeBadger;
import me.leolin.shortcutbadger.impl.a;

/* JADX INFO: loaded from: classes5.dex */
public final class aj3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<Class<? extends uj>> f1296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Boolean f1297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1298c;
    private static uj d;
    private static ComponentName e;

    static {
        LinkedList linkedList = new LinkedList();
        f1296a = linkedList;
        f1298c = new Object();
        linkedList.add(AdwHomeBadger.class);
        linkedList.add(ApexHomeBadger.class);
        linkedList.add(DefaultBadger.class);
        linkedList.add(NewHtcHomeBadger.class);
        linkedList.add(NovaHomeBadger.class);
        linkedList.add(SonyHomeBadger.class);
        linkedList.add(vf.class);
        linkedList.add(le1.class);
        linkedList.add(yk2.class);
        linkedList.add(a.class);
        linkedList.add(vi4.class);
        linkedList.add(ua4.class);
        linkedList.add(fh4.class);
        linkedList.add(gq0.class);
    }

    public static boolean a(Context context, int i) {
        try {
            b(context, i);
            return true;
        } catch (ShortcutBadgeException e2) {
            if (!Log.isLoggable("ShortcutBadger", 3)) {
                return false;
            }
            Log.d("ShortcutBadger", "Unable to execute badge", e2);
            return false;
        }
    }

    public static void b(Context context, int i) throws ShortcutBadgeException {
        if (d == null && !c(context)) {
            throw new ShortcutBadgeException("No default launcher available");
        }
        try {
            d.b(context, e, i);
        } catch (Exception e2) {
            throw new ShortcutBadgeException("Unable to execute badge", e2);
        }
    }

    private static boolean c(Context context) {
        uj ujVarNewInstance;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage == null) {
            Log.e("ShortcutBadger", "Unable to find launch intent for package " + context.getPackageName());
            return false;
        }
        e = launchIntentForPackage.getComponent();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.packageName;
            Iterator<Class<? extends uj>> it2 = f1296a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                try {
                    ujVarNewInstance = it2.next().newInstance();
                } catch (Exception unused) {
                    ujVarNewInstance = null;
                }
                if (ujVarNewInstance != null && ujVarNewInstance.a().contains(str)) {
                    d = ujVarNewInstance;
                    break;
                }
            }
            if (d != null) {
                break;
            }
        }
        if (d != null) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        if (str2.equalsIgnoreCase("ZUK")) {
            d = new vi4();
            return true;
        }
        if (str2.equalsIgnoreCase("OPPO")) {
            d = new yk2();
            return true;
        }
        if (str2.equalsIgnoreCase("VIVO")) {
            d = new ua4();
            return true;
        }
        if (str2.equalsIgnoreCase("ZTE")) {
            d = new fh4();
            return true;
        }
        d = new DefaultBadger();
        return true;
    }

    public static boolean d(Context context) {
        if (f1297b == null) {
            synchronized (f1298c) {
                if (f1297b == null) {
                    String message = null;
                    for (int i = 0; i < 3; i++) {
                        try {
                            Log.i("ShortcutBadger", "Checking if platform supports badge counters, attempt " + String.format("%d/%d.", Integer.valueOf(i + 1), 3));
                            if (c(context)) {
                                d.b(context, e, 0);
                                f1297b = Boolean.TRUE;
                                Log.i("ShortcutBadger", "Badge counter is supported in this platform.");
                                break;
                            }
                            message = "Failed to initialize the badge counter.";
                        } catch (Exception e2) {
                            message = e2.getMessage();
                        }
                    }
                    if (f1297b == null) {
                        Log.w("ShortcutBadger", "Badge counter seems not supported for this platform: " + message);
                        f1297b = Boolean.FALSE;
                    }
                }
            }
        }
        return f1297b.booleanValue();
    }

    public static boolean e(Context context) {
        return a(context, 0);
    }
}
