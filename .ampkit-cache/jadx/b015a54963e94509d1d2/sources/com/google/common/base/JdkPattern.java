package com.google.common.base;

import defpackage.nz2;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class JdkPattern extends b implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern pattern;

    private static final class a extends com.google.common.base.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matcher f11019a;

        a(Matcher matcher) {
            this.f11019a = (Matcher) nz2.p(matcher);
        }

        @Override // com.google.common.base.a
        public boolean a() {
            return this.f11019a.find();
        }
    }

    JdkPattern(Pattern pattern) {
        this.pattern = (Pattern) nz2.p(pattern);
    }

    @Override // com.google.common.base.b
    public int flags() {
        return this.pattern.flags();
    }

    @Override // com.google.common.base.b
    public com.google.common.base.a matcher(CharSequence charSequence) {
        return new a(this.pattern.matcher(charSequence));
    }

    @Override // com.google.common.base.b
    public String pattern() {
        return this.pattern.pattern();
    }

    @Override // com.google.common.base.b
    public String toString() {
        return this.pattern.toString();
    }
}
