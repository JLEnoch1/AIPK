package com.google.common.math;

import com.google.errorprone.annotations.concurrent.LazyInit;
import defpackage.nz2;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f11474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f11475b;

        public d a(double d) {
            nz2.d(!Double.isNaN(d));
            return com.google.common.math.b.c(d) ? new C0466d(d, this.f11475b - (this.f11474a * d)) : new e(this.f11474a);
        }

        private b(double d, double d2) {
            this.f11474a = d;
            this.f11475b = d2;
        }
    }

    private static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f11476a = new c();

        private c() {
        }

        public String toString() {
            return "NaN";
        }
    }

    /* JADX INFO: renamed from: com.google.common.math.d$d, reason: collision with other inner class name */
    private static final class C0466d extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f11477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final double f11478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        @LazyInit
        d f11479c = null;

        C0466d(double d, double d2) {
            this.f11477a = d;
            this.f11478b = d2;
        }

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.f11477a), Double.valueOf(this.f11478b));
        }
    }

    private static final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f11480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        @LazyInit
        d f11481b = null;

        e(double d) {
            this.f11480a = d;
        }

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.f11480a));
        }
    }

    public static d a() {
        return c.f11476a;
    }

    public static d b(double d) {
        nz2.d(com.google.common.math.b.c(d));
        return new C0466d(0.0d, d);
    }

    public static b c(double d, double d2) {
        nz2.d(com.google.common.math.b.c(d) && com.google.common.math.b.c(d2));
        return new b(d, d2);
    }

    public static d d(double d) {
        nz2.d(com.google.common.math.b.c(d));
        return new e(d);
    }
}
