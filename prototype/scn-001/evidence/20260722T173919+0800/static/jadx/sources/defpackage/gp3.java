package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gp3 {

    private static class b extends gp3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f21620a;

        b() {
            super();
        }

        @Override // defpackage.gp3
        public void b(boolean z) {
            this.f21620a = z;
        }

        @Override // defpackage.gp3
        public void c() {
            if (this.f21620a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    private gp3() {
    }

    @NonNull
    public static gp3 a() {
        return new b();
    }

    abstract void b(boolean z);

    public abstract void c();
}
