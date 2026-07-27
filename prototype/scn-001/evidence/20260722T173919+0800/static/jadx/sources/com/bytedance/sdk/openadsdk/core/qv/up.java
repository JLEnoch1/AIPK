package com.bytedance.sdk.openadsdk.core.qv;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.agoo.a.a.b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up implements r {
    private cw j;

    public up(cw cwVar) {
        this.j = cwVar;
    }

    private String xt(String str, String str2, String str3, int i, String str4, String str5, int i2, String str6, String str7) {
        if (!this.j.j()) {
            return "enable_install_notification";
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if (rVarW != null && !rVarW.tl()) {
            return "isCanUseMessage";
        }
        if (i2 == 0) {
            return "enable_notification=0";
        }
        if (!com.bytedance.sdk.openadsdk.core.x.up.j().xt(v.getContext(), "android.permission.POST_NOTIFICATIONS")) {
            return "post_notifications_deny";
        }
        if (j(1440L, this.j.m(), this.j.up() * 1000)) {
            return null;
        }
        return "max_times_limit";
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r
    public boolean j(final String str, final String str2, final String str3, final int i, final String str4, String str5, int i2, final String str6, final String str7) {
        String strXt = xt(str, str2, str3, i, str4, str5, i2, str6, str7);
        if (TextUtils.isEmpty(strXt)) {
            com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.up.1
                @Override // java.lang.Runnable
                public void run() {
                    up.this.j(str, str2, str3, i, str4, str6, str7, "startUnInstallNotification");
                }
            }, this.j.r() * 1000);
            return true;
        }
        j(RemoteMessageConst.NOTIFICATION, str7, str4, "install", str3, "othershow", strXt, "failure");
        return false;
    }

    private String xt(String str, String str2, String str3, String str4, int i, String str5, String str6) {
        if (!this.j.xt()) {
            return "enable_action_notification=0";
        }
        if (i == 0) {
            return "enable_notification=0";
        }
        if (!com.bytedance.sdk.openadsdk.core.x.up.j().xt(v.getContext(), "android.permission.POST_NOTIFICATIONS")) {
            return "post_notifications_deny";
        }
        if (j(1440L, this.j.m(), this.j.up() * 1000)) {
            return null;
        }
        return "max_times_limit";
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r
    public boolean j(String str, String str2, String str3, String str4, int i, String str5, String str6) {
        String strXt = xt(str, str2, str3, str4, i, str5, str6);
        if (TextUtils.isEmpty(strXt)) {
            j(str, str2, str3, str3.hashCode(), str4, str5, str6, "pushUnActiveFromMarketMessage");
            return true;
        }
        j(RemoteMessageConst.NOTIFICATION, str6, str4, "open", str3, "othershow", strXt, "failure");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final String str, final String str2, final String str3, final int i, final String str4, final String str5, final String str6, final String str7) {
        com.bytedance.sdk.openadsdk.g.xt.j(str2).j(Bitmap.Config.ARGB_4444).cw(2).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.qv.up.2
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i2, String str8, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(qv<Bitmap> qvVar) {
                if (qvVar != null) {
                    Bitmap bitmapCw = qvVar.cw();
                    final Bitmap bitmapJ = up.j(bitmapCw, 10.0f);
                    if (bitmapCw != null) {
                        final boolean zCw = uf.cw(v.getContext(), str3);
                        String str8 = str6;
                        String str9 = str4;
                        String str10 = zCw ? "open" : "install";
                        up.j(RemoteMessageConst.NOTIFICATION, str8, str9, str10, str3, "othershow", str7 + HXBridgeUtil.UNDERLINE_STR + str3, b.JSON_SUCCESS);
                        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.up.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(str, str2, str4, "com.csj.install", i, zCw ? 1 : 2, bitmapJ, str3, str5, str6);
                            }
                        });
                    }
                }
            }
        }, 4);
    }

    public static void j(String str, String str2, String str3, final String str4, final String str5, String str6, final String str7, final String str8) {
        com.bytedance.sdk.openadsdk.core.jy.cw.j(str, str6, str2, str3, new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.qv.up.3
            @Override // com.bytedance.sdk.openadsdk.m.j.j
            public void j(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", str4);
                jSONObject2.put("installer_package_name", str5);
                if (!TextUtils.isEmpty(str7)) {
                    jSONObject2.put("detail_info", str7);
                }
                if (!TextUtils.isEmpty(str8)) {
                    jSONObject2.put("status", str8);
                }
                if (jSONObject != null) {
                    jSONObject.put("ad_extra_data", jSONObject2);
                }
            }
        });
    }

    public static Bitmap j(Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public boolean j(long j, int i, long j2) {
        int i2;
        try {
            Long lValueOf = -1L;
            try {
                lValueOf = Long.valueOf(60 * j * 1000);
                i2 = i;
            } catch (Exception e) {
                vl.xt("xgc_notification", "error", e.getMessage());
                i2 = -1;
            }
            if (lValueOf.longValue() >= 0 && i2 >= 0 && lValueOf.longValue() != 0 && i2 != 0) {
                String strJ = j();
                StringBuilder sb = new StringBuilder();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(strJ)) {
                    sb.append(jCurrentTimeMillis);
                    j(sb.toString());
                    return true;
                }
                String[] strArrSplit = strJ.split(HXBridgeUtil.UNDERLINE_STR);
                int length = strArrSplit.length;
                if (length < i2) {
                    if (jCurrentTimeMillis - Long.parseLong(strArrSplit[length - 1]) <= j2) {
                        return false;
                    }
                    for (String str : strArrSplit) {
                        sb.append(str);
                        sb.append(HXBridgeUtil.UNDERLINE_STR);
                    }
                    sb.append(jCurrentTimeMillis);
                    j(sb.toString());
                    return true;
                }
                int i3 = length - i2;
                if (jCurrentTimeMillis - Long.valueOf(Long.parseLong(strArrSplit[length + (-1)])).longValue() > j2 && jCurrentTimeMillis - Long.valueOf(Long.parseLong(strArrSplit[i3])).longValue() > lValueOf.longValue()) {
                    for (int i4 = i3; i4 < length; i4++) {
                        String str2 = strArrSplit[i4];
                        if (i4 != i3 && !TextUtils.isEmpty(str2)) {
                            sb.append(str2);
                            sb.append(HXBridgeUtil.UNDERLINE_STR);
                        }
                    }
                    sb.append(jCurrentTimeMillis);
                    j(sb.toString());
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            vl.j(e2);
            vl.xt("xgc_notification", "exception:" + e2.getMessage());
            return false;
        }
    }

    public static String j() {
        return com.bytedance.sdk.openadsdk.core.xt.j().xt("notification_a", "");
    }

    public static void j(String str) {
        com.bytedance.sdk.openadsdk.core.xt.j().j("notification_a", str);
    }
}
