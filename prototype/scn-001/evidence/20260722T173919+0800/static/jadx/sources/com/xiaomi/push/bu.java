package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.ai;
import com.xiaomi.push.cg;

/* JADX INFO: loaded from: classes5.dex */
public class bu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile bu f19320a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f303a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cj f305a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ck f306a;
    private String e;
    private String f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final String f307a = "push_stat_sp";

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final String f308b = "upload_time";

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private final String f309c = "delete_time";
    private final String d = "check_time";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ai.a f304a = new bv(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ai.a f19321b = new bw(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ai.a f19322c = new bx(this);

    private bu(Context context) {
        this.f303a = context;
    }

    public static bu a(Context context) {
        if (f19320a == null) {
            synchronized (bu.class) {
                if (f19320a == null) {
                    f19320a = new bu(context);
                }
            }
        }
        return f19320a;
    }

    private boolean a() {
        return com.xiaomi.push.service.aq.a(this.f303a).a(hk.StatDataSwitch.a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        SharedPreferences.Editor editorEdit = this.f303a.getSharedPreferences("push_stat_sp", 0).edit();
        editorEdit.putLong(str, System.currentTimeMillis());
        r.a(editorEdit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return this.f303a.getDatabasePath(by.f311a).getAbsolutePath();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m271a() {
        return this.e;
    }

    public void a(cg.a aVar) {
        cg.a(this.f303a).a(aVar);
    }

    public void a(hj hjVar) {
        if (a() && com.xiaomi.push.service.bm.a(hjVar.e())) {
            a(cd.a(this.f303a, c(), hjVar));
        }
    }

    public void a(String str) {
        if (a() && !TextUtils.isEmpty(str)) {
            a(cl.a(this.f303a, str));
        }
    }

    public void a(String str, String str2, Boolean bool) {
        if (this.f305a != null) {
            if (bool.booleanValue()) {
                this.f305a.a(this.f303a, str2, str);
            } else {
                this.f305a.b(this.f303a, str2, str);
            }
        }
    }

    public String b() {
        return this.f;
    }
}
