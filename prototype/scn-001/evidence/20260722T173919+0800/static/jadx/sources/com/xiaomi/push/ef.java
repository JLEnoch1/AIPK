package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes5.dex */
class ef implements ed {
    ef() {
    }

    private void a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context != null) {
                String[] strArrSplit = str.split(HXBridgeUtil.SPLIT_MARK);
                if (strArrSplit.length > 0 && !TextUtils.isEmpty(strArrSplit[strArrSplit.length - 1])) {
                    String str2 = strArrSplit[strArrSplit.length - 1];
                    if (TextUtils.isEmpty(str2)) {
                        dw.a(context, com.umeng.analytics.pro.f.M, PointerIconCompat.TYPE_TEXT, "B get a incorrect message");
                        return;
                    }
                    String strDecode = Uri.decode(str2);
                    if (TextUtils.isEmpty(strDecode)) {
                        dw.a(context, com.umeng.analytics.pro.f.M, PointerIconCompat.TYPE_TEXT, "B get a incorrect message");
                        return;
                    }
                    String strB = dv.b(strDecode);
                    if (!TextUtils.isEmpty(strB)) {
                        dw.a(context, strB, 1007, "play with provider successfully");
                        return;
                    }
                }
            }
            dw.a(context, com.umeng.analytics.pro.f.M, PointerIconCompat.TYPE_TEXT, "B get a incorrect message");
        } catch (Exception e) {
            dw.a(context, com.umeng.analytics.pro.f.M, PointerIconCompat.TYPE_TEXT, "B meet a exception" + e.getMessage());
        }
    }

    private void b(Context context, dz dzVar) {
        String strB = dzVar.b();
        String strD = dzVar.d();
        int iA = dzVar.a();
        if (context == null || TextUtils.isEmpty(strB) || TextUtils.isEmpty(strD)) {
            if (TextUtils.isEmpty(strD)) {
                dw.a(context, com.umeng.analytics.pro.f.M, PointerIconCompat.TYPE_TEXT, "argument error");
                return;
            } else {
                dw.a(context, strD, PointerIconCompat.TYPE_TEXT, "argument error");
                return;
            }
        }
        if (!com.xiaomi.push.service.g.b(context, strB)) {
            dw.a(context, strD, 1003, "B is not ready");
            return;
        }
        dw.a(context, strD, 1002, "B is ready");
        dw.a(context, strD, 1004, "A is ready");
        String strA = dv.a(strD);
        try {
            if (TextUtils.isEmpty(strA)) {
                dw.a(context, strD, PointerIconCompat.TYPE_TEXT, "info is empty");
                return;
            }
            if (iA == 1 && !ea.m411a(context)) {
                dw.a(context, strD, PointerIconCompat.TYPE_TEXT, "A not in foreground");
                return;
            }
            String type = context.getContentResolver().getType(dv.a(strB, strA));
            if (TextUtils.isEmpty(type) || !com.taobao.agoo.a.a.b.JSON_SUCCESS.equals(type)) {
                dw.a(context, strD, PointerIconCompat.TYPE_TEXT, "A is fail to help B's provider");
            } else {
                dw.a(context, strD, 1005, "A is successful");
                dw.a(context, strD, 1006, "The job is finished");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            dw.a(context, strD, PointerIconCompat.TYPE_TEXT, "A meet a exception when help B's provider");
        }
    }

    @Override // com.xiaomi.push.ed
    public void a(Context context, Intent intent, String str) {
        a(context, str);
    }

    @Override // com.xiaomi.push.ed
    public void a(Context context, dz dzVar) {
        if (dzVar != null) {
            b(context, dzVar);
        } else {
            dw.a(context, com.umeng.analytics.pro.f.M, PointerIconCompat.TYPE_TEXT, "A receive incorrect message");
        }
    }
}
