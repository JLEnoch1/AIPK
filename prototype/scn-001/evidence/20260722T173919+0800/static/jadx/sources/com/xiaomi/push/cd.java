package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import com.aliyun.ams.emas.push.AgooMessageReceiver;
import com.taobao.accs.common.Constants;
import com.xiaomi.push.cg;

/* JADX INFO: loaded from: classes5.dex */
public class cd extends cg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19332a;

    public cd(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.f19332a = str2;
    }

    public static cd a(Context context, String str, hj hjVar) {
        byte[] bArrA = ip.a(hjVar);
        if (bArrA == null || bArrA.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put(AgooMessageReceiver.MESSAGE_ID, "");
        contentValues.put("messageItemId", hjVar.d());
        contentValues.put("messageItem", bArrA);
        contentValues.put(com.aliyun.ams.emas.push.notification.b.APP_ID, bu.a(context).b());
        contentValues.put(Constants.KEY_PACKAGE_NAME, bu.a(context).m271a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new cd(str, contentValues, "a job build to insert message to db");
    }
}
