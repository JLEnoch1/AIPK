package com.google.android.gms.common.server.response;

import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.g12;
import defpackage.jb3;
import defpackage.mz2;
import defpackage.ok;
import defpackage.rl2;
import defpackage.vr1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FastJsonResponse {

    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final com.google.android.gms.common.server.response.a CREATOR = new com.google.android.gms.common.server.response.a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f10580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final boolean f10581c;
        protected final int d;
        protected final boolean e;

        @NonNull
        protected final String f;
        protected final int g;

        @Nullable
        protected final Class h;

        @Nullable
        protected final String i;
        private zan j;

        @Nullable
        private final a k;

        Field(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, @Nullable String str2, @Nullable zaa zaaVar) {
            this.f10579a = i;
            this.f10580b = i2;
            this.f10581c = z;
            this.d = i3;
            this.e = z2;
            this.f = str;
            this.g = i4;
            if (str2 == null) {
                this.h = null;
                this.i = null;
            } else {
                this.h = SafeParcelResponse.class;
                this.i = str2;
            }
            if (zaaVar == null) {
                this.k = null;
            } else {
                this.k = zaaVar.q();
            }
        }

        @NonNull
        public final Object D(@NonNull Object obj) {
            mz2.k(this.k);
            return this.k.b(obj);
        }

        @Nullable
        final String E() {
            String str = this.i;
            if (str == null) {
                return null;
            }
            return str;
        }

        @NonNull
        public final Map F() {
            mz2.k(this.i);
            mz2.k(this.j);
            return (Map) mz2.k(this.j.r(this.i));
        }

        public final void H(zan zanVar) {
            this.j = zanVar;
        }

        public final boolean I() {
            return this.k != null;
        }

        public int q() {
            return this.g;
        }

        @NonNull
        public final String toString() {
            rl2.a aVarA = rl2.c(this).a("versionCode", Integer.valueOf(this.f10579a)).a("typeIn", Integer.valueOf(this.f10580b)).a("typeInArray", Boolean.valueOf(this.f10581c)).a("typeOut", Integer.valueOf(this.d)).a("typeOutArray", Boolean.valueOf(this.e)).a("outputFieldName", this.f).a("safeParcelFieldId", Integer.valueOf(this.g)).a("concreteTypeName", E());
            Class cls = this.h;
            if (cls != null) {
                aVarA.a("concreteType.class", cls.getCanonicalName());
            }
            a aVar = this.k;
            if (aVar != null) {
                aVarA.a("converterName", aVar.getClass().getCanonicalName());
            }
            return aVarA.toString();
        }

        @Nullable
        final zaa w() {
            a aVar = this.k;
            if (aVar == null) {
                return null;
            }
            return zaa.d(aVar);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            int i2 = this.f10579a;
            int iA = jb3.a(parcel);
            jb3.j(parcel, 1, i2);
            jb3.j(parcel, 2, this.f10580b);
            jb3.c(parcel, 3, this.f10581c);
            jb3.j(parcel, 4, this.d);
            jb3.c(parcel, 5, this.e);
            jb3.q(parcel, 6, this.f, false);
            jb3.j(parcel, 7, q());
            jb3.q(parcel, 8, E(), false);
            jb3.o(parcel, 9, w(), i, false);
            jb3.b(parcel, iA);
        }
    }

    public interface a<I, O> {
        @NonNull
        Object b(@NonNull Object obj);
    }

    @NonNull
    protected static final Object f(@NonNull Field field, @Nullable Object obj) {
        return field.k != null ? field.D(obj) : obj;
    }

    private static final void g(StringBuilder sb, Field field, Object obj) {
        int i = field.f10580b;
        if (i == 11) {
            Class cls = field.h;
            mz2.k(cls);
            sb.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(vr1.a((String) obj));
            sb.append("\"");
        }
    }

    @NonNull
    public abstract Map<String, Field<?, ?>> a();

    @Nullable
    protected Object b(@NonNull Field field) {
        String str = field.f;
        if (field.h == null) {
            return c(str);
        }
        mz2.p(c(str) == null, "Concrete field shouldn't be value object: %s", field.f);
        try {
            return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), new Class[0]).invoke(this, new Object[0]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Nullable
    protected abstract Object c(@NonNull String str);

    protected boolean d(@NonNull Field field) {
        if (field.d != 11) {
            return e(field.f);
        }
        if (field.e) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    protected abstract boolean e(@NonNull String str);

    @NonNull
    public String toString() {
        Map<String, Field<?, ?>> mapA = a();
        StringBuilder sb = new StringBuilder(100);
        for (String str : mapA.keySet()) {
            Field<?, ?> field = mapA.get(str);
            if (d(field)) {
                Object objF = f(field, b(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (objF != null) {
                    switch (field.d) {
                        case 8:
                            sb.append("\"");
                            sb.append(ok.a((byte[]) objF));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(ok.b((byte[]) objF));
                            sb.append("\"");
                            break;
                        case 10:
                            g12.a(sb, (HashMap) objF);
                            break;
                        default:
                            if (field.f10581c) {
                                ArrayList arrayList = (ArrayList) objF;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    if (i > 0) {
                                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    }
                                    Object obj = arrayList.get(i);
                                    if (obj != null) {
                                        g(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                            } else {
                                g(sb, field, objF);
                            }
                            break;
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }
}
