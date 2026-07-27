package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.appdownloader.up.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.r;
import com.ss.android.socialbase.downloader.notification.j;
import java.util.HashMap;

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
    */
    private Notification d(gz4 gz4Var, com.ss.android.socialbase.downloader.up.j jVar, boolean z) {
        com.ss.android.socialbase.downloader.jy.j jVar2;
        int i;
        ja5 ja5Var;
        com.ss.android.socialbase.downloader.up.j jVar3;
        Object obj;
        Object obj2;
        int iUp = up();
        int iF = wy4.f(iUp);
        if (iF == 0) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("click_type", Integer.valueOf(iF));
        int iJ = j();
        map.put("click_download_id", Integer.valueOf(iJ));
        com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(iJ);
        long jXt = xt();
        long jCw = cw();
        int i2 = jCw > 0 ? (int) ((100 * jXt) / jCw) : 0;
        String strR = r();
        int iXt = jVarJ.xt("notification_opt_2");
        map.put("notification_opt_2", Integer.valueOf(iXt));
        if (iXt != 1) {
            map.put("action_click_btn", "android.ss.intent.action.DOWNLOAD_CLICK_BTN");
        }
        int iXt2 = jVarJ.xt("enable_notification_ui");
        map.put("enable_notification_ui", Integer.valueOf(iXt2));
        map.put("show_title", strR);
        map.put("percent", Integer.valueOf(i2));
        map.put("indeterminate", Boolean.valueOf(z));
        map.put("notification_type", Integer.valueOf(iF));
        String strK = a.L().K();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26 && TextUtils.isEmpty(strK)) {
            strK = wy4.N(this.f22989a);
        }
        map.put("channel_id", strK);
        map.put("download_status", Integer.valueOf(iUp));
        map.put("first_time", Long.valueOf(m()));
        if (i3 >= 24 && jVarJ.j("set_notification_group", 0) == 1) {
            map.put("notification_group", "com.ss.android.socialbase.APP_DOWNLOADER");
        }
        map.put("csj_enable_target_34", Boolean.valueOf(i3 >= 31 && com.ss.android.socialbase.downloader.jy.j.j(iJ).xt("enable_target_34") > 0));
        if (iXt2 > 0) {
            map.put("bitmap", cw.d().b(iJ));
        }
        if (iF == 1 || iF == 4) {
            jVar2 = jVarJ;
            map.put("download_size", wy4.o(jXt) + HXBridgeUtil.SPLIT_MARK + wy4.o(jCw));
            i = iF;
            if (i == 1) {
                map.put("download_status", Integer.valueOf(up()));
            }
            ja5Var = this;
            map.put("is_bind_app", Boolean.valueOf(wy4.F(ja5Var.e)));
        } else if (iF == 2) {
            map.put("download_size", wy4.o(jXt) + HXBridgeUtil.SPLIT_MARK + wy4.o(jCw));
            if (iXt == 1) {
                map.put("progress_70", Integer.valueOf(jVarJ.j("noti_progress_show_th", 70)));
            }
            map.put("is_bind_app", Boolean.valueOf(wy4.F(this.e)));
            if (!wy4.F(this.e) && iXt2 >= 2) {
                map.put("download_size", wy4.r(jXt, false) + HXBridgeUtil.SPLIT_MARK + wy4.r(jCw, false));
            }
            jVar2 = jVarJ;
            ja5Var = this;
            i = iF;
        } else if (iF == 3) {
            com.ss.android.socialbase.downloader.ae.cw cwVarTl = ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).tl(iJ);
            int iUp2 = up();
            map.put("download_status", Integer.valueOf(iUp2));
            if (iUp2 == -1 || iUp2 == -4) {
                jVar2 = jVarJ;
                boolean zG = m.g(jVar);
                boolean zTl = m.tl(jVar);
                map.put("is_network_error", Boolean.valueOf(zG));
                map.put("is_insufficient_space_error", Boolean.valueOf(zTl));
                if (iXt2 >= 2 && iUp2 == -1 && (zG || zTl)) {
                    map.put("download_size", wy4.o(jXt) + HXBridgeUtil.SPLIT_MARK + wy4.o(jCw));
                }
                jVar3 = jVar;
                if (jVar3 != null) {
                    obj = "download_size";
                    if (jVar.j() == 1006) {
                        map.put("is_error_code_insufficient_space_error", Boolean.TRUE);
                    }
                    if (iXt2 < 2 && iUp2 == -1 && zG) {
                        obj2 = "is_wait_wifi_and_in_net";
                        map.put(obj2, Boolean.valueOf(m.xt(jVar3, cwVarTl)));
                    } else {
                        obj2 = "is_wait_wifi_and_in_net";
                    }
                    boolean zG2 = m.g(jVar);
                    boolean zTl2 = m.tl(jVar);
                    map.put("is_network_error", Boolean.valueOf(zG2));
                    map.put("is_insufficient_space_error", Boolean.valueOf(zTl2));
                    if (iXt2 >= 2 && iUp2 == -1 && (zG2 || zTl2)) {
                        boolean zXt = m.xt(jVar3, cwVarTl);
                        map.put(obj2, Boolean.valueOf(zXt));
                        if (zXt) {
                            map.put(obj, wy4.r(jXt, false) + HXBridgeUtil.SPLIT_MARK + wy4.r(jCw, false));
                        }
                        ja5Var = this;
                        i = iF;
                    } else {
                        ja5Var = this;
                        i = iF;
                    }
                } else {
                    obj = "download_size";
                }
                if (f(jVar3, jVar2, cwVarTl)) {
                    jVar2 = jVar2;
                    map.put("is_need_show_wait_net_text", Boolean.TRUE);
                    map.put("is_wait_wifi", Boolean.valueOf(cwVarTl != null && cwVarTl.x()));
                } else {
                    jVar2 = jVar2;
                }
                if (iXt2 < 2) {
                    obj2 = "is_wait_wifi_and_in_net";
                    boolean zG22 = m.g(jVar);
                    boolean zTl22 = m.tl(jVar);
                    map.put("is_network_error", Boolean.valueOf(zG22));
                    map.put("is_insufficient_space_error", Boolean.valueOf(zTl22));
                    if (iXt2 >= 2) {
                        ja5Var = this;
                        i = iF;
                    }
                }
            } else if (iUp2 == -3) {
                map.put("download_size", wy4.o(jCw));
                if (cwVarTl == null || TextUtils.isEmpty(cwVarTl.xw())) {
                    jVar2 = jVarJ;
                } else {
                    jVar2 = jVarJ;
                    boolean z2 = cwVarTl.xw().equals("application/vnd.android.package-archive");
                    map.put("is_mime_apk", Boolean.valueOf(z2));
                    map.put("is_apk_installed", Boolean.valueOf(wy4.D(this.f22989a, cwVarTl, false)));
                    map.put("is_have_notification_click_callback", Boolean.valueOf(r.j().vl(iJ) == null));
                    jVar3 = jVar;
                    obj = "download_size";
                    obj2 = "is_wait_wifi_and_in_net";
                    boolean zG222 = m.g(jVar);
                    boolean zTl222 = m.tl(jVar);
                    map.put("is_network_error", Boolean.valueOf(zG222));
                    map.put("is_insufficient_space_error", Boolean.valueOf(zTl222));
                    if (iXt2 >= 2) {
                    }
                }
                map.put("is_mime_apk", Boolean.valueOf(z2));
                map.put("is_apk_installed", Boolean.valueOf(wy4.D(this.f22989a, cwVarTl, false)));
                map.put("is_have_notification_click_callback", Boolean.valueOf(r.j().vl(iJ) == null));
                jVar3 = jVar;
                obj = "download_size";
                obj2 = "is_wait_wifi_and_in_net";
                boolean zG2222 = m.g(jVar);
                boolean zTl2222 = m.tl(jVar);
                map.put("is_network_error", Boolean.valueOf(zG2222));
                map.put("is_insufficient_space_error", Boolean.valueOf(zTl2222));
                if (iXt2 >= 2) {
                }
            } else {
                jVar2 = jVarJ;
                obj = "download_size";
                obj2 = "is_wait_wifi_and_in_net";
                jVar3 = jVar;
                boolean zG22222 = m.g(jVar);
                boolean zTl22222 = m.tl(jVar);
                map.put("is_network_error", Boolean.valueOf(zG22222));
                map.put("is_insufficient_space_error", Boolean.valueOf(zTl22222));
                if (iXt2 >= 2) {
                }
            }
        } else {
            jVar2 = jVarJ;
            i = iF;
            ja5Var = this;
        }
        String str = "android.ss.intent.action.DOWNLOAD_CLICK_CONTENT";
        if (i == 1 || i == 4 || i == 2) {
            map.put("action_apa", "android.ss.intent.action.DOWNLOAD_CLICK_CONTENT");
        } else if (i == 3) {
            if (iUp != -1 && iUp != -4) {
                if (iUp == -3) {
                    map.put("auto_cancel", Boolean.valueOf(jVar2.j("notification_click_install_auto_cancel", 1) == 0));
                }
                str = "android.ss.intent.action.DOWNLOAD_OPEN";
            }
            map.put("action_complete", str);
            map.put("action_hide", "android.ss.intent.action.DOWNLOAD_HIDE");
        }
        Notification notification = (Notification) gz4Var.j(map).get(RemoteMessageConst.NOTIFICATION);
        ja5Var.j = notification;
        return notification;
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

    private boolean f(com.ss.android.socialbase.downloader.up.j jVar, com.ss.android.socialbase.downloader.jy.j jVar2, com.ss.android.socialbase.downloader.ae.cw cwVar) {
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
    */
    private Notification h(com.ss.android.socialbase.downloader.up.j jVar, boolean z) {
        boolean z2;
        long j;
        int i;
        NotificationCompat.Builder builder;
        String string;
        String string2;
        String str;
        String str2;
        com.ss.android.socialbase.downloader.up.j jVar2;
        String string3;
        String str3;
        String string4;
        int iN;
        int iH;
        String str4;
        int iH2;
        boolean z3;
        ?? r10;
        int iUp = up();
        int iF = wy4.f(iUp);
        if (iF == 0) {
            return null;
        }
        NotificationCompat.Builder builderG = g();
        builderG.setWhen(m());
        int iJ = j();
        com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(iJ);
        if (Build.VERSION.SDK_INT >= 24 && jVarJ.j("set_notification_group", 0) == 1) {
            builderG.setGroup("com.ss.android.socialbase.APP_DOWNLOADER");
            builderG.setGroupSummary(false);
        }
        int iS = li5.s();
        if (iS != 0) {
            builderG.setSmallIcon(iS);
            z2 = false;
        } else {
            z2 = true;
        }
        builderG.setStyle(new NotificationCompat.DecoratedCustomViewStyle());
        int iC = c(iF, iJ);
        if (z2 && iC != 0) {
            builderG.setSmallIcon(iC);
        }
        String str5 = "android.ss.intent.action.DOWNLOAD_CLICK_CONTENT";
        if (iF == 1 || iF == 4 || iF == 2) {
            builderG.setContentIntent(e("android.ss.intent.action.DOWNLOAD_CLICK_CONTENT", iF, iJ));
            builderG.setAutoCancel(false);
        } else if (iF == 3) {
            builderG.setAutoCancel(true);
            if (iUp != -1 && iUp != -4) {
                if (iUp == -3 && jVarJ.j("notification_click_install_auto_cancel", 1) == 0) {
                    builderG.setAutoCancel(false);
                }
                str5 = "android.ss.intent.action.DOWNLOAD_OPEN";
            }
            builderG.setContentIntent(e(str5, iF, iJ));
            builderG.setDeleteIntent(e("android.ss.intent.action.DOWNLOAD_HIDE", iF, iJ));
        }
        long jXt = xt();
        long jCw = cw();
        if (jCw > 0) {
            j = jXt;
            i = (int) ((100 * jXt) / jCw);
        } else {
            j = jXt;
            i = 0;
        }
        String strR = r();
        if (TextUtils.isEmpty(strR)) {
            strR = this.f22990b.getString(f65.h("tt_appdownloader_download_unknown_title"));
        }
        RemoteViews remoteViewsA = a();
        int iN2 = li5.n();
        if (com.ss.android.socialbase.downloader.jy.j.j(iJ).xt("notification_opt_2") != 1) {
            remoteViewsA.setOnClickPendingIntent(iN2, e("android.ss.intent.action.DOWNLOAD_CLICK_BTN", iF, iJ));
        }
        if (com.ss.android.socialbase.downloader.jy.j.j(iJ).xt("enable_notification_ui") > 0) {
            remoteViewsA.setInt(iN2, "setBackgroundResource", li5.l());
            remoteViewsA.setTextColor(iN2, -1);
        }
        remoteViewsA.setTextViewText(li5.i(), strR);
        int iB = b(iJ);
        remoteViewsA.setViewVisibility(iB, 0);
        remoteViewsA.setProgressBar(iB, 100, i, z);
        int iT = li5.t();
        if (iC != 0) {
            remoteViewsA.setImageViewResource(iT, iC);
        }
        if (com.ss.android.socialbase.downloader.jy.j.j(iJ).xt("enable_notification_ui") > 0) {
            Bitmap bitmapB = cw.d().b(iJ);
            if (bitmapB != null) {
                remoteViewsA.setInt(iT, "setBackgroundColor", 0);
                remoteViewsA.setImageViewBitmap(iT, bitmapB);
            } else {
                remoteViewsA.setInt(iT, "setBackgroundResource", li5.l());
            }
        }
        if (iF == 1 || iF == 4) {
            builder = builderG;
            String str6 = wy4.o(j) + HXBridgeUtil.SPLIT_MARK + wy4.o(jCw);
            string = this.f22989a.getResources().getString(iF == 1 ? up() == 11 ? f65.h("tt_appdownloader_notification_waiting_download_complete_handler") : f65.h("tt_appdownloader_notification_downloading") : f65.h("tt_appdownloader_notification_prepare"));
            string2 = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_download_pause"));
            remoteViewsA.setViewVisibility(b(iJ), 0);
            remoteViewsA.setViewVisibility(li5.f(), 8);
            remoteViewsA.setViewVisibility(li5.m(), 0);
            int iN3 = li5.n();
            if (wy4.F(this.e)) {
                remoteViewsA.setViewVisibility(iN3, 8);
            } else {
                remoteViewsA.setViewVisibility(iN3, 0);
            }
            if (jVarJ.xt("enable_notification_ui") >= 2) {
                remoteViewsA.setViewVisibility(iN3, 8);
            }
            str = str6;
        } else if (iF == 2) {
            str = wy4.o(j) + HXBridgeUtil.SPLIT_MARK + wy4.o(jCw);
            string = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_pausing"));
            string2 = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_download_resume"));
            if (jVarJ.xt("notification_opt_2") != 1) {
                z3 = false;
                z3 = false;
                remoteViewsA.setViewVisibility(li5.m(), 0);
                int iB2 = b(iJ);
                if (jVarJ.xt("enable_notification_ui") >= 2) {
                    remoteViewsA.setViewVisibility(iB2, 0);
                } else {
                    remoteViewsA.setViewVisibility(iB2, 8);
                }
            } else if (i >= jVarJ.j("noti_progress_show_th", 70)) {
                z3 = false;
                remoteViewsA.setViewVisibility(b(iJ), 0);
                remoteViewsA.setViewVisibility(li5.m(), 0);
            } else {
                r10 = 0;
                remoteViewsA.setViewVisibility(b(iJ), 8);
                remoteViewsA.setViewVisibility(li5.m(), 8);
                remoteViewsA.setViewVisibility(li5.f(), 0);
                remoteViewsA.setViewVisibility(li5.c(), 8);
                string = this.f22990b.getString(f65.h("tt_appdownloader_notification_download_continue"));
                iN = li5.n();
                if (wy4.F(this.e)) {
                    remoteViewsA.setViewVisibility(iN, r10);
                    if (jVarJ.xt("enable_notification_ui") >= 2) {
                        str = wy4.r(j, r10) + HXBridgeUtil.SPLIT_MARK + wy4.r(jCw, r10);
                    }
                    builder = builderG;
                } else {
                    builder = builderG;
                    remoteViewsA.setViewVisibility(iN, 8);
                }
            }
            remoteViewsA.setViewVisibility(li5.f(), 8);
            r10 = z3;
            iN = li5.n();
            if (wy4.F(this.e)) {
            }
        } else {
            long j2 = j;
            if (iF == 3) {
                com.ss.android.socialbase.downloader.ae.cw cwVarTl = ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).tl(iJ);
                String str7 = "";
                if (up() == -1 || up() == -4) {
                    if (jVarJ.xt("enable_notification_ui") >= 2 && up() == -1 && (m.g(jVar) || m.tl(jVar))) {
                        str2 = wy4.o(j2) + HXBridgeUtil.SPLIT_MARK + wy4.o(jCw);
                    } else {
                        str2 = str7;
                    }
                    remoteViewsA.setViewVisibility(li5.c(), 8);
                    jVar2 = jVar;
                    if (jVar2 != null) {
                        str7 = str2;
                        if (jVar.j() == 1006) {
                            string3 = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_download_space_failed"));
                        }
                        str3 = string3;
                        string4 = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_download_restart"));
                        remoteViewsA.setViewVisibility(li5.n(), 8);
                        if (jVarJ.xt("enable_notification_ui") >= 2 || up() != -1) {
                            builder = builderG;
                            string = str3;
                            string2 = string4;
                            remoteViewsA.setViewVisibility(b(iJ), 8);
                            remoteViewsA.setViewVisibility(li5.f(), 0);
                            remoteViewsA.setViewVisibility(li5.m(), 8);
                            if (jVarJ.xt("enable_notification_ui") < 2 && up() == -1 && (m.g(jVar) || m.tl(jVar))) {
                                remoteViewsA.setViewVisibility(b(iJ), 0);
                                remoteViewsA.setViewVisibility(li5.f(), 8);
                                remoteViewsA.setViewVisibility(li5.m(), 0);
                                int iN4 = li5.n();
                                if (m.xt(jVar2, cwVarTl)) {
                                    remoteViewsA.setViewVisibility(iN4, 0);
                                    str = wy4.r(j2, false) + HXBridgeUtil.SPLIT_MARK + wy4.r(jCw, false);
                                } else {
                                    iN = iN4;
                                    str = str7;
                                    remoteViewsA.setViewVisibility(iN, 8);
                                }
                            } else {
                                str = str7;
                            }
                        } else if (m.g(jVar)) {
                            if (m.xt(jVar2, cwVarTl)) {
                                string = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_no_wifi_and_in_net"));
                                string2 = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_download_resume"));
                                builder = builderG;
                            } else {
                                builder = builderG;
                                string = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_no_internet_error"));
                                string2 = string4;
                            }
                            remoteViewsA.setViewVisibility(b(iJ), 8);
                            remoteViewsA.setViewVisibility(li5.f(), 0);
                            remoteViewsA.setViewVisibility(li5.m(), 8);
                            if (jVarJ.xt("enable_notification_ui") < 2) {
                                str = str7;
                            }
                        } else {
                            if (m.tl(jVar)) {
                                builder = builderG;
                                string = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_insufficient_space_error"), wy4.M(jCw - j2));
                            }
                            string2 = string4;
                            remoteViewsA.setViewVisibility(b(iJ), 8);
                            remoteViewsA.setViewVisibility(li5.f(), 0);
                            remoteViewsA.setViewVisibility(li5.m(), 8);
                            if (jVarJ.xt("enable_notification_ui") < 2) {
                            }
                        }
                    } else {
                        str7 = str2;
                    }
                    if (f(jVar2, jVarJ, cwVarTl)) {
                        string3 = this.f22989a.getResources().getString(cwVarTl != null && cwVarTl.x() ? f65.h("tt_appdownloader_notification_download_waiting_wifi") : f65.h("tt_appdownloader_notification_download_waiting_net"));
                    } else {
                        string3 = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_download_failed"));
                    }
                    str3 = string3;
                    string4 = this.f22989a.getResources().getString(f65.h("tt_appdownloader_notification_download_restart"));
                    remoteViewsA.setViewVisibility(li5.n(), 8);
                    if (jVarJ.xt("enable_notification_ui") >= 2) {
                        builder = builderG;
                        string = str3;
                        string2 = string4;
                        remoteViewsA.setViewVisibility(b(iJ), 8);
                        remoteViewsA.setViewVisibility(li5.f(), 0);
                        remoteViewsA.setViewVisibility(li5.m(), 8);
                        if (jVarJ.xt("enable_notification_ui") < 2) {
                        }
                    }
                } else if (up() == -3) {
                    String strO = wy4.o(jCw);
                    if (cwVarTl == null || TextUtils.isEmpty(cwVarTl.xw()) || !cwVarTl.xw().equals("application/vnd.android.package-archive")) {
                        iH = f65.h("tt_appdownloader_notification_download_complete_without_install");
                        if (r.j().vl(iJ) != null) {
                            iH = f65.h("tt_appdownloader_notification_download_complete_open");
                        }
                        str4 = strO;
                        iH2 = 0;
                    } else {
                        if (wy4.D(this.f22989a, cwVarTl, false)) {
                            iH = f65.h("tt_appdownloader_notification_install_finished_open");
                            iH2 = f65.h("tt_appdownloader_notification_download_open");
                        } else {
                            iH = f65.h("tt_appdownloader_notification_download_complete_with_install");
                            iH2 = f65.h("tt_appdownloader_notification_download_install");
                        }
                        str4 = strO;
                    }
                    String string5 = this.f22990b.getString(iH);
                    builderG.setContentText(string5);
                    String string6 = iH2 != 0 ? this.f22990b.getString(iH2) : str7;
                    if (jVarJ.xt("notification_opt_2") == 1) {
                        remoteViewsA.setTextViewText(li5.n(), string6);
                        remoteViewsA.setViewVisibility(li5.c(), 8);
                    } else {
                        remoteViewsA.setViewVisibility(li5.n(), 8);
                    }
                    builder = builderG;
                    string2 = string6;
                    str7 = str4;
                    string = string5;
                    jVar2 = jVar;
                    remoteViewsA.setViewVisibility(b(iJ), 8);
                    remoteViewsA.setViewVisibility(li5.f(), 0);
                    remoteViewsA.setViewVisibility(li5.m(), 8);
                    if (jVarJ.xt("enable_notification_ui") < 2) {
                    }
                } else {
                    jVar2 = jVar;
                    builder = builderG;
                    string2 = str7;
                    string = string2;
                    remoteViewsA.setViewVisibility(b(iJ), 8);
                    remoteViewsA.setViewVisibility(li5.f(), 0);
                    remoteViewsA.setViewVisibility(li5.m(), 8);
                    if (jVarJ.xt("enable_notification_ui") < 2) {
                    }
                }
            } else {
                builder = builderG;
                str = "";
                string2 = str;
                string = string2;
            }
        }
        remoteViewsA.setTextViewText(li5.v(), str);
        remoteViewsA.setTextViewText(li5.b(), string);
        remoteViewsA.setTextViewText(li5.c(), str);
        remoteViewsA.setTextViewText(li5.g(), string);
        int iN5 = li5.n();
        if (TextUtils.isEmpty(string2)) {
            remoteViewsA.setViewVisibility(iN5, 8);
        } else {
            remoteViewsA.setTextViewText(iN5, string2);
        }
        Notification notificationBuild = builder.build();
        notificationBuild.contentView = remoteViewsA;
        return notificationBuild;
    }

    @Override // com.ss.android.socialbase.downloader.notification.j
    public void j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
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
