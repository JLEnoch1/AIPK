package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class gw extends ew implements fy<Character> {
    public static final a e = new a(null);
    private static final gw f = new gw(1, 0);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public gw(char c2, char c3) {
        super(c2, c3, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof gw) {
            if (!isEmpty() || !((gw) obj).isEmpty()) {
                gw gwVar = (gw) obj;
                if (a() != gwVar.a() || c() != gwVar.c()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.fy
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Character getEndInclusive() {
        return Character.valueOf(c());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + c();
    }

    @Override // defpackage.fy
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Character getStart() {
        return Character.valueOf(a());
    }

    public boolean isEmpty() {
        return pn1.h(a(), c()) > 0;
    }

    public String toString() {
        return a() + ".." + c();
    }
}
