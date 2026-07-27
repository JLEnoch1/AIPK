package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ez4;

/* JADX INFO: loaded from: classes5.dex */
public class j95 implements xj5 {

    static class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ez4 f22978a;

        a(ez4 ez4Var) {
            this.f22978a = ez4Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            ez4.c cVar = this.f22978a.h;
            if (cVar != null) {
                cVar.xt(dialogInterface);
            }
        }
    }

    static class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ez4 f22979a;

        b(ez4 ez4Var) {
            this.f22979a = ez4Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            ez4.c cVar = this.f22979a.h;
            if (cVar != null) {
                cVar.j(dialogInterface);
            }
        }
    }

    static class c implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ez4 f22980a;

        c(ez4 ez4Var) {
            this.f22980a = ez4Var;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            ez4.c cVar = this.f22980a.h;
            if (cVar != null) {
                cVar.cw(dialogInterface);
            }
        }
    }

    private static Dialog a(ez4 ez4Var) {
        if (ez4Var == null) {
            return null;
        }
        AlertDialog alertDialogShow = new AlertDialog.Builder(ez4Var.f20645a).setTitle(ez4Var.f20646b).setMessage(ez4Var.f20647c).setPositiveButton(ez4Var.d, new b(ez4Var)).setNegativeButton(ez4Var.e, new a(ez4Var)).show();
        alertDialogShow.setCanceledOnTouchOutside(ez4Var.f);
        alertDialogShow.setOnCancelListener(new c(ez4Var));
        Drawable drawable = ez4Var.g;
        if (drawable != null) {
            alertDialogShow.setIcon(drawable);
        }
        return alertDialogShow;
    }

    @Override // defpackage.xj5
    public void j(int i, @Nullable Context context, dz4 dz4Var, String str, Drawable drawable, int i2) {
        Toast.makeText(context, str, 0).show();
    }

    @Override // defpackage.xj5
    public Dialog xt(@NonNull ez4 ez4Var) {
        return a(ez4Var);
    }
}
