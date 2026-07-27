package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q04 {

    private static final class b extends q04 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25400a;

        b(int i) {
            super();
            this.f25400a = i;
        }

        @Override // defpackage.q04
        public int c() {
            return this.f25400a;
        }

        @Override // defpackage.q04
        public boolean d() {
            return false;
        }
    }

    private static final class c extends q04 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f25401a = new c();

        private c() {
            super();
        }

        @Override // defpackage.q04
        public int c() {
            return -1;
        }

        @Override // defpackage.q04
        public boolean d() {
            return true;
        }
    }

    private q04() {
    }

    public static q04 a() {
        return b(-1);
    }

    public static q04 b(int i) {
        return new b(i);
    }

    public static q04 e() {
        return c.f25401a;
    }

    public abstract int c();

    public abstract boolean d();
}
