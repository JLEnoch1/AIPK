package com.baidu.liantian.e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.liantian.b;
import com.baidu.liantian.g.e;
import com.baidu.liantian.g.i;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3937a;

    public a(Context context) {
        this.f3937a = context;
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        b.a();
        try {
            String str2 = e.b() + "p/1/r";
            b.a();
            String strA = i.a(this.f3937a, str2, str, false, false);
            if (TextUtils.isEmpty(strA)) {
                return false;
            }
            if (new JSONObject(strA).getInt("response") == 1) {
                return true;
            }
        } catch (Throwable unused) {
            e.a();
        }
        return false;
    }
}
