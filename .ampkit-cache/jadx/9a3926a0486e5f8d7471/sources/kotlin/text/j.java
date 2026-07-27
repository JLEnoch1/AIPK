package kotlin.text;

import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f11553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f11554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f11555c;

    public static final class a extends kotlin.collections.a implements h {

        /* JADX INFO: renamed from: kotlin.text.j$a$a, reason: collision with other inner class name */
        static final class C0186a extends kotlin.jvm.internal.m implements p4.l {
            C0186a() {
                super(1);
            }

            @Override // p4.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final g invoke(int i6) {
                return a.this.b(i6);
            }
        }

        a() {
        }

        public /* bridge */ boolean a(g gVar) {
            return super.contains(gVar);
        }

        public g b(int i6) {
            r4.c cVarI = l.i(j.this.c(), i6);
            if (cVarI.h().intValue() < 0) {
                return null;
            }
            String strGroup = j.this.c().group(i6);
            kotlin.jvm.internal.l.c(strGroup, "matchResult.group(index)");
            return new g(strGroup, cVarI);
        }

        @Override // kotlin.collections.a, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof g) {
                return a((g) obj);
            }
            return false;
        }

        @Override // kotlin.collections.a
        public int getSize() {
            return j.this.c().groupCount() + 1;
        }

        @Override // kotlin.collections.a, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return t4.l.i(kotlin.collections.v.x(kotlin.collections.n.g(this)), new C0186a()).iterator();
        }
    }

    public j(Matcher matcher, CharSequence charSequence) {
        kotlin.jvm.internal.l.d(matcher, "matcher");
        kotlin.jvm.internal.l.d(charSequence, "input");
        this.f11553a = matcher;
        this.f11554b = charSequence;
        this.f11555c = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult c() {
        return this.f11553a;
    }

    @Override // kotlin.text.i
    public r4.c a() {
        return l.h(c());
    }

    @Override // kotlin.text.i
    public i next() {
        int iEnd = c().end() + (c().end() == c().start() ? 1 : 0);
        if (iEnd > this.f11554b.length()) {
            return null;
        }
        Matcher matcher = this.f11553a.pattern().matcher(this.f11554b);
        kotlin.jvm.internal.l.c(matcher, "matcher.pattern().matcher(input)");
        return l.f(matcher, iEnd, this.f11554b);
    }
}
