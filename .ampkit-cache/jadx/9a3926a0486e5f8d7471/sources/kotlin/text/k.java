package kotlin.text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Serializable {
    public static final a Companion = new a(null);
    private Set<? extends m> _options;
    private final Pattern nativePattern;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int i6) {
            return (i6 & 2) != 0 ? i6 | 64 : i6;
        }
    }

    private static final class b implements Serializable {
        public static final a Companion = new a(null);
        private static final long serialVersionUID = 0;
        private final int flags;
        private final String pattern;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }

        public b(String str, int i6) {
            kotlin.jvm.internal.l.d(str, "pattern");
            this.pattern = str;
            this.flags = i6;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.pattern, this.flags);
            kotlin.jvm.internal.l.c(patternCompile, "compile(pattern, flags)");
            return new k(patternCompile);
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPattern() {
            return this.pattern;
        }
    }

    static final class c extends kotlin.jvm.internal.m implements p4.a {
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $startIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence, int i6) {
            super(0);
            this.$input = charSequence;
            this.$startIndex = i6;
        }

        @Override // p4.a
        public final i invoke() {
            return k.this.find(this.$input, this.$startIndex);
        }
    }

    /* synthetic */ class d extends kotlin.jvm.internal.j implements p4.l {
        public static final d INSTANCE = new d();

        d() {
            super(1, i.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // p4.l
        public final i invoke(i iVar) {
            kotlin.jvm.internal.l.d(iVar, "p0");
            return iVar.next();
        }
    }

    static final class e extends kotlin.jvm.internal.m implements p4.l {
        final /* synthetic */ int $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i6) {
            super(1);
            this.$value = i6;
        }

        @Override // p4.l
        public final Boolean invoke(m mVar) {
            m mVar2 = mVar;
            return Boolean.valueOf((this.$value & mVar2.getMask()) == mVar2.getValue());
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.j implements p4.p {
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $limit;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(CharSequence charSequence, int i6, j4.a aVar) {
            super(2, aVar);
            this.$input = charSequence;
            this.$limit = i6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final j4.a create(Object obj, j4.a aVar) {
            f fVar = k.this.new f(this.$input, this.$limit, aVar);
            fVar.L$0 = obj;
            return fVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0072 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x009e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0070 -> B:21:0x0073). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            f fVar;
            t4.f fVar2;
            Matcher matcher;
            int i6;
            String string;
            String string2;
            Object objB = kotlin.coroutines.intrinsics.d.b();
            int i7 = this.label;
            if (i7 == 0) {
                h4.l.b(obj);
                t4.f fVar3 = (t4.f) this.L$0;
                Matcher matcher2 = k.this.nativePattern.matcher(this.$input);
                if (this.$limit != 1 && matcher2.find()) {
                    int iEnd = 0;
                    fVar = this;
                    fVar2 = fVar3;
                    matcher = matcher2;
                    i6 = 0;
                    string = fVar.$input.subSequence(iEnd, matcher.start()).toString();
                    fVar.L$0 = fVar2;
                    fVar.L$1 = matcher;
                    fVar.I$0 = i6;
                    fVar.label = 2;
                    if (fVar2.a(string, fVar) == objB) {
                    }
                    iEnd = matcher.end();
                    i6++;
                    if (i6 != fVar.$limit - 1) {
                    }
                    CharSequence charSequence = fVar.$input;
                    string2 = charSequence.subSequence(iEnd, charSequence.length()).toString();
                    fVar.L$0 = null;
                    fVar.L$1 = null;
                    fVar.label = 3;
                    if (fVar2.a(string2, fVar) == objB) {
                    }
                    return h4.q.f10980a;
                }
                String string3 = this.$input.toString();
                this.label = 1;
                if (fVar3.a(string3, this) == objB) {
                    return objB;
                }
            } else {
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        h4.l.b(obj);
                        return h4.q.f10980a;
                    }
                    i6 = this.I$0;
                    Matcher matcher3 = (Matcher) this.L$1;
                    fVar2 = (t4.f) this.L$0;
                    h4.l.b(obj);
                    fVar = this;
                    matcher = matcher3;
                    iEnd = matcher.end();
                    i6++;
                    if (i6 != fVar.$limit - 1 || !matcher.find()) {
                        CharSequence charSequence2 = fVar.$input;
                        string2 = charSequence2.subSequence(iEnd, charSequence2.length()).toString();
                        fVar.L$0 = null;
                        fVar.L$1 = null;
                        fVar.label = 3;
                        if (fVar2.a(string2, fVar) == objB) {
                            return objB;
                        }
                        return h4.q.f10980a;
                    }
                    string = fVar.$input.subSequence(iEnd, matcher.start()).toString();
                    fVar.L$0 = fVar2;
                    fVar.L$1 = matcher;
                    fVar.I$0 = i6;
                    fVar.label = 2;
                    if (fVar2.a(string, fVar) == objB) {
                        return objB;
                    }
                    iEnd = matcher.end();
                    i6++;
                    if (i6 != fVar.$limit - 1) {
                    }
                    CharSequence charSequence22 = fVar.$input;
                    string2 = charSequence22.subSequence(iEnd, charSequence22.length()).toString();
                    fVar.L$0 = null;
                    fVar.L$1 = null;
                    fVar.label = 3;
                    if (fVar2.a(string2, fVar) == objB) {
                    }
                    return h4.q.f10980a;
                }
                h4.l.b(obj);
            }
            return h4.q.f10980a;
        }

        @Override // p4.p
        public final Object invoke(t4.f fVar, j4.a aVar) {
            return ((f) create(fVar, aVar)).invokeSuspend(h4.q.f10980a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(String str) {
        kotlin.jvm.internal.l.d(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        kotlin.jvm.internal.l.c(patternCompile, "compile(pattern)");
        this(patternCompile);
    }

    public static /* synthetic */ i find$default(k kVar, CharSequence charSequence, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return kVar.find(charSequence, i6);
    }

    public static /* synthetic */ t4.d findAll$default(k kVar, CharSequence charSequence, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return kVar.findAll(charSequence, i6);
    }

    public static /* synthetic */ List split$default(k kVar, CharSequence charSequence, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return kVar.split(charSequence, i6);
    }

    public static /* synthetic */ t4.d splitToSequence$default(k kVar, CharSequence charSequence, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return kVar.splitToSequence(charSequence, i6);
    }

    private final Object writeReplace() {
        String strPattern = this.nativePattern.pattern();
        kotlin.jvm.internal.l.c(strPattern, "nativePattern.pattern()");
        return new b(strPattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(CharSequence charSequence) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        return this.nativePattern.matcher(charSequence).find();
    }

    public final i find(CharSequence charSequence, int i6) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        Matcher matcher = this.nativePattern.matcher(charSequence);
        kotlin.jvm.internal.l.c(matcher, "nativePattern.matcher(input)");
        return l.f(matcher, i6, charSequence);
    }

    public final t4.d findAll(CharSequence charSequence, int i6) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        if (i6 >= 0 && i6 <= charSequence.length()) {
            return t4.j.c(new c(charSequence, i6), d.INSTANCE);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i6 + ", input length: " + charSequence.length());
    }

    public final Set<m> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        int iFlags = this.nativePattern.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(m.class);
        kotlin.jvm.internal.l.c(enumSetAllOf, HttpUrl.FRAGMENT_ENCODE_SET);
        kotlin.collections.s.w(enumSetAllOf, new e(iFlags));
        Set<m> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        kotlin.jvm.internal.l.c(setUnmodifiableSet, "unmodifiableSet(EnumSet.…mask == it.value }\n    })");
        this._options = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    public final String getPattern() {
        String strPattern = this.nativePattern.pattern();
        kotlin.jvm.internal.l.c(strPattern, "nativePattern.pattern()");
        return strPattern;
    }

    public final i matchAt(CharSequence charSequence, int i6) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        Matcher matcherRegion = this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i6, charSequence.length());
        if (!matcherRegion.lookingAt()) {
            return null;
        }
        kotlin.jvm.internal.l.c(matcherRegion, "this");
        return new j(matcherRegion, charSequence);
    }

    public final i matchEntire(CharSequence charSequence) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        Matcher matcher = this.nativePattern.matcher(charSequence);
        kotlin.jvm.internal.l.c(matcher, "nativePattern.matcher(input)");
        return l.g(matcher, charSequence);
    }

    public final boolean matches(CharSequence charSequence) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        return this.nativePattern.matcher(charSequence).matches();
    }

    public final boolean matchesAt(CharSequence charSequence, int i6) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        return this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i6, charSequence.length()).lookingAt();
    }

    public final String replace(CharSequence charSequence, String str) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        kotlin.jvm.internal.l.d(str, "replacement");
        String strReplaceAll = this.nativePattern.matcher(charSequence).replaceAll(str);
        kotlin.jvm.internal.l.c(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return strReplaceAll;
    }

    public final String replaceFirst(CharSequence charSequence, String str) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        kotlin.jvm.internal.l.d(str, "replacement");
        String strReplaceFirst = this.nativePattern.matcher(charSequence).replaceFirst(str);
        kotlin.jvm.internal.l.c(strReplaceFirst, "nativePattern.matcher(in…replaceFirst(replacement)");
        return strReplaceFirst;
    }

    public final List<String> split(CharSequence charSequence, int i6) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        x.g0(i6);
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (i6 == 1 || !matcher.find()) {
            return kotlin.collections.m.b(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i6 > 0 ? r4.f.c(i6, 10) : 10);
        int i7 = i6 - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i7 >= 0 && arrayList.size() == i7) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final t4.d splitToSequence(CharSequence charSequence, int i6) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        x.g0(i6);
        return t4.h.b(new f(charSequence, i6, null));
    }

    public final Pattern toPattern() {
        return this.nativePattern;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        kotlin.jvm.internal.l.c(string, "nativePattern.toString()");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(String str, Set<? extends m> set) {
        kotlin.jvm.internal.l.d(str, "pattern");
        kotlin.jvm.internal.l.d(set, "options");
        Pattern patternCompile = Pattern.compile(str, Companion.b(l.j(set)));
        kotlin.jvm.internal.l.c(patternCompile, "compile(pattern, ensureU…odeCase(options.toInt()))");
        this(patternCompile);
    }

    public final String replace(CharSequence charSequence, p4.l lVar) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        kotlin.jvm.internal.l.d(lVar, "transform");
        int iIntValue = 0;
        i iVarFind$default = find$default(this, charSequence, 0, 2, null);
        if (iVarFind$default == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, iIntValue, iVarFind$default.a().h().intValue());
            sb.append((CharSequence) lVar.invoke(iVarFind$default));
            iIntValue = iVarFind$default.a().g().intValue() + 1;
            iVarFind$default = iVarFind$default.next();
            if (iIntValue >= length) {
                break;
            }
        } while (iVarFind$default != null);
        if (iIntValue < length) {
            sb.append(charSequence, iIntValue, length);
        }
        String string = sb.toString();
        kotlin.jvm.internal.l.c(string, "sb.toString()");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(String str, m mVar) {
        kotlin.jvm.internal.l.d(str, "pattern");
        kotlin.jvm.internal.l.d(mVar, "option");
        Pattern patternCompile = Pattern.compile(str, Companion.b(mVar.getValue()));
        kotlin.jvm.internal.l.c(patternCompile, "compile(pattern, ensureUnicodeCase(option.value))");
        this(patternCompile);
    }

    public k(Pattern pattern) {
        kotlin.jvm.internal.l.d(pattern, "nativePattern");
        this.nativePattern = pattern;
    }
}
