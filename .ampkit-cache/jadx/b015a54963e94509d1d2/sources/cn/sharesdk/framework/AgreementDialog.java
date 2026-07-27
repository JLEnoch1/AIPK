package cn.sharesdk.framework;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.mob.tools.FakeActivity;
import com.mob.tools.utils.ResHelper;

/* JADX INFO: loaded from: classes.dex */
public class AgreementDialog extends FakeActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f2633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OnDialogDismiss f2634b;

    interface OnDialogDismiss {
        void consent();

        void refuse();
    }

    @Override // com.mob.tools.FakeActivity
    public void setActivity(final Activity activity) {
        super.setActivity(activity);
        try {
            this.f2633a = new Dialog(activity, ResHelper.getStyleRes(activity, "mobcommon_DialogStyle"));
            View viewInflate = LayoutInflater.from(activity).inflate(ResHelper.getLayoutRes(activity, "sharesdk_agreement_dialog"), (ViewGroup) null);
            this.f2633a.setCanceledOnTouchOutside(false);
            this.f2633a.setContentView(viewInflate);
            Window window = this.f2633a.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.setGravity(17);
            window.setAttributes(attributes);
            this.f2633a.setCancelable(true);
            viewInflate.findViewById(ResHelper.getIdRes(activity, "sharesdk_agreement_dialog_reject_tv")).setOnClickListener(new View.OnClickListener() { // from class: cn.sharesdk.framework.AgreementDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AgreementDialog.this.a();
                }
            });
            viewInflate.findViewById(ResHelper.getIdRes(activity, "sharesdk_agreement_dialog_accept_tv")).setOnClickListener(new View.OnClickListener() { // from class: cn.sharesdk.framework.AgreementDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (AgreementDialog.this.f2633a != null && AgreementDialog.this.f2633a.isShowing()) {
                        AgreementDialog.this.f2633a.dismiss();
                        if (AgreementDialog.this.f2634b != null) {
                            AgreementDialog.this.f2634b.consent();
                        }
                        cn.sharesdk.framework.b.a.e.a().a(true);
                    }
                    activity.finish();
                }
            });
            this.f2633a.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: cn.sharesdk.framework.AgreementDialog.3
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        return false;
                    }
                    AgreementDialog.this.a();
                    return false;
                }
            });
            this.f2633a.show();
        } catch (Throwable unused) {
        }
    }

    public void a(OnDialogDismiss onDialogDismiss) {
        this.f2634b = onDialogDismiss;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Dialog dialog = this.f2633a;
        if (dialog != null && dialog.isShowing()) {
            this.f2633a.dismiss();
            OnDialogDismiss onDialogDismiss = this.f2634b;
            if (onDialogDismiss != null) {
                onDialogDismiss.refuse();
            }
        }
        this.activity.finish();
    }
}
