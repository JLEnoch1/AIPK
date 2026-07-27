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
    */
    private Map<String, Object> cw(Map<String, Object> map) {
        boolean z;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Object obj;
        boolean z2;
        Object obj2;
        Object obj3;
        String str7;
        int i2;
        int i3;
        int i4;
        RemoteViews remoteViews = new RemoteViews(this.xt.getPackageName(), this.xt.getResources().getIdentifier("tt_adl_notification_layout", ResIdentify.RES_TYPE_LAYOUT, this.xt.getPackageName()));
        HashMap map2 = new HashMap();
        Object obj4 = map.get("csj_enable_target_34");
        boolean zBooleanValue = obj4 != null ? ((Boolean) obj4).booleanValue() : false;
        int iOq = j.oq();
        Object obj5 = map.get("notification_type");
        Object obj6 = map.get("notification_opt_2");
        int iCh = j.ch();
        int i5 = iCh != 0 ? iCh : 0;
        if ((obj5 instanceof Integer) && (obj6 instanceof Integer)) {
            int iJ = j(((Integer) obj5).intValue(), ((Integer) obj6).intValue() == 1);
            remoteViews.setImageViewResource(iOq, iJ);
            if (iJ != 0 && iCh == 0) {
                i5 = iJ;
            }
        }
        map2.put("builder_small_icon", Integer.valueOf(i5));
        Object obj7 = map.get("click_type");
        int iIntValue = obj7 instanceof Integer ? ((Integer) obj7).intValue() : 0;
        Object obj8 = map.get("click_download_id");
        int iIntValue2 = obj8 instanceof Integer ? ((Integer) obj8).intValue() : 0;
        int iG = j.g();
        boolean z3 = obj6 instanceof Integer;
        String str8 = null;
        if (!z3 || ((Integer) obj6).intValue() == 1) {
            z = z3;
            i = iG;
        } else {
            Object obj9 = map.get("action_click_btn");
            z = z3;
            i = iG;
            remoteViews.setOnClickPendingIntent(i, j(obj9 instanceof String ? (String) obj9 : null, iIntValue, iIntValue2, zBooleanValue, null));
        }
        Object obj10 = map.get("action_apa");
        if (obj10 instanceof String) {
            map2.put("apa_click_content_intent", j((String) obj10, iIntValue, iIntValue2, zBooleanValue, null));
        }
        Object obj11 = map.get("action_complete");
        if (obj11 instanceof String) {
            map2.put("complete_click_content_intent", j((String) obj11, iIntValue, iIntValue2, zBooleanValue, null));
        }
        Object obj12 = map.get("action_hide");
        if (obj12 instanceof String) {
            map2.put("hide_click_content_intent", j((String) obj12, iIntValue, iIntValue2, zBooleanValue, null));
        }
        Object obj13 = map.get("enable_notification_ui");
        if (j(obj13)) {
            remoteViews.setInt(i, "setBackgroundResource", j.tj());
            remoteViews.setTextColor(i, -1);
        }
        Object obj14 = map.get("show_title");
        if (obj14 == null) {
            obj14 = "未命名";
        }
        if (obj14 instanceof String) {
            remoteViews.setTextViewText(j.qv(), (String) obj14);
        }
        int iM = j(obj13) ? j.m() : j.up();
        remoteViews.setViewVisibility(i, 0);
        Object obj15 = map.get("percent");
        Object obj16 = map.get("indeterminate");
        if (obj15 != null && obj16 != null) {
            remoteViews.setProgressBar(iM, 100, ((Integer) obj15).intValue(), ((Boolean) obj16).booleanValue());
        }
        if (j(obj13)) {
            Object obj17 = map.get("bitmap");
            if (obj17 != null) {
                remoteViews.setInt(iOq, "setBackgroundColor", 0);
                remoteViews.setImageViewBitmap(iOq, (Bitmap) obj17);
            } else {
                remoteViews.setInt(iOq, "setBackgroundResource", j.tj());
            }
        }
        int iTl = j.tl();
        int iAe = j.ae();
        int iW = j.w();
        Object obj18 = map.get("is_bind_app");
        boolean z4 = (obj18 instanceof Boolean) && ((Boolean) obj18).booleanValue();
        int iIntValue3 = ((Integer) obj5).intValue();
        str = "";
        if (iIntValue3 == 1 || iIntValue3 == 4) {
            Object obj19 = map.get("download_size");
            str2 = obj19 instanceof String ? (String) obj19 : "";
            if (iIntValue3 == 1) {
                Object obj20 = map.get("download_status");
                if (obj20 instanceof Integer) {
                    if (((Integer) obj20).intValue() == 11) {
                        str3 = "处理中";
                    } else {
                        str = "正在下载";
                    }
                }
                remoteViews.setViewVisibility(iM, 0);
                remoteViews.setViewVisibility(iAe, 8);
                remoteViews.setViewVisibility(iTl, 0);
                remoteViews.setViewVisibility(i, !z4 ? 8 : 0);
                if (xt(obj13)) {
                    remoteViews.setViewVisibility(i, 8);
                }
                str4 = "暂停";
                str5 = null;
                str6 = str;
            } else {
                str3 = "准备中";
            }
            str = str3;
            remoteViews.setViewVisibility(iM, 0);
            remoteViews.setViewVisibility(iAe, 8);
            remoteViews.setViewVisibility(iTl, 0);
            remoteViews.setViewVisibility(i, !z4 ? 8 : 0);
            if (xt(obj13)) {
            }
            str4 = "暂停";
            str5 = null;
            str6 = str;
        } else {
            if (iIntValue3 == 2) {
                Object obj21 = map.get("download_size");
                str = obj21 instanceof String ? (String) obj21 : "";
                if (z) {
                    if (((Integer) obj6).intValue() != 1) {
                        i3 = 8;
                        remoteViews.setViewVisibility(iTl, 0);
                        i4 = xt(obj13) ? 0 : 8;
                    } else if (((Integer) obj15).intValue() >= ((Integer) map.get("progress_70")).intValue()) {
                        i4 = 0;
                        remoteViews.setViewVisibility(iM, 0);
                        iM = iTl;
                        i3 = 8;
                    } else {
                        remoteViews.setViewVisibility(iM, 8);
                        remoteViews.setViewVisibility(iTl, 8);
                        remoteViews.setViewVisibility(iAe, 0);
                        remoteViews.setViewVisibility(iW, 8);
                        str6 = "下载暂停中，点击继续。";
                        if (z4) {
                        }
                    }
                    remoteViews.setViewVisibility(iM, i4);
                    remoteViews.setViewVisibility(iAe, i3);
                    str6 = "暂停中";
                    if (z4) {
                    }
                } else {
                    str6 = "暂停中";
                    if (z4) {
                        str2 = str;
                        str = "继续";
                        remoteViews.setViewVisibility(i, 8);
                    } else {
                        remoteViews.setViewVisibility(i, 0);
                        if (xt(obj13)) {
                            Object obj22 = map.get("download_size");
                            if (obj22 instanceof String) {
                                str = (String) obj22;
                            }
                        }
                        str5 = null;
                        str2 = str;
                        str4 = "继续";
                    }
                }
            } else if (iIntValue3 == 3) {
                Object obj23 = map.get("download_status");
                boolean z5 = obj23 instanceof Integer;
                if (z5) {
                    obj = obj23;
                    int iIntValue4 = ((Integer) obj23).intValue();
                    z2 = z5;
                    Object obj24 = map.get("is_network_error");
                    Object obj25 = map.get("is_insufficient_space_error");
                    obj2 = "is_insufficient_space_error";
                    if (iIntValue4 == -1 || iIntValue4 == -4) {
                        if (xt(obj13) && iIntValue4 == -1 && (((obj24 instanceof Boolean) && ((Boolean) obj24).booleanValue()) || ((obj25 instanceof Boolean) && ((Boolean) obj25).booleanValue()))) {
                            Object obj26 = map.get("download_size");
                            if (obj26 instanceof String) {
                                str = (String) obj26;
                            }
                        }
                        remoteViews.setViewVisibility(iW, 8);
                        Object obj27 = map.get("is_error_code_insufficient_space_error");
                        Object obj28 = map.get("is_need_show_wait_net_text");
                        if ((obj27 instanceof Boolean) && ((Boolean) obj27).booleanValue()) {
                            str7 = "SdCard空间不足, 下载失败。";
                        } else if ((obj28 instanceof Boolean) && ((Boolean) obj28).booleanValue()) {
                            Object obj29 = map.get("is_wait_wifi");
                            str7 = (obj29 instanceof Boolean) && ((Boolean) obj29).booleanValue() ? "等待wifi开始下载" : "等待网络继续下载";
                        } else {
                            str7 = "下载失败。";
                        }
                        remoteViews.setViewVisibility(i, 8);
                        if (xt(obj13) && iIntValue4 == -1) {
                            Object obj30 = map.get("is_net_work_error");
                            if ((obj30 instanceof Boolean) && ((Boolean) obj30).booleanValue()) {
                                Object obj31 = map.get("is_wait_wifi_and_in_net");
                                if ((obj31 instanceof Boolean) && ((Boolean) obj31).booleanValue()) {
                                    str7 = "无Wi-Fi 已暂停";
                                    str2 = str;
                                    str = "继续";
                                } else {
                                    str7 = "下载异常，请检查网络";
                                }
                            } else if ((obj25 instanceof Boolean) && ((Boolean) obj25).booleanValue()) {
                                Object obj32 = map.get("download_size_diff");
                                if (obj32 instanceof String) {
                                    str7 = String.format("空间不足 还需%s", (String) obj32);
                                }
                            }
                        }
                        str2 = str;
                        i2 = 8;
                        str = "重新下载";
                        remoteViews.setViewVisibility(iM, i2);
                        remoteViews.setViewVisibility(iAe, 0);
                        remoteViews.setViewVisibility(iTl, i2);
                        obj3 = "is_network_error";
                    } else if (iIntValue4 == -3) {
                        Object obj33 = map.get("download_size");
                        str2 = obj33 instanceof String ? (String) obj33 : "";
                        Object obj34 = map.get("is_mime_apk");
                        if ((obj34 instanceof Boolean) && ((Boolean) obj34).booleanValue()) {
                            Object obj35 = map.get("is_apk_installed");
                            if ((obj35 instanceof Boolean) && ((Boolean) obj35).booleanValue()) {
                                str7 = "安装完成，点击打开。";
                                str = "打开";
                            } else {
                                str7 = "下载完成，点击安装。";
                                str = "安装";
                            }
                        } else {
                            Object obj36 = map.get("is_have_notification_click_callback");
                            str7 = ((obj36 instanceof Boolean) && ((Boolean) obj36).booleanValue()) ? "下载完成，点击打开。" : "下载完成";
                        }
                        String str9 = str;
                        if (((Integer) obj6).intValue() == 1) {
                            remoteViews.setTextViewText(i, str9);
                            remoteViews.setViewVisibility(iW, 8);
                        } else {
                            remoteViews.setViewVisibility(i, 8);
                        }
                        str8 = str7;
                        str = str9;
                    } else {
                        str2 = "";
                        str7 = str2;
                    }
                    i2 = 8;
                    remoteViews.setViewVisibility(iM, i2);
                    remoteViews.setViewVisibility(iAe, 0);
                    remoteViews.setViewVisibility(iTl, i2);
                    obj3 = "is_network_error";
                } else {
                    obj = obj23;
                    z2 = z5;
                    obj2 = "is_insufficient_space_error";
                    obj3 = "is_network_error";
                    str2 = "";
                    str7 = str2;
                }
                Object obj37 = map.get(obj3);
                Object obj38 = map.get(obj2);
                if (xt(obj13) && z2 && ((Integer) obj).intValue() == -1 && (((obj37 instanceof Boolean) && ((Boolean) obj37).booleanValue()) || ((obj38 instanceof Boolean) && ((Boolean) obj38).booleanValue()))) {
                    remoteViews.setViewVisibility(iM, 0);
                    remoteViews.setViewVisibility(iAe, 8);
                    remoteViews.setViewVisibility(iTl, 0);
                    Object obj39 = map.get("is_wait_wifi_and_in_net");
                    if ((obj39 instanceof Boolean) && ((Boolean) obj39).booleanValue()) {
                        remoteViews.setViewVisibility(i, 0);
                        Object obj40 = map.get("download_size");
                        str2 = obj40 instanceof String ? (String) obj40 : str2;
                    } else {
                        str6 = str7;
                        remoteViews.setViewVisibility(i, 8);
                    }
                }
                str6 = str7;
            } else {
                str5 = null;
                str6 = "";
                str4 = str6;
                str2 = str4;
            }
            str5 = str8;
            str4 = str;
        }
        remoteViews.setTextViewText(j.i(), str2);
        remoteViews.setTextViewText(j.mi(), str6);
        remoteViews.setTextViewText(iW, str2);
        remoteViews.setTextViewText(j.kt(), str6);
        if (TextUtils.isEmpty(str4)) {
            remoteViews.setViewVisibility(i, 8);
        } else {
            remoteViews.setTextViewText(i, str4);
        }
        try {
            if (xt(this.xt)) {
                remoteViews.setInt(j.r(), "setBackgroundColor", Color.parseColor("#fffafafa"));
            }
        } catch (Throwable unused) {
        }
        map2.put("remote_views", remoteViews);
        map2.put("builder_content_type", str5);
        return map2;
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
