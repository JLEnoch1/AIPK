package com.haoge.easyandroid.easy;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import defpackage.c31;
import defpackage.ce0;
import defpackage.en0;
import defpackage.t43;
import defpackage.ut1;
import defpackage.ws1;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: loaded from: classes4.dex */
public final class EasyToast {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f11952b;
    public static final b e = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Handler f11950c = new Handler(Looper.getMainLooper());
    private static final ut1 d = kotlin.b.a(new c31<EasyToast>() { // from class: com.haoge.easyandroid.easy.EasyToast$Companion$DEFAULT$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.c31
        public final EasyToast invoke() {
            return EasyToast.e.a().a();
        }
    });

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f11954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11955c;
        private int d;

        public a(boolean z, View view, int i, int i2) {
            this.f11953a = z;
            this.f11954b = view;
            this.f11955c = i;
            this.d = i2;
        }

        public final EasyToast a() {
            return new EasyToast(this, null);
        }

        public /* synthetic */ a(boolean z, View view, int i, int i2, int i3, ce0 ce0Var) {
            this(z, (i3 & 2) != 0 ? null : view, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ ws1[] f11956a = {t43.h(new PropertyReference1Impl(t43.b(b.class), "DEFAULT", "getDEFAULT()Lcom/haoge/easyandroid/easy/EasyToast;"))};

        private b() {
        }

        public /* synthetic */ b(ce0 ce0Var) {
            this();
        }

        public final a a() {
            return new a(true, null, 0, 0, 14, null);
        }
    }

    private EasyToast(a aVar) {
        this.f11952b = aVar;
        this.f11951a = en0.a();
    }

    public /* synthetic */ EasyToast(a aVar, ce0 ce0Var) {
        this(aVar);
    }
}
