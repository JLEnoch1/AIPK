package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.notification.j;

/* JADX INFO: loaded from: classes5.dex */
public class ja5 extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f22990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22991c;
    private String d;
    private String e;

    public ja5(Context context, int i, String str, String str2, String str3, String str4) {
        super(i, str);
        this.d = str2;
        this.f22991c = str3;
        this.e = str4;
        Context applicationContext = context.getApplicationContext();
        this.f22989a = applicationContext;
        this.f22990b = applicationContext.getResources();
    }

    private RemoteViews a() {
        RemoteViews remoteViews = new RemoteViews(this.f22989a.getPackageName(), li5.h());
        try {
            if (wy4.x(this.f22989a)) {
                remoteViews.setInt(li5.k(), "setBackgroundColor", this.f22989a.getResources().getColor(li5.u()));
            }
        } catch (Throwable unused) {
        }
        return remoteViews;
    }

    private int b(int i) {
        return com.ss.android.socialbase.downloader.jy.j.j(i).xt("enable_notification_ui") > 0 ? li5.q() : li5.a();
    }

    private int c(int i, int i2) {
        if (com.ss.android.socialbase.downloader.jy.j.j(i2).xt("notification_opt_2") == 1) {
            return li5.e();
        }
        if (i == 1 || i == 4) {
            return li5.j();
        }
        if (i == 2) {
            return li5.p();
        }
        if (i == 3) {
            return li5.e();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020e A[PHI: r6 r21 r22
      0x020e: PHI (r6v14 com.ss.android.socialbase.downloader.up.j) = 
      (r6v10 com.ss.android.socialbase.downloader.up.j)
      (r6v10 com.ss.android.socialbase.downloader.up.j)
      (r6v10 com.ss.android.socialbase.downloader.up.j)
      (r6v24 com.ss.android.socialbase.downloader.up.j)
     binds: [B:97:0x029c, B:99:0x029f, B:100:0x02a1, B:70:0x0201] A[DONT_GENERATE, DONT_INLINE]
      0x020e: PHI (r21v8 com.ss.android.socialbase.downloader.jy.j) = 
      (r21v6 com.ss.android.socialbase.downloader.jy.j)
      (r21v6 com.ss.android.socialbase.downloader.jy.j)
      (r21v6 com.ss.android.socialbase.downloader.jy.j)
      (r21v12 com.ss.android.socialbase.downloader.jy.j)
     binds: [B:97:0x029c, B:99:0x029f, B:100:0x02a1, B:70:0x0201] A[DONT_GENERATE, DONT_INLINE]
      0x020e: PHI (r22v5 java.lang.Object) = (r22v2 java.lang.Object), (r22v2 java.lang.Object), (r22v2 java.lang.Object), (r22v7 java.lang.Object) binds: [B:97:0x029c, B:99:0x029f, B:100:0x02a1, B:70:0x0201] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.app.Notification d(defpackage.gz4 r25, com.ss.android.socialbase.downloader.up.j r26, boolean r27) {
        /*
            Method dump skipped, instruction units count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja5.d(gz4, com.ss.android.socialbase.downloader.up.j, boolean):android.app.Notification");
    }

    private PendingIntent e(String str, int i, int i2) {
        Pair<Intent, Boolean> pairT = a.T(this.f22989a, i2);
        Intent intent = (Intent) pairT.first;
        intent.setAction(str);
        intent.putExtra("extra_click_download_ids", i2);
        intent.putExtra("extra_click_download_type", i);
        intent.putExtra("extra_from_notification", true);
        return a.i(this.f22989a, pairT, i2);
    }

    private boolean f(com.ss.android.socialbase.downloader.up.j jVar, com.ss.android.socialbase.downloader.jy.j jVar2, cw cwVar) {
        return jVar != null && (jVar.j() == 1013 || jVar.j() == 1049) && cwVar != null && "application/vnd.android.package-archive".contains(cwVar.xw()) && jVar2.j("notification_text_opt", 0) == 1;
    }

    private NotificationCompat.Builder g() {
        String strK = a.L().K();
        if (Build.VERSION.SDK_INT < 26) {
            return new NotificationCompat.Builder(this.f22989a);
        }
        if (TextUtils.isEmpty(strK)) {
            strK = wy4.N(this.f22989a);
        }
        try {
            a.L().S();
            return new NotificationCompat.Builder(this.f22989a, strK);
        } catch (NoSuchMethodError unused) {
            return new NotificationCompat.Builder(this.f22989a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0235  */
    /* JADX WARN: Type inference failed for: r10v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.app.Notification h(com.ss.android.socialbase.downloader.up.j r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 1427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja5.h(com.ss.android.socialbase.downloader.up.j, boolean):android.app.Notification");
    }

    @Override // com.ss.android.socialbase.downloader.notification.j
    public void j(cw cwVar) {
        super.j(cwVar);
        this.d = cwVar.qv();
        this.f22991c = cwVar.tl();
        this.e = cwVar.h();
    }

    @Override // com.ss.android.socialbase.downloader.notification.j
    public void j(com.ss.android.socialbase.downloader.up.j jVar, boolean z) {
        if (this.f22989a == null) {
            return;
        }
        try {
            gz4 gz4VarM = a.L().m();
            if (gz4VarM != null) {
                this.j = d(gz4VarM, jVar, z);
            } else {
                this.j = h(jVar, z);
            }
            j(this.j);
        } catch (Exception e) {
            vl.j(e);
        }
    }
}
