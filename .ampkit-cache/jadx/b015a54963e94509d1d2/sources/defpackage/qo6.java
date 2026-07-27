package defpackage;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
final class qo6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f25663a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f25664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25665c;

    qo6() {
    }

    public final void a(@NonNull kn6 kn6Var) {
        synchronized (this.f25663a) {
            if (this.f25664b == null) {
                this.f25664b = new ArrayDeque();
            }
            this.f25664b.add(kn6Var);
        }
    }

    public final void b(@NonNull Task1 task1) {
        kn6 kn6Var;
        synchronized (this.f25663a) {
            if (this.f25664b != null && !this.f25665c) {
                this.f25665c = true;
                while (true) {
                    synchronized (this.f25663a) {
                        kn6Var = (kn6) this.f25664b.poll();
                        if (kn6Var == null) {
                            this.f25665c = false;
                            return;
                        }
                    }
                    kn6Var.a(task1);
                }
            }
        }
    }
}
