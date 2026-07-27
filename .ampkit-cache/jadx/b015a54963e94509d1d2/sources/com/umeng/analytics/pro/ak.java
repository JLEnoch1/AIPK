package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<al> f18224b = new ArrayList<>();

    public ak(String str) {
        this.f18223a = "";
        this.f18223a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            if (!this.f18223a.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                String str = this.f18223a;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String strTrim = str.trim();
                if (this.f18224b != null) {
                    this.f18224b.add(new al(strTrim));
                    return;
                }
                return;
            }
            for (String str2 : this.f18223a.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                if (!TextUtils.isEmpty(str2)) {
                    String strTrim2 = str2.trim();
                    if (this.f18224b != null) {
                        this.f18224b.add(new al(strTrim2));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i) {
        try {
            ArrayList<al> arrayList = this.f18224b;
            if (arrayList == null) {
                return false;
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                al alVar = this.f18224b.get(i2);
                if (alVar != null && alVar.a(i)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
