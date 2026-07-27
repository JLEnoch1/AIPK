package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class ea {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ea f19427a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f454a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f455a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ee f456a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f457a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashMap<ec, ed> f458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19428b;

    private ea(Context context) {
        HashMap<ec, ed> map = new HashMap<>();
        this.f458a = map;
        this.f455a = context;
        map.put(ec.SERVICE_ACTION, new eg());
        this.f458a.put(ec.SERVICE_COMPONENT, new eh());
        this.f458a.put(ec.ACTIVITY, new dy());
        this.f458a.put(ec.PROVIDER, new ef());
    }

    public static ea a(Context context) {
        if (f19427a == null) {
            synchronized (ea.class) {
                if (f19427a == null) {
                    f19427a = new ea(context);
                }
            }
        }
        return f19427a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ec ecVar, Context context, dz dzVar) {
        this.f458a.get(ecVar).a(context, dzVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m411a(Context context) {
        return com.xiaomi.push.service.ac.m712a(context, context.getPackageName());
    }

    public int a() {
        return this.f454a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ee m412a() {
        return this.f456a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m413a() {
        return this.f457a;
    }

    public void a(int i) {
        this.f454a = i;
    }

    public void a(Context context, String str, int i, String str2, String str3) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            a(i);
            ai.a(this.f455a).a(new eb(this, str, context, str2, str3));
        } else {
            dw.a(context, "" + str, PointerIconCompat.TYPE_TEXT, "A receive a incorrect message");
        }
    }

    public void a(ec ecVar, Context context, Intent intent, String str) {
        if (ecVar != null) {
            this.f458a.get(ecVar).a(context, intent, str);
        } else {
            dw.a(context, "null", PointerIconCompat.TYPE_TEXT, "A receive a incorrect message with empty type");
        }
    }

    public void a(ee eeVar) {
        this.f456a = eeVar;
    }

    public void a(String str) {
        this.f457a = str;
    }

    public void a(String str, String str2, int i, ee eeVar) {
        a(str);
        b(str2);
        a(i);
        a(eeVar);
    }

    public String b() {
        return this.f19428b;
    }

    public void b(String str) {
        this.f19428b = str;
    }
}
