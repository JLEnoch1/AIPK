package com.google.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import defpackage.o31;
import defpackage.sl2;
import defpackage.xz2;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class Predicates {

    private static class AndPredicate<T> implements xz2<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends xz2<? super T>> components;

        @Override // defpackage.xz2
        public boolean apply(T t) {
            for (int i = 0; i < this.components.size(); i++) {
                if (!this.components.get(i).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        @Override // defpackage.xz2
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof AndPredicate) {
                return this.components.equals(((AndPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.j("and", this.components);
        }

        private AndPredicate(List<? extends xz2<? super T>> list) {
            this.components = list;
        }
    }

    private static class CompositionPredicate<A, B> implements xz2<A>, Serializable {
        private static final long serialVersionUID = 0;
        final o31<A, ? extends B> f;
        final xz2<B> p;

        @Override // defpackage.xz2
        public boolean apply(A a2) {
            return this.p.apply(this.f.apply(a2));
        }

        @Override // defpackage.xz2
        public boolean equals(@CheckForNull Object obj) {
            if (!(obj instanceof CompositionPredicate)) {
                return false;
            }
            CompositionPredicate compositionPredicate = (CompositionPredicate) obj;
            return this.f.equals(compositionPredicate.f) && this.p.equals(compositionPredicate.p);
        }

        public int hashCode() {
            return this.f.hashCode() ^ this.p.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.p);
            String strValueOf2 = String.valueOf(this.f);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append("(");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }

        private CompositionPredicate(xz2<B> xz2Var, o31<A, ? extends B> o31Var) {
            this.p = (xz2) nz2.p(xz2Var);
            this.f = (o31) nz2.p(o31Var);
        }
    }

    private static class ContainsPatternFromStringPredicate extends ContainsPatternPredicate {
        private static final long serialVersionUID = 0;

        ContainsPatternFromStringPredicate(String str) {
            super(g.a(str));
        }

        @Override // com.google.common.base.Predicates.ContainsPatternPredicate
        public String toString() {
            String strPattern = this.pattern.pattern();
            StringBuilder sb = new StringBuilder(String.valueOf(strPattern).length() + 28);
            sb.append("Predicates.containsPattern(");
            sb.append(strPattern);
            sb.append(")");
            return sb.toString();
        }
    }

    private static class ContainsPatternPredicate implements xz2<CharSequence>, Serializable {
        private static final long serialVersionUID = 0;
        final b pattern;

        ContainsPatternPredicate(b bVar) {
            this.pattern = (b) nz2.p(bVar);
        }

        @Override // defpackage.xz2
        public boolean equals(@CheckForNull Object obj) {
            if (!(obj instanceof ContainsPatternPredicate)) {
                return false;
            }
            ContainsPatternPredicate containsPatternPredicate = (ContainsPatternPredicate) obj;
            return sl2.a(this.pattern.pattern(), containsPatternPredicate.pattern.pattern()) && this.pattern.flags() == containsPatternPredicate.pattern.flags();
        }

        public int hashCode() {
            return sl2.b(this.pattern.pattern(), Integer.valueOf(this.pattern.flags()));
        }

        public String toString() {
            String string = d.b(this.pattern).d("pattern", this.pattern.pattern()).b("pattern.flags", this.pattern.flags()).toString();
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 21);
            sb.append("Predicates.contains(");
            sb.append(string);
            sb.append(")");
            return sb.toString();
        }

        @Override // defpackage.xz2
        public boolean apply(CharSequence charSequence) {
            return this.pattern.matcher(charSequence).a();
        }
    }

    private static class InPredicate<T> implements xz2<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Collection<?> target;

        @Override // defpackage.xz2
        public boolean apply(T t) {
            try {
                return this.target.contains(t);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // defpackage.xz2
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof InPredicate) {
                return this.target.equals(((InPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.target);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 15);
            sb.append("Predicates.in(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }

        private InPredicate(Collection<?> collection) {
            this.target = (Collection) nz2.p(collection);
        }
    }

    private static class InstanceOfPredicate<T> implements xz2<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        @Override // defpackage.xz2
        public boolean apply(T t) {
            return this.clazz.isInstance(t);
        }

        @Override // defpackage.xz2
        public boolean equals(@CheckForNull Object obj) {
            return (obj instanceof InstanceOfPredicate) && this.clazz == ((InstanceOfPredicate) obj).clazz;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            String name = this.clazz.getName();
            StringBuilder sb = new StringBuilder(name.length() + 23);
            sb.append("Predicates.instanceOf(");
            sb.append(name);
            sb.append(")");
            return sb.toString();
        }

        private InstanceOfPredicate(Class<?> cls) {
            this.clazz = (Class) nz2.p(cls);
        }
    }

    private static class IsEqualToPredicate implements xz2<Object>, Serializable {
        private static final long serialVersionUID = 0;
        private final Object target;

        @Override // defpackage.xz2
        public boolean apply(@CheckForNull Object obj) {
            return this.target.equals(obj);
        }

        @Override // defpackage.xz2
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof IsEqualToPredicate) {
                return this.target.equals(((IsEqualToPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.target);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
            sb.append("Predicates.equalTo(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }

        <T> xz2<T> withNarrowedType() {
            return this;
        }

        private IsEqualToPredicate(Object obj) {
            this.target = obj;
        }
    }

    private static class NotPredicate<T> implements xz2<T>, Serializable {
        private static final long serialVersionUID = 0;
        final xz2<T> predicate;

        NotPredicate(xz2<T> xz2Var) {
            this.predicate = (xz2) nz2.p(xz2Var);
        }

        @Override // defpackage.xz2
        public boolean apply(T t) {
            return !this.predicate.apply(t);
        }

        @Override // defpackage.xz2
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof NotPredicate) {
                return this.predicate.equals(((NotPredicate) obj).predicate);
            }
            return false;
        }

        public int hashCode() {
            return ~this.predicate.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.predicate);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 16);
            sb.append("Predicates.not(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    enum ObjectPredicate implements xz2<Object> {
        ALWAYS_TRUE { // from class: com.google.common.base.Predicates.ObjectPredicate.1
            @Override // com.google.common.base.Predicates.ObjectPredicate, defpackage.xz2
            public boolean apply(@CheckForNull Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.google.common.base.Predicates.ObjectPredicate.2
            @Override // com.google.common.base.Predicates.ObjectPredicate, defpackage.xz2
            public boolean apply(@CheckForNull Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.3
            @Override // com.google.common.base.Predicates.ObjectPredicate, defpackage.xz2
            public boolean apply(@CheckForNull Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.4
            @Override // com.google.common.base.Predicates.ObjectPredicate, defpackage.xz2
            public boolean apply(@CheckForNull Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        @Override // defpackage.xz2
        @CanIgnoreReturnValue
        public abstract /* synthetic */ boolean apply(Object obj);

        <T> xz2<T> withNarrowedType() {
            return this;
        }
    }

    private static class OrPredicate<T> implements xz2<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends xz2<? super T>> components;

        @Override // defpackage.xz2
        public boolean apply(T t) {
            for (int i = 0; i < this.components.size(); i++) {
                if (this.components.get(i).apply(t)) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.xz2
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof OrPredicate) {
                return this.components.equals(((OrPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.j("or", this.components);
        }

        private OrPredicate(List<? extends xz2<? super T>> list) {
            this.components = list;
        }
    }

    private static class SubtypeOfPredicate implements xz2<Class<?>>, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        @Override // defpackage.xz2
        public boolean equals(@CheckForNull Object obj) {
            return (obj instanceof SubtypeOfPredicate) && this.clazz == ((SubtypeOfPredicate) obj).clazz;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            String name = this.clazz.getName();
            StringBuilder sb = new StringBuilder(name.length() + 22);
            sb.append("Predicates.subtypeOf(");
            sb.append(name);
            sb.append(")");
            return sb.toString();
        }

        private SubtypeOfPredicate(Class<?> cls) {
            this.clazz = (Class) nz2.p(cls);
        }

        @Override // defpackage.xz2
        public boolean apply(Class<?> cls) {
            return this.clazz.isAssignableFrom(cls);
        }
    }

    public static <T> xz2<T> b() {
        return ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static <T> xz2<T> c(xz2<? super T> xz2Var, xz2<? super T> xz2Var2) {
        return new AndPredicate(d((xz2) nz2.p(xz2Var), (xz2) nz2.p(xz2Var2)));
    }

    private static <T> List<xz2<? super T>> d(xz2<? super T> xz2Var, xz2<? super T> xz2Var2) {
        return Arrays.asList(xz2Var, xz2Var2);
    }

    public static <A, B> xz2<A> e(xz2<B> xz2Var, o31<A, ? extends B> o31Var) {
        return new CompositionPredicate(xz2Var, o31Var);
    }

    public static <T> xz2<T> f(T t) {
        return t == null ? h() : new IsEqualToPredicate(t).withNarrowedType();
    }

    public static <T> xz2<T> g(Collection<? extends T> collection) {
        return new InPredicate(collection);
    }

    public static <T> xz2<T> h() {
        return ObjectPredicate.IS_NULL.withNarrowedType();
    }

    public static <T> xz2<T> i(xz2<T> xz2Var) {
        return new NotPredicate(xz2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String j(String str, Iterable<?> iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
