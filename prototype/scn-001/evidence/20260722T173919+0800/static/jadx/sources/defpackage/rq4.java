package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import defpackage.ez4;

/* JADX INFO: loaded from: classes5.dex */
public class rq4 extends da5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f25993a = "rq4";

    class a implements ya5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ez4.b f25994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DialogInterface.OnClickListener f25995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DialogInterface.OnClickListener f25996c;
        private DialogInterface.OnCancelListener d;
        final /* synthetic */ Context e;

        /* JADX INFO: renamed from: rq4$a$a, reason: collision with other inner class name */
        class C0720a implements ez4.c {
            C0720a() {
            }

            @Override // ez4.c
            public void cw(DialogInterface dialogInterface) {
                if (a.this.d == null || dialogInterface == null) {
                    return;
                }
                a.this.d.onCancel(dialogInterface);
            }

            @Override // ez4.c
            public void j(DialogInterface dialogInterface) {
                if (a.this.f25995b != null) {
                    a.this.f25995b.onClick(dialogInterface, -1);
                }
            }

            @Override // ez4.c
            public void xt(DialogInterface dialogInterface) {
                if (a.this.f25996c != null) {
                    a.this.f25996c.onClick(dialogInterface, -2);
                }
            }
        }

        a(Context context) {
            this.e = context;
            this.f25994a = new ez4.b(context);
        }

        @Override // defpackage.ya5
        public ya5 a(int i, DialogInterface.OnClickListener onClickListener) {
            this.f25994a.b(this.e.getResources().getString(i));
            this.f25995b = onClickListener;
            return this;
        }

        @Override // defpackage.ya5
        public ya5 b(int i, DialogInterface.OnClickListener onClickListener) {
            this.f25994a.l(this.e.getResources().getString(i));
            this.f25996c = onClickListener;
            return this;
        }

        @Override // defpackage.ya5
        public ya5 c(DialogInterface.OnCancelListener onCancelListener) {
            this.d = onCancelListener;
            return this;
        }

        @Override // defpackage.ya5
        public ya5 j(int i) {
            this.f25994a.h(this.e.getResources().getString(i));
            return this;
        }

        @Override // defpackage.ya5
        public ya5 j(String str) {
            this.f25994a.p(str);
            return this;
        }

        @Override // defpackage.ya5
        public ya5 j(boolean z) {
            this.f25994a.i(z);
            return this;
        }

        @Override // defpackage.ya5
        public mj5 j() {
            this.f25994a.g(new C0720a());
            bf5.d(rq4.f25993a, "getThemedAlertDlgBuilder", null);
            this.f25994a.e(3);
            return new b(ij5.d().xt(this.f25994a.j()));
        }
    }

    private static class b implements mj5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Dialog f25998a;

        public b(Dialog dialog) {
            if (dialog != null) {
                this.f25998a = dialog;
                j();
            }
        }

        @Override // defpackage.mj5
        public void j() {
            Dialog dialog = this.f25998a;
            if (dialog != null) {
                dialog.show();
            }
        }

        @Override // defpackage.mj5
        public boolean xt() {
            Dialog dialog = this.f25998a;
            if (dialog != null) {
                return dialog.isShowing();
            }
            return false;
        }
    }

    @Override // defpackage.da5, defpackage.qf5
    public ya5 j(Context context) {
        return new a(context);
    }
}
