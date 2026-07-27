package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.google.android.gms.common.a;
import io.flutter.plugin.common.PluginRegistry;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class u91 implements PluginRegistry.ActivityResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ex1> f26728a = new CopyOnWriteArrayList();

    private boolean c(Context context) {
        return a.m().g(context) == 0;
    }

    public ex1 a(Context context, boolean z, @Nullable hy1 hy1Var) {
        return z ? new qx1(context, hy1Var) : c(context) ? new i41(context, hy1Var) : new qx1(context, hy1Var);
    }

    public void b(Context context, boolean z, ly2 ly2Var, gp0 gp0Var) {
        a(context, z, null).b(ly2Var, gp0Var);
    }

    public void d(@Nullable Context context, qy1 qy1Var) {
        if (context == null) {
            qy1Var.b(ErrorCodes.locationServicesDisabled);
        }
        a(context, false, null).d(qy1Var);
    }

    public void e(@NonNull ex1 ex1Var, @Nullable Activity activity, @NonNull ly2 ly2Var, @NonNull gp0 gp0Var) {
        this.f26728a.add(ex1Var);
        ex1Var.a(activity, ly2Var, gp0Var);
    }

    public void f(@NonNull ex1 ex1Var) {
        this.f26728a.remove(ex1Var);
        ex1Var.e();
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i, int i2, Intent intent) {
        Iterator<ex1> it = this.f26728a.iterator();
        while (it.hasNext()) {
            if (it.next().c(i, i2)) {
                return true;
            }
        }
        return false;
    }
}
