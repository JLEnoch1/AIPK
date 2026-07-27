package com.haoge.easyandroid.easy;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import defpackage.ce0;
import defpackage.e31;
import defpackage.k34;
import defpackage.s31;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class EasyPhoto {

    public static final class PhotoFragment extends Fragment {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f11944b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s31<? super Integer, ? super Intent, k34> f11945a;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(ce0 ce0Var) {
                this();
            }
        }

        @Override // android.app.Fragment
        public void onActivityResult(int i, int i2, Intent intent) {
            s31<? super Integer, ? super Intent, k34> s31Var;
            super.onActivityResult(i, i2, intent);
            if (i2 != -1 || (s31Var = this.f11945a) == null) {
                return;
            }
            s31Var.invoke(Integer.valueOf(i), intent);
        }

        @Override // android.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setRetainInstance(true);
        }
    }

    public static final /* synthetic */ String a(EasyPhoto easyPhoto, Activity activity) {
        throw null;
    }

    public static final /* synthetic */ e31 b(EasyPhoto easyPhoto) {
        throw null;
    }

    public static final /* synthetic */ e31 c(EasyPhoto easyPhoto) {
        throw null;
    }

    public static final /* synthetic */ File d(EasyPhoto easyPhoto) {
        throw null;
    }

    public static final /* synthetic */ boolean e(EasyPhoto easyPhoto) {
        throw null;
    }

    public static final /* synthetic */ File f(EasyPhoto easyPhoto, Uri uri) {
        throw null;
    }

    public static final /* synthetic */ void g(EasyPhoto easyPhoto, File file, File file2, Activity activity) {
        throw null;
    }
}
