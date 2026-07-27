package defpackage;

import android.annotation.TargetApi;
import com.haoge.easyandroid.easy.PermissionFragment;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(23)
public final class e43 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<String> f20379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PermissionFragment f20380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s31<String, e43, Boolean> f20381c;
    private final e31<Boolean, k34> d;

    /* JADX WARN: Multi-variable type inference failed */
    public e43(Iterator<String> it, PermissionFragment permissionFragment, s31<? super String, ? super e43, Boolean> s31Var, e31<? super Boolean, k34> e31Var) {
        pn1.g(it, "denies");
        pn1.g(permissionFragment, "fragment");
        pn1.g(e31Var, "result");
        this.f20379a = it;
        this.f20380b = permissionFragment;
        this.f20381c = s31Var;
        this.d = e31Var;
    }

    private final void a(boolean z) {
        this.d.invoke(Boolean.valueOf(z));
    }

    public final void b() {
        if (!this.f20379a.hasNext()) {
            a(true);
            return;
        }
        String next = this.f20379a.next();
        e43 e43Var = new e43(this.f20379a, this.f20380b, this.f20381c, this.d);
        if (!this.f20380b.shouldShowRequestPermissionRationale(next)) {
            e43Var.b();
            return;
        }
        s31<String, e43, Boolean> s31Var = this.f20381c;
        if (s31Var == null || !s31Var.invoke(next, e43Var).booleanValue()) {
            e43Var.b();
        }
    }
}
