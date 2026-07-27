package defpackage;

import android.app.FragmentManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import pub.devrel.easypermissions.RationaleDialogFragment;

/* JADX INFO: loaded from: classes4.dex */
public abstract class tk<T> extends as2<T> {
    public tk(@NonNull T t) {
        super(t);
    }

    @Override // defpackage.as2
    public void h(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr) {
        FragmentManager fragmentManagerI = i();
        if (fragmentManagerI.findFragmentByTag("RationaleDialogFragment") instanceof RationaleDialogFragment) {
            Log.d("BFPermissionsHelper", "Found existing fragment, not showing rationale.");
        } else {
            RationaleDialogFragment.a(str2, str3, str, i, i2, strArr).b(fragmentManagerI, "RationaleDialogFragment");
        }
    }

    public abstract FragmentManager i();
}
