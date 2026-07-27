package kotlin.text;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.c31;
import defpackage.ce0;
import defpackage.e31;
import defpackage.j90;
import defpackage.k34;
import defpackage.m12;
import defpackage.nh3;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import defpackage.z33;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.t;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.sequences.SequencesKt__SequencesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class Regex implements Serializable {
    public static final a Companion = new a(null);
    private Set<? extends RegexOption> _options;
    private final Pattern nativePattern;

    private static final class Serialized implements Serializable {
        public static final a Companion = new a(null);
        private static final long serialVersionUID = 0;
        private final int flags;
        private final String pattern;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(ce0 ce0Var) {
                this();
            }
        }

        public Serialized(String str, int i) {
            pn1.f(str, "pattern");
            this.pattern = str;
            this.flags = i;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.pattern, this.flags);
            pn1.e(patternCompile, "compile(pattern, flags)");
            return new Regex(patternCompile);
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPattern() {
            return this.pattern;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int i) {
            return (i & 2) != 0 ? i | 64 : i;
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$findAll$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements e31<m12, m12> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1, m12.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // defpackage.e31
        public final m12 invoke(m12 m12Var) {
            pn1.f(m12Var, "p0");
            return m12Var.next();
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$splitToSequence$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VSYNC_HELPER, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE}, m = "invokeSuspend")
    static final class C08301 extends RestrictedSuspendLambda implements s31<oh3<? super String>, o40<? super k34>, Object> {
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $limit;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08301(CharSequence charSequence, int i, o40<? super C08301> o40Var) {
            super(2, o40Var);
            this.$input = charSequence;
            this.$limit = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            C08301 c08301 = Regex.this.new C08301(this.$input, this.$limit, o40Var);
            c08301.L$0 = obj;
            return c08301;
        }

        @Override // defpackage.s31
        public final Object invoke(oh3<? super String> oh3Var, o40<? super k34> o40Var) {
            return ((C08301) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0072 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x009e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0070 -> B:21:0x0073). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C08301 c08301;
            oh3 oh3Var;
            Matcher matcher;
            int i;
            String string;
            String string2;
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i2 = this.label;
            if (i2 == 0) {
                p83.b(obj);
                oh3 oh3Var2 = (oh3) this.L$0;
                Matcher matcher2 = Regex.this.nativePattern.matcher(this.$input);
                if (this.$limit != 1 && matcher2.find()) {
                    int iEnd = 0;
                    c08301 = this;
                    oh3Var = oh3Var2;
                    matcher = matcher2;
                    i = 0;
                    string = c08301.$input.subSequence(iEnd, matcher.start()).toString();
                    c08301.L$0 = oh3Var;
                    c08301.L$1 = matcher;
                    c08301.I$0 = i;
                    c08301.label = 2;
                    if (oh3Var.a(string, c08301) == objD) {
                    }
                    iEnd = matcher.end();
                    i++;
                    if (i != c08301.$limit - 1) {
                    }
                    CharSequence charSequence = c08301.$input;
                    string2 = charSequence.subSequence(iEnd, charSequence.length()).toString();
                    c08301.L$0 = null;
                    c08301.L$1 = null;
                    c08301.label = 3;
                    if (oh3Var.a(string2, c08301) == objD) {
                    }
                    return k34.f23233a;
                }
                String string3 = this.$input.toString();
                this.label = 1;
                if (oh3Var2.a(string3, this) == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p83.b(obj);
                        return k34.f23233a;
                    }
                    i = this.I$0;
                    Matcher matcher3 = (Matcher) this.L$1;
                    oh3Var = (oh3) this.L$0;
                    p83.b(obj);
                    c08301 = this;
                    matcher = matcher3;
                    iEnd = matcher.end();
                    i++;
                    if (i != c08301.$limit - 1 || !matcher.find()) {
                        CharSequence charSequence2 = c08301.$input;
                        string2 = charSequence2.subSequence(iEnd, charSequence2.length()).toString();
                        c08301.L$0 = null;
                        c08301.L$1 = null;
                        c08301.label = 3;
                        if (oh3Var.a(string2, c08301) == objD) {
                            return objD;
                        }
                        return k34.f23233a;
                    }
                    string = c08301.$input.subSequence(iEnd, matcher.start()).toString();
                    c08301.L$0 = oh3Var;
                    c08301.L$1 = matcher;
                    c08301.I$0 = i;
                    c08301.label = 2;
                    if (oh3Var.a(string, c08301) == objD) {
                        return objD;
                    }
                    iEnd = matcher.end();
                    i++;
                    if (i != c08301.$limit - 1) {
                    }
                    CharSequence charSequence22 = c08301.$input;
                    string2 = charSequence22.subSequence(iEnd, charSequence22.length()).toString();
                    c08301.L$0 = null;
                    c08301.L$1 = null;
                    c08301.label = 3;
                    if (oh3Var.a(string2, c08301) == objD) {
                    }
                    return k34.f23233a;
                }
                p83.b(obj);
            }
            return k34.f23233a;
        }
    }

    public Regex(Pattern pattern) {
        pn1.f(pattern, "nativePattern");
        this.nativePattern = pattern;
    }

    public static /* synthetic */ m12 find$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.find(charSequence, i);
    }

    public static /* synthetic */ nh3 findAll$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.findAll(charSequence, i);
    }

    public static /* synthetic */ List split$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.split(charSequence, i);
    }

    public static /* synthetic */ nh3 splitToSequence$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.splitToSequence(charSequence, i);
    }

    private final Object writeReplace() {
        String strPattern = this.nativePattern.pattern();
        pn1.e(strPattern, "nativePattern.pattern()");
        return new Serialized(strPattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(CharSequence charSequence) {
        pn1.f(charSequence, "input");
        return this.nativePattern.matcher(charSequence).find();
    }

    public final m12 find(CharSequence charSequence, int i) {
        pn1.f(charSequence, "input");
        Matcher matcher = this.nativePattern.matcher(charSequence);
        pn1.e(matcher, "nativePattern.matcher(input)");
        return f.f(matcher, i, charSequence);
    }

    public final nh3<m12> findAll(final CharSequence charSequence, final int i) {
        pn1.f(charSequence, "input");
        if (i >= 0 && i <= charSequence.length()) {
            return SequencesKt__SequencesKt.h(new c31<m12>() { // from class: kotlin.text.Regex.findAll.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // defpackage.c31
                public final m12 invoke() {
                    return Regex.this.find(charSequence, i);
                }
            }, AnonymousClass2.INSTANCE);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i + ", input length: " + charSequence.length());
    }

    public final Set<RegexOption> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        final int iFlags = this.nativePattern.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(RegexOption.class);
        pn1.e(enumSetAllOf, "fromInt$lambda$1");
        t.E(enumSetAllOf, new e31<RegexOption, Boolean>() { // from class: kotlin.text.Regex$special$$inlined$fromInt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public final Boolean invoke(RegexOption regexOption) {
                RegexOption regexOption2 = regexOption;
                return Boolean.valueOf((iFlags & regexOption2.getMask()) == regexOption2.getValue());
            }
        });
        Set<RegexOption> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        pn1.e(setUnmodifiableSet, "unmodifiableSet(EnumSet.…mask == it.value }\n    })");
        this._options = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    public final String getPattern() {
        String strPattern = this.nativePattern.pattern();
        pn1.e(strPattern, "nativePattern.pattern()");
        return strPattern;
    }

    public final m12 matchAt(CharSequence charSequence, int i) {
        pn1.f(charSequence, "input");
        Matcher matcherRegion = this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length());
        if (!matcherRegion.lookingAt()) {
            return null;
        }
        pn1.e(matcherRegion, "this");
        return new MatcherMatchResult(matcherRegion, charSequence);
    }

    public final m12 matchEntire(CharSequence charSequence) {
        pn1.f(charSequence, "input");
        Matcher matcher = this.nativePattern.matcher(charSequence);
        pn1.e(matcher, "nativePattern.matcher(input)");
        return f.g(matcher, charSequence);
    }

    public final boolean matches(CharSequence charSequence) {
        pn1.f(charSequence, "input");
        return this.nativePattern.matcher(charSequence).matches();
    }

    public final boolean matchesAt(CharSequence charSequence, int i) {
        pn1.f(charSequence, "input");
        return this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length()).lookingAt();
    }

    public final String replace(CharSequence charSequence, String str) {
        pn1.f(charSequence, "input");
        pn1.f(str, "replacement");
        String strReplaceAll = this.nativePattern.matcher(charSequence).replaceAll(str);
        pn1.e(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return strReplaceAll;
    }

    public final String replaceFirst(CharSequence charSequence, String str) {
        pn1.f(charSequence, "input");
        pn1.f(str, "replacement");
        String strReplaceFirst = this.nativePattern.matcher(charSequence).replaceFirst(str);
        pn1.e(strReplaceFirst, "nativePattern.matcher(in…replaceFirst(replacement)");
        return strReplaceFirst;
    }

    public final List<String> split(CharSequence charSequence, int i) {
        pn1.f(charSequence, "input");
        StringsKt__StringsKt.d0(i);
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return kotlin.collections.n.e(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? z33.d(i, 10) : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final nh3<String> splitToSequence(CharSequence charSequence, int i) {
        pn1.f(charSequence, "input");
        StringsKt__StringsKt.d0(i);
        return kotlin.sequences.e.b(new C08301(charSequence, i, null));
    }

    public final Pattern toPattern() {
        return this.nativePattern;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        pn1.e(string, "nativePattern.toString()");
        return string;
    }

    public final String replace(CharSequence charSequence, e31<? super m12, ? extends CharSequence> e31Var) {
        pn1.f(charSequence, "input");
        pn1.f(e31Var, "transform");
        int iIntValue = 0;
        m12 m12VarFind$default = find$default(this, charSequence, 0, 2, null);
        if (m12VarFind$default == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, iIntValue, m12VarFind$default.a().getStart().intValue());
            sb.append(e31Var.invoke(m12VarFind$default));
            iIntValue = m12VarFind$default.a().getEndInclusive().intValue() + 1;
            m12VarFind$default = m12VarFind$default.next();
            if (iIntValue >= length) {
                break;
            }
        } while (m12VarFind$default != null);
        if (iIntValue < length) {
            sb.append(charSequence, iIntValue, length);
        }
        String string = sb.toString();
        pn1.e(string, "sb.toString()");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str) {
        pn1.f(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        pn1.e(patternCompile, "compile(pattern)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str, RegexOption regexOption) {
        pn1.f(str, "pattern");
        pn1.f(regexOption, "option");
        Pattern patternCompile = Pattern.compile(str, Companion.b(regexOption.getValue()));
        pn1.e(patternCompile, "compile(pattern, ensureUnicodeCase(option.value))");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str, Set<? extends RegexOption> set) {
        pn1.f(str, "pattern");
        pn1.f(set, "options");
        Pattern patternCompile = Pattern.compile(str, Companion.b(f.j(set)));
        pn1.e(patternCompile, "compile(pattern, ensureU…odeCase(options.toInt()))");
        this(patternCompile);
    }
}
