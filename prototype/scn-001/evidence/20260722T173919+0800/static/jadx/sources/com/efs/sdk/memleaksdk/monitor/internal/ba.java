package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.lr4;
import defpackage.pn1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ba {

    public static abstract class a extends ba {

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0394a extends a {

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$a, reason: collision with other inner class name */
            public static final class C0395a extends AbstractC0394a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final long f8555a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final int f8556b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final long f8557c;
                private final long d;
                private final long e;
                private final long f;
                private final int g;
                private final List<b> h;
                private final List<C0396a> i;

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$a$a, reason: collision with other inner class name */
                public static final class C0396a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final long f8558a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final int f8559b;

                    public C0396a(long j, int i) {
                        this.f8558a = j;
                        this.f8559b = i;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0396a)) {
                            return false;
                        }
                        C0396a c0396a = (C0396a) obj;
                        return this.f8558a == c0396a.f8558a && this.f8559b == c0396a.f8559b;
                    }

                    public int hashCode() {
                        return (lr4.a(this.f8558a) * 31) + this.f8559b;
                    }

                    public String toString() {
                        return "FieldRecord(nameStringId=" + this.f8558a + ", type=" + this.f8559b + ")";
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$a$b */
                public static final class b {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final long f8560a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final cb f8561b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final int f8562c;

                    public b(long j, int i, cb cbVar) {
                        pn1.f(cbVar, "value");
                        this.f8560a = j;
                        this.f8562c = i;
                        this.f8561b = cbVar;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof b)) {
                            return false;
                        }
                        b bVar = (b) obj;
                        return this.f8560a == bVar.f8560a && this.f8562c == bVar.f8562c && pn1.a(this.f8561b, bVar.f8561b);
                    }

                    public int hashCode() {
                        int iA = ((lr4.a(this.f8560a) * 31) + this.f8562c) * 31;
                        cb cbVar = this.f8561b;
                        return iA + (cbVar != null ? cbVar.hashCode() : 0);
                    }

                    public String toString() {
                        return "StaticFieldRecord(nameStringId=" + this.f8560a + ", type=" + this.f8562c + ", value=" + this.f8561b + ")";
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0395a(long j, int i, long j2, long j3, long j4, long j5, int i2, List<b> list, List<C0396a> list2) {
                    super((byte) 0);
                    pn1.f(list, "staticFields");
                    pn1.f(list2, "fields");
                    this.f8555a = j;
                    this.f8556b = i;
                    this.f8557c = j2;
                    this.d = j3;
                    this.e = j4;
                    this.f = j5;
                    this.g = i2;
                    this.h = list;
                    this.i = list2;
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$b */
            public static final class b extends AbstractC0394a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final byte[] f8563a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final long f8564b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final int f8565c;
                private final long d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(long j, int i, long j2, byte[] bArr) {
                    super((byte) 0);
                    pn1.f(bArr, "fieldValues");
                    this.f8564b = j;
                    this.f8565c = i;
                    this.d = j2;
                    this.f8563a = bArr;
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$c */
            public static final class c extends AbstractC0394a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final long[] f8566a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final long f8567b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final int f8568c;
                private final long d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(long j, int i, long j2, long[] jArr) {
                    super((byte) 0);
                    pn1.f(jArr, "elementIds");
                    this.f8567b = j;
                    this.f8568c = i;
                    this.d = j2;
                    this.f8566a = jArr;
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d */
            public static abstract class d extends AbstractC0394a {

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$a, reason: collision with other inner class name */
                public static final class C0397a extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final boolean[] f8569a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private final long f8570b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final int f8571c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0397a(long j, int i, boolean[] zArr) {
                        super((byte) 0);
                        pn1.f(zArr, "array");
                        this.f8570b = j;
                        this.f8571c = i;
                        this.f8569a = zArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$b */
                public static final class b extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final byte[] f8572a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private final long f8573b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final int f8574c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(long j, int i, byte[] bArr) {
                        super((byte) 0);
                        pn1.f(bArr, "array");
                        this.f8573b = j;
                        this.f8574c = i;
                        this.f8572a = bArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$c */
                public static final class c extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final char[] f8575a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private final long f8576b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final int f8577c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(long j, int i, char[] cArr) {
                        super((byte) 0);
                        pn1.f(cArr, "array");
                        this.f8576b = j;
                        this.f8577c = i;
                        this.f8575a = cArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$d, reason: collision with other inner class name */
                public static final class C0398d extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final double[] f8578a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private final long f8579b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final int f8580c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0398d(long j, int i, double[] dArr) {
                        super((byte) 0);
                        pn1.f(dArr, "array");
                        this.f8579b = j;
                        this.f8580c = i;
                        this.f8578a = dArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$e */
                public static final class e extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final float[] f8581a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private final long f8582b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final int f8583c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public e(long j, int i, float[] fArr) {
                        super((byte) 0);
                        pn1.f(fArr, "array");
                        this.f8582b = j;
                        this.f8583c = i;
                        this.f8581a = fArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$f */
                public static final class f extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final int[] f8584a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private final long f8585b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final int f8586c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public f(long j, int i, int[] iArr) {
                        super((byte) 0);
                        pn1.f(iArr, "array");
                        this.f8585b = j;
                        this.f8586c = i;
                        this.f8584a = iArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$g */
                public static final class g extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final long[] f8587a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private final long f8588b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final int f8589c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public g(long j, int i, long[] jArr) {
                        super((byte) 0);
                        pn1.f(jArr, "array");
                        this.f8588b = j;
                        this.f8589c = i;
                        this.f8587a = jArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$h */
                public static final class h extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final short[] f8590a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private final long f8591b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private final int f8592c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public h(long j, int i, short[] sArr) {
                        super((byte) 0);
                        pn1.f(sArr, "array");
                        this.f8591b = j;
                        this.f8592c = i;
                        this.f8590a = sArr;
                    }
                }

                private d() {
                    super((byte) 0);
                }

                public /* synthetic */ d(byte b2) {
                    this();
                }
            }

            private AbstractC0394a() {
                super((byte) 0);
            }

            public /* synthetic */ AbstractC0394a(byte b2) {
                this();
            }
        }

        private a() {
            super((byte) 0);
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    private ba() {
    }

    public /* synthetic */ ba(byte b2) {
        this();
    }
}
