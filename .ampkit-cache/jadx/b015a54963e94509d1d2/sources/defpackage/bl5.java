package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class bl5 implements de5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ej5 f2175a;

    @Override // defpackage.de5
    public void j(@NonNull Activity activity, @NonNull String[] strArr, ej5 ej5Var) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f2175a = ej5Var;
            activity.requestPermissions(strArr, 1);
        } else if (ej5Var != null) {
            ej5Var.j();
        }
    }

    @Override // defpackage.de5
    public boolean j(@Nullable Context context, @NonNull String str) {
        return (context == null || str == null || context.checkPermission(str, Process.myPid(), Process.myUid()) != 0) ? false : true;
    }

    @Override // defpackage.de5
    public void j(@NonNull Activity activity, int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        ej5 ej5Var;
        if (iArr.length <= 0 || (ej5Var = this.f2175a) == null) {
            return;
        }
        int i2 = iArr[0];
        if (i2 == -1) {
            ej5Var.j(strArr[0]);
        } else if (i2 == 0) {
            ej5Var.j();
        }
    }
}
