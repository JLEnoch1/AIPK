package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dw implements xz2<Character> {

    private static final class a extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f20285b = new a();

        a() {
            super("CharMatcher.ascii()");
        }

        @Override // defpackage.dw
        public boolean g(char c2) {
            return c2 <= 127;
        }
    }

    static abstract class b extends dw {
        b() {
        }

        @Override // defpackage.xz2
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.b(ch);
        }
    }

    private static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f20286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f20287b;

        c(char c2, char c3) {
            nz2.d(c3 >= c2);
            this.f20286a = c2;
            this.f20287b = c3;
        }

        @Override // defpackage.dw
        public boolean g(char c2) {
            return this.f20286a <= c2 && c2 <= this.f20287b;
        }

        public String toString() {
            String strJ = dw.j(this.f20286a);
            String strJ2 = dw.j(this.f20287b);
            StringBuilder sb = new StringBuilder(String.valueOf(strJ).length() + 27 + String.valueOf(strJ2).length());
            sb.append("CharMatcher.inRange('");
            sb.append(strJ);
            sb.append("', '");
            sb.append(strJ2);
            sb.append("')");
            return sb.toString();
        }
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f20288a;

        d(char c2) {
            this.f20288a = c2;
        }

        @Override // defpackage.dw
        public boolean g(char c2) {
            return c2 == this.f20288a;
        }

        public String toString() {
            String strJ = dw.j(this.f20288a);
            StringBuilder sb = new StringBuilder(String.valueOf(strJ).length() + 18);
            sb.append("CharMatcher.is('");
            sb.append(strJ);
            sb.append("')");
            return sb.toString();
        }
    }

    static abstract class e extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20289a;

        e(String str) {
            this.f20289a = (String) nz2.p(str);
        }

        public final String toString() {
            return this.f20289a;
        }
    }

    private static final class f extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f20290b = new f();

        private f() {
            super("CharMatcher.none()");
        }

        @Override // defpackage.dw
        public int e(CharSequence charSequence, int i) {
            nz2.s(i, charSequence.length());
            return -1;
        }

        @Override // defpackage.dw
        public boolean g(char c2) {
            return false;
        }

        @Override // defpackage.dw
        public boolean h(CharSequence charSequence) {
            return charSequence.length() == 0;
        }
    }

    protected dw() {
    }

    public static dw c() {
        return a.f20285b;
    }

    public static dw d(char c2, char c3) {
        return new c(c2, c3);
    }

    public static dw f(char c2) {
        return new d(c2);
    }

    public static dw i() {
        return f.f20290b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String j(char c2) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char) (c2 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    public boolean b(Character ch) {
        return g(ch.charValue());
    }

    public int e(CharSequence charSequence, int i) {
        int length = charSequence.length();
        nz2.s(i, length);
        while (i < length) {
            if (g(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public abstract boolean g(char c2);

    public boolean h(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!g(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }
}
