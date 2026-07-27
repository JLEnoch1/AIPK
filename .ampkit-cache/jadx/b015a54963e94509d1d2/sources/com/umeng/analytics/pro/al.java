package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes5.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18225a;
    private boolean e = false;
    private int d = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18227c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18226b = -1;

    public al(String str) {
        this.f18225a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            if (!this.f18225a.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                this.d = Integer.valueOf(this.f18225a).intValue();
                this.e = false;
                return;
            }
            String[] strArrSplit = this.f18225a.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (strArrSplit.length == 2) {
                this.f18226b = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                this.f18227c = iIntValue;
                if (this.f18226b < 1) {
                    this.f18226b = 1;
                }
                if (iIntValue > 24) {
                    this.f18227c = 24;
                }
            }
            this.e = true;
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i) {
        int i2;
        if (this.e) {
            int i3 = this.f18226b;
            if (i3 != -1 && (i2 = this.f18227c) != -1 && i >= i3 && i <= i2) {
                return true;
            }
        } else {
            int i4 = this.d;
            if (i4 != -1 && i == i4) {
                return true;
            }
        }
        return false;
    }
}
