package com.haoge.easyandroid.easy;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import defpackage.ce0;
import defpackage.e31;
import defpackage.e43;
import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;
import defpackage.xr2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class EasyPermissions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s31<? super String, ? super e43, Boolean> f11939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e31<? super Boolean, k34> f11940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private xr2 f11941c;
    private final String[] d;
    public static final a f = new a(null);
    private static final Handler e = new Handler(Looper.getMainLooper());

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Handler c() {
            return EasyPermissions.e;
        }

        public final EasyPermissions b(String... strArr) {
            pn1.g(strArr, "permissions");
            return new EasyPermissions(strArr, null);
        }
    }

    static final class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f11943b;

        b(Activity activity) {
            this.f11943b = activity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            EasyPermissions easyPermissions = EasyPermissions.this;
            easyPermissions.j(easyPermissions.d, this.f11943b);
        }
    }

    private EasyPermissions(String[] strArr) {
        this.d = strArr;
    }

    public static final EasyPermissions h(String... strArr) {
        return f.b(strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public final void j(String[] strArr, Activity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            e31<? super Boolean, k34> e31Var = this.f11940b;
            if (e31Var != null) {
                e31Var.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        final PermissionFragment permissionFragmentA = PermissionFragment.d.a(activity);
        final ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!permissionFragmentA.c(str)) {
                arrayList.remove(str);
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            new e43(arrayList.iterator(), permissionFragmentA, this.f11939a, new e31<Boolean, k34>() { // from class: com.haoge.easyandroid.easy.EasyPermissions$requestInternal$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return k34.f23233a;
                }

                public final void invoke(boolean z) {
                    if (z) {
                        permissionFragmentA.requestPermissions(arrayList, this.this$0.f11940b, this.this$0.f11941c, this.this$0);
                        return;
                    }
                    e31 e31Var2 = this.this$0.f11940b;
                    if (e31Var2 != null) {
                    }
                }
            }).b();
            return;
        }
        e31<? super Boolean, k34> e31Var2 = this.f11940b;
        if (e31Var2 != null) {
            e31Var2.invoke(Boolean.TRUE);
        }
    }

    public final EasyPermissions f(xr2 xr2Var) {
        this.f11941c = xr2Var;
        return this;
    }

    public final EasyPermissions g(e31<? super Boolean, k34> e31Var) {
        this.f11940b = e31Var;
        return this;
    }

    public final void i(Activity activity) {
        pn1.g(activity, "activity");
        if (Build.VERSION.SDK_INT < 23) {
            e31<? super Boolean, k34> e31Var = this.f11940b;
            if (e31Var != null) {
                e31Var.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (pn1.a(Looper.myLooper(), Looper.getMainLooper())) {
            j(this.d, activity);
        } else {
            f.c().post(new b(activity));
        }
    }

    public /* synthetic */ EasyPermissions(String[] strArr, ce0 ce0Var) {
        this(strArr);
    }
}
