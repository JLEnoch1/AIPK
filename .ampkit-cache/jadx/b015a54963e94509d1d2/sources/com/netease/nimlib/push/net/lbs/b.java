package com.netease.nimlib.push.net.lbs;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16023c;

    public b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iIndexOf = str.charAt(0) == '[' ? str.indexOf(93) + 1 : str.indexOf(58);
        if (iIndexOf < 0 || iIndexOf >= str.length()) {
            this.f16022b = str;
            return;
        }
        this.f16022b = str.substring(0, iIndexOf);
        try {
            this.f16023c = Integer.parseInt(str.substring(iIndexOf + 1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean a() {
        return !TextUtils.isEmpty(this.f16022b);
    }

    public String toString() {
        String str;
        if (!a()) {
            return "INVALID";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f16022b);
        if (this.f16023c > 0) {
            str = Constants.COLON_SEPARATOR + this.f16023c;
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    public b(String str, String str2, int i) {
        this.f16021a = str;
        this.f16022b = str2;
        this.f16023c = i;
    }
}
