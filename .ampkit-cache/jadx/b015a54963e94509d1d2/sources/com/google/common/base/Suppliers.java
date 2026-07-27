package com.google.common.base;

import defpackage.dr3;
import defpackage.nz2;
import defpackage.o31;
import defpackage.sl2;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class Suppliers {

    static class ExpiringMemoizingSupplier<T> implements dr3<T>, Serializable {
        private static final long serialVersionUID = 0;
        final dr3<T> delegate;
        final long durationNanos;
        volatile transient long expirationNanos;

        @CheckForNull
        volatile transient T value;

        ExpiringMemoizingSupplier(dr3<T> dr3Var, long j, TimeUnit timeUnit) {
            this.delegate = (dr3) nz2.p(dr3Var);
            this.durationNanos = timeUnit.toNanos(j);
            nz2.j(j > 0, "duration (%s %s) must be > 0", j, timeUnit);
        }

        @Override // defpackage.dr3
        public T get() {
            long j = this.expirationNanos;
            long jH = g.h();
            if (j == 0 || jH - j >= 0) {
                synchronized (this) {
                    if (j == this.expirationNanos) {
                        T t = this.delegate.get();
                        this.value = t;
                        long j2 = jH + this.durationNanos;
                        if (j2 == 0) {
                            j2 = 1;
                        }
                        this.expirationNanos = j2;
                        return t;
                    }
                }
            }
            return (T) e.a(this.value);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.delegate);
            long j = this.durationNanos;
            StringBuilder sb = new StringBuilder(strValueOf.length() + 62);
            sb.append("Suppliers.memoizeWithExpiration(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(j);
            sb.append(", NANOS)");
            return sb.toString();
        }
    }

    static class MemoizingSupplier<T> implements dr3<T>, Serializable {
        private static final long serialVersionUID = 0;
        final dr3<T> delegate;
        volatile transient boolean initialized;

        @CheckForNull
        transient T value;

        MemoizingSupplier(dr3<T> dr3Var) {
            this.delegate = (dr3) nz2.p(dr3Var);
        }

        @Override // defpackage.dr3
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        T t = this.delegate.get();
                        this.value = t;
                        this.initialized = true;
                        return t;
                    }
                }
            }
            return (T) e.a(this.value);
        }

        public String toString() {
            Object string;
            if (this.initialized) {
                String strValueOf = String.valueOf(this.value);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(strValueOf);
                sb.append(">");
                string = sb.toString();
            } else {
                string = this.delegate;
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    private static class SupplierComposition<F, T> implements dr3<T>, Serializable {
        private static final long serialVersionUID = 0;
        final o31<? super F, T> function;
        final dr3<F> supplier;

        SupplierComposition(o31<? super F, T> o31Var, dr3<F> dr3Var) {
            this.function = (o31) nz2.p(o31Var);
            this.supplier = (dr3) nz2.p(dr3Var);
        }

        public boolean equals(@CheckForNull Object obj) {
            if (!(obj instanceof SupplierComposition)) {
                return false;
            }
            SupplierComposition supplierComposition = (SupplierComposition) obj;
            return this.function.equals(supplierComposition.function) && this.supplier.equals(supplierComposition.supplier);
        }

        @Override // defpackage.dr3
        public T get() {
            return this.function.apply(this.supplier.get());
        }

        public int hashCode() {
            return sl2.b(this.function, this.supplier);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.function);
            String strValueOf2 = String.valueOf(this.supplier);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 21 + strValueOf2.length());
            sb.append("Suppliers.compose(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    private enum SupplierFunctionImpl implements o31 {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }

        @Override // defpackage.o31
        @CheckForNull
        public Object apply(dr3<Object> dr3Var) {
            return dr3Var.get();
        }
    }

    private static class SupplierOfInstance<T> implements dr3<T>, Serializable {
        private static final long serialVersionUID = 0;
        final T instance;

        SupplierOfInstance(T t) {
            this.instance = t;
        }

        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof SupplierOfInstance) {
                return sl2.a(this.instance, ((SupplierOfInstance) obj).instance);
            }
            return false;
        }

        @Override // defpackage.dr3
        public T get() {
            return this.instance;
        }

        public int hashCode() {
            return sl2.b(this.instance);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.instance);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
            sb.append("Suppliers.ofInstance(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    private static class ThreadSafeSupplier<T> implements dr3<T>, Serializable {
        private static final long serialVersionUID = 0;
        final dr3<T> delegate;

        ThreadSafeSupplier(dr3<T> dr3Var) {
            this.delegate = (dr3) nz2.p(dr3Var);
        }

        @Override // defpackage.dr3
        public T get() {
            T t;
            synchronized (this.delegate) {
                t = this.delegate.get();
            }
            return t;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.delegate);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
            sb.append("Suppliers.synchronizedSupplier(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    public static <T> dr3<T> a(T t) {
        return new SupplierOfInstance(t);
    }
}
