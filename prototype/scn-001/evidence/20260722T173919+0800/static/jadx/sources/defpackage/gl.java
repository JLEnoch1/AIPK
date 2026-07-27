package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import androidx.fragment.app.FragmentManager;
import pub.devrel.easypermissions.RationaleDialogFragmentCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gl<T> extends as2<T> {
    public gl(@NonNull T t) {
        super(t);
    }

    @Override // defpackage.as2
    public void h(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr) {
        FragmentManager fragmentManagerI = i();
        if (fragmentManagerI.findFragmentByTag("RationaleDialogFragmentCompat") instanceof RationaleDialogFragmentCompat) {
            Log.d("BSPermissionsHelper", "Found existing fragment, not showing rationale.");
        } else {
            RationaleDialogFragmentCompat.d(str, str2, str3, i, i2, strArr).f(fragmentManagerI, "RationaleDialogFragmentCompat");
        }
    }

    public abstract FragmentManager i();
}
