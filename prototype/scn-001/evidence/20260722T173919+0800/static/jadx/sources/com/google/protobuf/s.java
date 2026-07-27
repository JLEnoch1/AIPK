package com.google.protobuf;

import com.google.protobuf.x;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
final class s implements Comparable<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f11756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FieldType f11757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f11758c;
    private final int d;
    private final Field e;
    private final int f;
    private final boolean g;
    private final boolean h;
    private final Field i;
    private final Class<?> j;
    private final Object k;
    private final x.e l;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11759a;

        static {
            int[] iArr = new int[FieldType.values().length];
            f11759a = iArr;
            try {
                iArr[FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11759a[FieldType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11759a[FieldType.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11759a[FieldType.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(s sVar) {
        return this.d - sVar.d;
    }

    public Field c() {
        return this.i;
    }

    public x.e d() {
        return this.l;
    }

    public Field e() {
        return this.f11756a;
    }

    public int f() {
        return this.d;
    }

    public Object g() {
        return this.k;
    }

    public FieldType getType() {
        return this.f11757b;
    }

    public Class<?> h() {
        int i = a.f11759a[this.f11757b.ordinal()];
        if (i == 1 || i == 2) {
            Field field = this.f11756a;
            return field != null ? field.getType() : this.j;
        }
        if (i == 3 || i == 4) {
            return this.f11758c;
        }
        return null;
    }

    public r0 i() {
        return null;
    }

    public Field j() {
        return this.e;
    }

    public int k() {
        return this.f;
    }

    public boolean l() {
        return this.h;
    }

    public boolean m() {
        return this.g;
    }
}
