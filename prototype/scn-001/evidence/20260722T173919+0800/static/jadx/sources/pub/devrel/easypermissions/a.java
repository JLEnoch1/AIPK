package pub.devrel.easypermissions;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import defpackage.as2;
import defpackage.gn0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f25336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f25337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EasyPermissions$PermissionCallbacks f25338c;
    private gn0 d;

    a(RationaleDialogFragmentCompat rationaleDialogFragmentCompat, b bVar, EasyPermissions$PermissionCallbacks easyPermissions$PermissionCallbacks, gn0 gn0Var) {
        this.f25336a = rationaleDialogFragmentCompat.getParentFragment() != null ? rationaleDialogFragmentCompat.getParentFragment() : rationaleDialogFragmentCompat.getActivity();
        this.f25337b = bVar;
        this.f25338c = easyPermissions$PermissionCallbacks;
        this.d = gn0Var;
    }

    private void a() {
        EasyPermissions$PermissionCallbacks easyPermissions$PermissionCallbacks = this.f25338c;
        if (easyPermissions$PermissionCallbacks != null) {
            b bVar = this.f25337b;
            easyPermissions$PermissionCallbacks.b(bVar.d, Arrays.asList(bVar.f));
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        b bVar = this.f25337b;
        int i2 = bVar.d;
        if (i != -1) {
            gn0 gn0Var = this.d;
            if (gn0Var != null) {
                gn0Var.a(i2);
            }
            a();
            return;
        }
        String[] strArr = bVar.f;
        gn0 gn0Var2 = this.d;
        if (gn0Var2 != null) {
            gn0Var2.b(i2);
        }
        Object obj = this.f25336a;
        if (obj instanceof Fragment) {
            as2.e((Fragment) obj).a(i2, strArr);
        } else if (obj instanceof android.app.Fragment) {
            as2.d((android.app.Fragment) obj).a(i2, strArr);
        } else {
            if (!(obj instanceof Activity)) {
                throw new RuntimeException("Host must be an Activity or Fragment!");
            }
            as2.c((Activity) obj).a(i2, strArr);
        }
    }

    a(RationaleDialogFragment rationaleDialogFragment, b bVar, EasyPermissions$PermissionCallbacks easyPermissions$PermissionCallbacks, gn0 gn0Var) {
        Object activity;
        if (rationaleDialogFragment.getParentFragment() != null) {
            activity = rationaleDialogFragment.getParentFragment();
        } else {
            activity = rationaleDialogFragment.getActivity();
        }
        this.f25336a = activity;
        this.f25337b = bVar;
        this.f25338c = easyPermissions$PermissionCallbacks;
        this.d = gn0Var;
    }
}
