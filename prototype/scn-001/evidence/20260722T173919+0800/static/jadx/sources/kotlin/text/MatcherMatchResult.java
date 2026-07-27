package kotlin.text;

import defpackage.em1;
import defpackage.l12;
import defpackage.m12;
import defpackage.pn1;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes5.dex */
final class MatcherMatchResult implements m12 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f23493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f23494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l12 f23495c;

    public MatcherMatchResult(Matcher matcher, CharSequence charSequence) {
        pn1.f(matcher, "matcher");
        pn1.f(charSequence, "input");
        this.f23493a = matcher;
        this.f23494b = charSequence;
        this.f23495c = new MatcherMatchResult$groups$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult c() {
        return this.f23493a;
    }

    @Override // defpackage.m12
    public em1 a() {
        return f.h(c());
    }

    @Override // defpackage.m12
    public String getValue() {
        String strGroup = c().group();
        pn1.e(strGroup, "matchResult.group()");
        return strGroup;
    }

    @Override // defpackage.m12
    public m12 next() {
        int iEnd = c().end() + (c().end() == c().start() ? 1 : 0);
        if (iEnd > this.f23494b.length()) {
            return null;
        }
        Matcher matcher = this.f23493a.pattern().matcher(this.f23494b);
        pn1.e(matcher, "matcher.pattern().matcher(input)");
        return f.f(matcher, iEnd, this.f23494b);
    }
}
