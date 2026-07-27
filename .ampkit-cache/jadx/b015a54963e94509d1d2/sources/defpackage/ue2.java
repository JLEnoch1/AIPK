package defpackage;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ue2 implements bj0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static ue2 f26773a;

    private ue2() {
    }

    public static synchronized ue2 b() {
        if (f26773a == null) {
            f26773a = new ue2();
        }
        return f26773a;
    }

    @Override // defpackage.bj0
    public void a(aj0 aj0Var) {
    }
}
