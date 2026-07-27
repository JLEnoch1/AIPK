package com.bytedance.sdk.openadsdk.downloadnew;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.api.m;
import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.xy4;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes3.dex */
public final class cw implements Function<SparseArray<Object>, Object> {
    private static volatile cw j;
    private Function<SparseArray<Object>, Object> cw;
    private final Context xt;

    private cw(Context context) {
        this.xt = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map<java.lang.String, java.lang.Object> cw(java.util.Map<java.lang.String, java.lang.Object> r28) {
        /*
            Method dump skipped, instruction units count: 1348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.downloadnew.cw.cw(java.util.Map):java.util.Map");
    }

    public static cw j() {
        return j;
    }

    private Map<String, Object> xt(Map<String, Object> map) {
        String strConcat;
        String str;
        String str2;
        String str3;
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str4 = (String) map.get("install_app_name");
        Bitmap bitmap = (Bitmap) map.get("install_icon_bitmap");
        String str5 = (String) map.get("install_action_type");
        Object obj = map.get("install_click_type");
        String str6 = (String) map.get("install_package_name");
        String str7 = (String) map.get("install_tag");
        String str8 = (String) map.get("install_value");
        String str9 = (String) map.get("install_log_extra");
        int iIntValue = obj != null ? ((Integer) obj).intValue() : -1;
        Object obj2 = map.get("install_download_id");
        int iIntValue2 = obj2 != null ? ((Integer) obj2).intValue() : -1;
        Object obj3 = map.get("install_enable_target_34");
        boolean zBooleanValue = obj3 != null ? ((Boolean) obj3).booleanValue() : false;
        RemoteViews remoteViews = new RemoteViews(this.xt.getPackageName(), this.xt.getResources().getIdentifier("tt_install_notification_layout", ResIdentify.RES_TYPE_LAYOUT, this.xt.getPackageName()));
        int iJy = j.jy();
        int iVl = j.vl();
        int iWs = j.ws();
        int iAz = j.az();
        int iAv = j.av();
        if (iIntValue == 1) {
            strConcat = "打开".concat(String.valueOf(str4));
            str = "应用已安装完成";
            str2 = "去打开";
        } else {
            strConcat = "安装".concat(String.valueOf(str4));
            str = "应用已下载完成";
            str2 = "去安装";
        }
        String str10 = str;
        String str11 = strConcat;
        remoteViews.setTextViewText(iVl, str10);
        remoteViews.setTextViewText(iWs, str11);
        remoteViews.setTextViewText(iAz, str2);
        int iCh = j.ch();
        if (iCh == 0) {
            iCh = j.x();
        }
        int i = iCh;
        remoteViews.setImageViewIcon(iJy, Icon.createWithBitmap(bitmap));
        PendingIntent pendingIntentJ = j(str5, iIntValue, iIntValue2, zBooleanValue, str6, str7, str8, str9);
        remoteViews.setOnClickPendingIntent(iAv, pendingIntentJ);
        remoteViews.setOnClickPendingIntent(iAz, pendingIntentJ);
        String str12 = "csj_" + this.xt.getPackageName();
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel(str12, "csj_install", 4);
                notificationChannel.setShowBadge(true);
                notificationChannel.setBypassDnd(true);
                Context context = this.xt;
                str3 = RemoteMessageConst.NOTIFICATION;
                try {
                    ((NotificationManager) context.getSystemService(str3)).createNotificationChannel(notificationChannel);
                } catch (Throwable th) {
                    th = th;
                    m.j(th);
                }
            } else {
                str3 = RemoteMessageConst.NOTIFICATION;
            }
        } catch (Throwable th2) {
            th = th2;
            str3 = RemoteMessageConst.NOTIFICATION;
        }
        NotificationCompat.Builder builderJ = j(str12);
        builderJ.setStyle(new NotificationCompat.DecoratedCustomViewStyle()).setContentIntent(pendingIntentJ).setSmallIcon(i).setContentTitle(str10).setContentText(str11).setPriority(1).setDefaults(-1).setVisibility(1).setAutoCancel(true);
        Notification notificationBuild = builderJ.build();
        notificationBuild.contentView = remoteViews;
        map2.put(str3, notificationBuild);
        return map2;
    }

    public static cw j(Context context) {
        if (j == null) {
            synchronized (cw.class) {
                if (j == null) {
                    j = new cw(context);
                }
            }
        }
        return j;
    }

    public <T> T j(Class<T> cls, int i, Map<String, Object> map) {
        m.xt("xgc_dl", "api:".concat(String.valueOf(i)));
        if (i == 0) {
            if (this.cw != null) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, 0);
                sparseArray.put(0, map);
                return (T) this.cw.apply(sparseArray);
            }
            return (T) Boolean.FALSE;
        }
        if (i == 159) {
            if (map != null) {
                Object obj = map.get("n");
                if (obj instanceof Function) {
                    this.cw = (Function) obj;
                }
            }
            return null;
        }
        if (i == 161) {
            return (T) xt(map);
        }
        if (i == 155) {
            return (T) j((String) map.get("custom_authority"), (String) map.get("custom_file_path"));
        }
        if (i != 156) {
            return null;
        }
        return (T) j(map);
    }

    protected void j(Map<String, Object> map, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, Integer.valueOf(i));
        sparseArray.put(0, map);
        Function<SparseArray<Object>, Object> function = this.cw;
        if (function != null) {
            function.apply(sparseArray);
        }
    }

    private NotificationCompat.Builder j(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return new NotificationCompat.Builder(this.xt);
        }
        try {
            return new NotificationCompat.Builder(this.xt, str);
        } catch (NoSuchMethodError unused) {
            return new NotificationCompat.Builder(this.xt);
        }
    }

    private Map<String, Object> j(Map<String, Object> map) {
        Map<String, Object> map2;
        if (map == null || (map2 = (Map) map.get("params")) == null) {
            return null;
        }
        Map<String, Object> mapCw = cw(map2);
        Object obj = mapCw.get("remote_views");
        Object obj2 = mapCw.get("builder_content_type");
        int iIntValue = ((Integer) map2.get("notification_type")).intValue();
        String str = (String) map2.get("channel_id");
        int iIntValue2 = ((Integer) map2.get("download_status")).intValue();
        NotificationCompat.Builder builderJ = j(str);
        builderJ.setWhen(((Long) map2.get("first_time")).longValue());
        Object obj3 = map2.get("notification_group");
        if (obj3 != null && (obj3 instanceof String)) {
            builderJ.setGroup((String) obj3);
            builderJ.setGroupSummary(false);
        }
        builderJ.setStyle(new NotificationCompat.DecoratedCustomViewStyle());
        if (iIntValue == 1 || iIntValue == 4 || iIntValue == 2) {
            builderJ.setContentIntent((PendingIntent) mapCw.get("apa_click_content_intent"));
            builderJ.setAutoCancel(false);
        } else if (iIntValue == 3) {
            builderJ.setAutoCancel(true);
            if (iIntValue2 == -3) {
                Object obj4 = map2.get("auto_cancel");
                if ((obj4 instanceof Boolean) && ((Boolean) obj4).booleanValue()) {
                    builderJ.setAutoCancel(false);
                }
            }
            builderJ.setContentIntent((PendingIntent) mapCw.get("complete_click_content_intent"));
            builderJ.setDeleteIntent((PendingIntent) mapCw.get("hide_click_content_intent"));
        }
        if (iIntValue == 3 && iIntValue2 == -3 && (obj2 instanceof String)) {
            builderJ.setContentText((String) obj2);
        }
        Object obj5 = mapCw.get("builder_small_icon");
        if (obj5 instanceof Integer) {
            builderJ.setSmallIcon(((Integer) obj5).intValue());
        }
        Notification notificationBuild = builderJ.build();
        notificationBuild.contentView = (RemoteViews) obj;
        mapCw.put(RemoteMessageConst.NOTIFICATION, notificationBuild);
        return mapCw;
    }

    public static boolean xt(Context context) {
        TypedArray typedArrayObtainStyledAttributes;
        int color;
        if (context == null) {
            return false;
        }
        try {
            color = Color.parseColor("#7f0b0198");
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(j.cw(), new int[]{j.j(), j.xt()});
        } catch (Throwable unused) {
            typedArrayObtainStyledAttributes = null;
        }
        try {
            if (color == typedArrayObtainStyledAttributes.getColor(0, 0)) {
                try {
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable unused2) {
                }
                return true;
            }
        } catch (Throwable unused3) {
            if (typedArrayObtainStyledAttributes != null) {
            }
            return false;
        }
        try {
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable unused4) {
        }
        return false;
    }

    private boolean xt(Object obj) {
        return (obj instanceof Integer) && ((Integer) obj).intValue() >= 2;
    }

    private Pair<Intent, Boolean> j(Context context, long j2, boolean z) {
        if (z) {
            return new Pair<>(new Intent(context, (Class<?>) ApiDownloadHandleNotificationActivity.class), Boolean.TRUE);
        }
        return new Pair<>(new Intent(context, (Class<?>) ApiDownloadHandlerService.class), Boolean.FALSE);
    }

    private PendingIntent j(String str, int i, int i2, boolean z, String str2) {
        Pair<Intent, Boolean> pairJ = j(this.xt, i2, z);
        Intent intent = (Intent) pairJ.first;
        intent.setAction(str);
        intent.putExtra("extra_click_download_ids", i2);
        intent.putExtra("extra_click_download_type", i);
        intent.putExtra("extra_from_notification", true);
        intent.putExtra("extra_package_name", str2);
        return j(this.xt, pairJ, i2);
    }

    private PendingIntent j(String str, int i, int i2, boolean z, String str2, String str3, String str4, String str5) {
        Pair<Intent, Boolean> pairJ = j(this.xt, i2, z);
        Intent intent = (Intent) pairJ.first;
        intent.setAction(str);
        intent.putExtra("extra_click_download_ids", i2);
        intent.putExtra("extra_click_download_type", i);
        intent.putExtra("extra_from_notification", true);
        intent.putExtra("extra_package_name", str2);
        intent.putExtra("extra_tag", str3);
        intent.putExtra("extra_value", str4);
        intent.putExtra("extra_log_extra", str5);
        return j(this.xt, pairJ, i2);
    }

    private PendingIntent j(Context context, Pair<Intent, Boolean> pair, int i) {
        if (((Boolean) pair.second).booleanValue()) {
            return PendingIntent.getActivity(context, i, (Intent) pair.first, 201326592);
        }
        return PendingIntent.getService(context, i, (Intent) pair.first, 201326592);
    }

    private boolean j(Object obj) {
        return (obj instanceof Integer) && ((Integer) obj).intValue() > 0;
    }

    private int j(int i, boolean z) {
        if (z) {
            return j.x();
        }
        if (i == 1 || i == 4) {
            return j.f();
        }
        if (i == 2) {
            return j.v();
        }
        if (i == 3) {
            return j.x();
        }
        return 0;
    }

    public Uri j(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 24 && !TextUtils.isEmpty(str)) {
            return FileProvider.getUriForFile(this.xt, str, new File(str2));
        }
        return Uri.fromFile(new File(str2));
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        Map<String, Object> map;
        if (sparseArray == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        int iIntValue = valueSetK.intValue(-99999987);
        Class cls = (Class) valueSetK.objectValue(-99999985, Class.class);
        if (iIntValue == -99999986) {
            return xy4.a().e(10000, 3).k().sparseArray();
        }
        if (valueSetK.objectValue(0, Map.class) != null) {
            map = (Map) valueSetK.objectValue(0, Map.class);
        } else {
            map = new HashMap<>();
        }
        return j(cls, iIntValue, map);
    }
}
