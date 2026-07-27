package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.AppOpsManager;
import android.app.FragmentManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ss.android.socialbase.appdownloader.view.DownloadHandleNotificationActivity;
import com.ss.android.socialbase.appdownloader.view.j;
import com.ss.android.socialbase.downloader.downloader.cw;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class if5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f22215a = "if5";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List<sr4> f22216b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static j f22217c;
    private static AlertDialog d;

    static class a implements DialogInterface.OnKeyListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4) {
                return false;
            }
            if (keyEvent.getAction() == 1) {
                if5.d(false);
            }
            return true;
        }
    }

    static class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if5.d(false);
        }
    }

    static class c implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f22218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ sr4 f22219b;

        c(Activity activity, sr4 sr4Var) {
            this.f22218a = activity;
            this.f22219b = sr4Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if5.f(this.f22218a, this.f22219b);
            dialogInterface.cancel();
            AlertDialog unused = if5.d = null;
        }
    }

    public static void b(int i) {
        if (Build.VERSION.SDK_INT < 33 || com.ss.android.socialbase.downloader.jy.j.j(i).xt("enable_target_34") <= 0 || e()) {
            return;
        }
        Context contextNd = cw.nd();
        try {
            Intent intent = new Intent(contextNd, (Class<?>) DownloadHandleNotificationActivity.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_REQUEST_PERMISSION");
            intent.addFlags(268435456);
            contextNd.startActivity(intent);
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.m.j.up(f22215a, "requestNotificationPermissionError2:".concat(String.valueOf(th)));
        }
    }

    public static synchronized void c(@NonNull Activity activity, @NonNull sr4 sr4Var) {
        if (sr4Var == null) {
            return;
        }
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    int iB = f65.b(cw.nd(), "tt_appdownloader_notification_request_title");
                    int iB2 = f65.b(cw.nd(), "tt_appdownloader_notification_request_message");
                    int iB3 = f65.b(cw.nd(), "tt_appdownloader_notification_request_btn_yes");
                    int iB4 = f65.b(cw.nd(), "tt_appdownloader_notification_request_btn_no");
                    f22216b.add(sr4Var);
                    AlertDialog alertDialog = d;
                    if (alertDialog == null || !alertDialog.isShowing()) {
                        d = new AlertDialog.Builder(activity).setTitle(iB).setMessage(iB2).setPositiveButton(iB3, new c(activity, sr4Var)).setNegativeButton(iB4, new b()).setOnKeyListener(new a()).setCancelable(false).show();
                    }
                    return;
                }
            } catch (Throwable th) {
                vl.j(th);
                d(false);
                return;
            }
        }
        sr4Var.xt();
    }

    public static synchronized void d(boolean z) {
        try {
            AlertDialog alertDialog = d;
            if (alertDialog != null) {
                alertDialog.cancel();
                d = null;
            }
            for (sr4 sr4Var : f22216b) {
                if (sr4Var != null) {
                    if (z) {
                        sr4Var.j();
                    } else {
                        sr4Var.xt();
                    }
                }
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static boolean e() {
        try {
            return g();
        } catch (Throwable th) {
            vl.j(th);
            return true;
        }
    }

    public static void f(@NonNull Activity activity, @NonNull sr4 sr4Var) {
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    FragmentManager fragmentManager = activity.getFragmentManager();
                    String str = f22215a;
                    j jVar = (j) fragmentManager.findFragmentByTag(str);
                    f22217c = jVar;
                    if (jVar == null) {
                        f22217c = new j();
                        fragmentManager.beginTransaction().add(f22217c, str).commitAllowingStateLoss();
                        try {
                            fragmentManager.executePendingTransactions();
                        } catch (Throwable th) {
                            vl.j(th);
                        }
                    }
                    f22217c.b();
                    return;
                }
            } catch (Throwable th2) {
                try {
                    vl.j(th2);
                    sr4Var.j();
                    return;
                } catch (Throwable th3) {
                    vl.j(th3);
                    return;
                }
            }
        }
        sr4Var.j();
    }

    private static boolean g() {
        Context contextNd = cw.nd();
        NotificationManager notificationManager = (NotificationManager) contextNd.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (Build.VERSION.SDK_INT >= 24) {
            return notificationManager.areNotificationsEnabled();
        }
        AppOpsManager appOpsManager = (AppOpsManager) contextNd.getSystemService("appops");
        ApplicationInfo applicationInfo = contextNd.getApplicationInfo();
        String packageName = contextNd.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }
}
