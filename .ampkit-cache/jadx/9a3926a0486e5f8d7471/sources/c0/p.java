package c0;

import java.util.Locale;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f3248a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f3249b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f3250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f3251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f3252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f3253f;

    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f3254b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f3255a;

        private a(boolean z5) {
            this.f3255a = z5;
        }

        @Override // c0.p.c
        public int a(CharSequence charSequence, int i6, int i7) {
            int i8 = i7 + i6;
            boolean z5 = false;
            while (i6 < i8) {
                int iA = p.a(Character.getDirectionality(charSequence.charAt(i6)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                        i6++;
                    } else if (!this.f3255a) {
                        return 1;
                    }
                } else if (this.f3255a) {
                    return 0;
                }
                z5 = true;
                i6++;
            }
            if (z5) {
                return this.f3255a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f3256a = new b();

        private b() {
        }

        @Override // c0.p.c
        public int a(CharSequence charSequence, int i6, int i7) {
            int i8 = i7 + i6;
            int iB = 2;
            while (i6 < i8 && iB == 2) {
                iB = p.b(Character.getDirectionality(charSequence.charAt(i6)));
                i6++;
            }
            return iB;
        }
    }

    private interface c {
        int a(CharSequence charSequence, int i6, int i7);
    }

    private static abstract class d implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f3257a;

        d(c cVar) {
            this.f3257a = cVar;
        }

        private boolean c(CharSequence charSequence, int i6, int i7) {
            int iA = this.f3257a.a(charSequence, i6, i7);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return b();
            }
            return false;
        }

        @Override // c0.o
        public boolean a(CharSequence charSequence, int i6, int i7) {
            if (charSequence == null || i6 < 0 || i7 < 0 || charSequence.length() - i7 < i6) {
                throw new IllegalArgumentException();
            }
            return this.f3257a == null ? b() : c(charSequence, i6, i7);
        }

        protected abstract boolean b();
    }

    private static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3258b;

        e(c cVar, boolean z5) {
            super(cVar);
            this.f3258b = z5;
        }

        @Override // c0.p.d
        protected boolean b() {
            return this.f3258b;
        }
    }

    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f3259b = new f();

        f() {
            super(null);
        }

        @Override // c0.p.d
        protected boolean b() {
            return q.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f3256a;
        f3250c = new e(bVar, false);
        f3251d = new e(bVar, true);
        f3252e = new e(a.f3254b, false);
        f3253f = f.f3259b;
    }

    static int a(int i6) {
        if (i6 != 0) {
            return (i6 == 1 || i6 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i6) {
        if (i6 != 0) {
            if (i6 == 1 || i6 == 2) {
                return 0;
            }
            switch (i6) {
                case 14:
                case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                    break;
                case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
