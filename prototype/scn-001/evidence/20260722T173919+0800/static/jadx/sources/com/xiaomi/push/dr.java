package com.xiaomi.push;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class dr extends dq {
    public dr(Context context, int i) {
        super(context, i);
    }

    @Override // com.xiaomi.push.dq
    /* JADX INFO: renamed from: a */
    public hh mo328a() {
        return hh.Storage;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return AgooConstants.REPORT_DUPLICATE_FAIL;
    }

    @Override // com.xiaomi.push.dq
    public String b() {
        return "ram:" + i.m573a() + Constants.ACCEPT_TIME_SEPARATOR_SP + "rom:" + i.m577b() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + "ramOriginal:" + i.m579c() + Constants.ACCEPT_TIME_SEPARATOR_SP + "romOriginal:" + i.d();
    }
}
