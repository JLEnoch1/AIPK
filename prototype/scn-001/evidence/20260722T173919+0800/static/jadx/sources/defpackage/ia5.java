package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes5.dex */
public class ia5 extends gl5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AlertDialog.Builder f22151a;

    private static class a implements mj5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AlertDialog f22152a;

        public a(AlertDialog.Builder builder) {
            if (builder != null) {
                this.f22152a = builder.show();
            }
        }

        @Override // defpackage.mj5
        public void j() {
            AlertDialog alertDialog = this.f22152a;
            if (alertDialog != null) {
                alertDialog.show();
            }
        }

        @Override // defpackage.mj5
        public boolean xt() {
            AlertDialog alertDialog = this.f22152a;
            if (alertDialog != null) {
                return alertDialog.isShowing();
            }
            return false;
        }
    }

    public ia5(Context context) {
        this.f22151a = new AlertDialog.Builder(context);
    }

    @Override // defpackage.ya5
    public ya5 a(int i, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.f22151a;
        if (builder != null) {
            builder.setPositiveButton(i, onClickListener);
        }
        return this;
    }

    @Override // defpackage.ya5
    public ya5 b(int i, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.f22151a;
        if (builder != null) {
            builder.setNegativeButton(i, onClickListener);
        }
        return this;
    }

    @Override // defpackage.ya5
    public ya5 c(DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = this.f22151a;
        if (builder != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        return this;
    }

    @Override // defpackage.ya5
    public ya5 j(int i) {
        AlertDialog.Builder builder = this.f22151a;
        if (builder != null) {
            builder.setTitle(i);
        }
        return this;
    }

    @Override // defpackage.ya5
    public ya5 j(String str) {
        AlertDialog.Builder builder = this.f22151a;
        if (builder != null) {
            builder.setMessage(str);
        }
        return this;
    }

    @Override // defpackage.ya5
    public mj5 j() {
        return new a(this.f22151a);
    }
}
