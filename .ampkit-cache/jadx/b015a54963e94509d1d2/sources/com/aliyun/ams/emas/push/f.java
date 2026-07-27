package com.aliyun.ams.emas.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.sdk.android.error.ErrorCode;
import com.aliyun.ams.emas.push.notification.CPushMessage;
import com.taobao.accs.utl.ALog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3648c;
    private int d;
    private int e;
    private boolean f = false;

    public f(Context context) {
        this.f3646a = context;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public void b(CPushMessage cPushMessage) {
        if (cPushMessage == null || TextUtils.isEmpty(cPushMessage.getMessageId())) {
            ALog.e("MPS:CloudPushService", "message is null", new Object[0]);
            return;
        }
        if (this.f3646a == null) {
            ALog.e("MPS:CloudPushService", "context is null", new Object[0]);
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction(h.f3649a);
            intent.setClassName(this.f3646a.getPackageName(), MsgService.class.getName());
            intent.putExtra(AgooConstants.ACTION_TYPE, AgooConstants.MESSAGE_TYPE_DELETE);
            intent.putExtra("msgId", cPushMessage.getMessageId());
            intent.putExtra("extData", cPushMessage.getTraceInfo());
            this.f3646a.startService(intent);
        } catch (Throwable th) {
            ALog.e("MPS:CloudPushService", "Dismiss message event upload failed.", th, new Object[0]);
        }
    }

    public void a(int i, int i2, int i3, int i4, CommonCallback commonCallback) {
        ALog.d("MPS:CloudPushService", "setDoNotDisturb " + i + Constants.COLON_SEPARATOR + i2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i3 + Constants.COLON_SEPARATOR + i4, new Object[0]);
        if (i < 0 || i > 23 || i3 < 0 || i3 > 23 || i2 < 0 || i2 > 59 || i4 < 0 || i4 > 59) {
            if (commonCallback != null) {
                ErrorCode errorCode = com.taobao.agoo.a.INVALID_ARG;
                commonCallback.onFailed(errorCode.getCode(), errorCode.getMsg());
                return;
            }
            return;
        }
        this.f = true;
        this.f3647b = i;
        this.f3648c = i2;
        this.d = i3;
        this.e = i4;
        if (commonCallback != null) {
            commonCallback.onSuccess("");
        }
    }

    public boolean a() {
        if (!this.f) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        int i = (this.f3647b * 60) + this.f3648c;
        int i2 = (this.d * 60) + this.e;
        int i3 = (calendar.get(11) * 60) + calendar.get(12);
        return i <= i2 ? i3 >= i && i3 <= i2 : i3 >= i || i3 <= i2;
    }

    public void a(CPushMessage cPushMessage) {
        if (cPushMessage != null && !TextUtils.isEmpty(cPushMessage.getMessageId())) {
            if (this.f3646a == null) {
                ALog.e("MPS:CloudPushService", "context is null", new Object[0]);
                return;
            }
            try {
                Intent intent = new Intent();
                intent.setAction(h.f3649a);
                intent.setClassName(this.f3646a.getPackageName(), MsgService.class.getName());
                intent.putExtra(AgooConstants.ACTION_TYPE, AgooConstants.MESSAGE_TYPE_OPEN);
                intent.putExtra("msgId", cPushMessage.getMessageId());
                intent.putExtra("extData", cPushMessage.getTraceInfo());
                this.f3646a.startService(intent);
                return;
            } catch (Throwable th) {
                ALog.e("MPS:CloudPushService", "Click message event upload failed.", th, new Object[0]);
                return;
            }
        }
        ALog.e("MPS:CloudPushService", "message is null", new Object[0]);
    }
}
