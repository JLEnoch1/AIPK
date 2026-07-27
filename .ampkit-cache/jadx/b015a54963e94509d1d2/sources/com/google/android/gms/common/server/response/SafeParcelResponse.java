package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.Cif;
import defpackage.g12;
import defpackage.jb3;
import defpackage.mz2;
import defpackage.ok;
import defpackage.vr1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {

    @NonNull
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Parcel f10583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10584c = 2;
    private final zan d;

    @Nullable
    private final String e;
    private int f;
    private int g;

    SafeParcelResponse(int i, Parcel parcel, zan zanVar) {
        this.f10582a = i;
        this.f10583b = (Parcel) mz2.k(parcel);
        this.d = zanVar;
        this.e = zanVar == null ? null : zanVar.q();
        this.f = 2;
    }

    private final void i(StringBuilder sb, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).q(), entry);
        }
        sb.append('{');
        int iG = SafeParcelReader.G(parcel);
        boolean z = false;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(SafeParcelReader.u(iY));
            if (entry2 != null) {
                if (z) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (field.I()) {
                    int i = field.d;
                    switch (i) {
                        case 0:
                            k(sb, field, FastJsonResponse.f(field, Integer.valueOf(SafeParcelReader.A(parcel, iY))));
                            break;
                        case 1:
                            k(sb, field, FastJsonResponse.f(field, SafeParcelReader.c(parcel, iY)));
                            break;
                        case 2:
                            k(sb, field, FastJsonResponse.f(field, Long.valueOf(SafeParcelReader.B(parcel, iY))));
                            break;
                        case 3:
                            k(sb, field, FastJsonResponse.f(field, Float.valueOf(SafeParcelReader.x(parcel, iY))));
                            break;
                        case 4:
                            k(sb, field, FastJsonResponse.f(field, Double.valueOf(SafeParcelReader.w(parcel, iY))));
                            break;
                        case 5:
                            k(sb, field, FastJsonResponse.f(field, SafeParcelReader.a(parcel, iY)));
                            break;
                        case 6:
                            k(sb, field, FastJsonResponse.f(field, Boolean.valueOf(SafeParcelReader.v(parcel, iY))));
                            break;
                        case 7:
                            k(sb, field, FastJsonResponse.f(field, SafeParcelReader.o(parcel, iY)));
                            break;
                        case 8:
                        case 9:
                            k(sb, field, FastJsonResponse.f(field, SafeParcelReader.g(parcel, iY)));
                            break;
                        case 10:
                            Bundle bundleF = SafeParcelReader.f(parcel, iY);
                            HashMap map2 = new HashMap();
                            for (String str2 : bundleF.keySet()) {
                                map2.put(str2, (String) mz2.k(bundleF.getString(str2)));
                            }
                            k(sb, field, FastJsonResponse.f(field, map2));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException("Unknown field out type = " + i);
                    }
                } else if (field.e) {
                    sb.append("[");
                    switch (field.d) {
                        case 0:
                            Cif.e(sb, SafeParcelReader.j(parcel, iY));
                            break;
                        case 1:
                            Cif.g(sb, SafeParcelReader.d(parcel, iY));
                            break;
                        case 2:
                            Cif.f(sb, SafeParcelReader.k(parcel, iY));
                            break;
                        case 3:
                            Cif.d(sb, SafeParcelReader.i(parcel, iY));
                            break;
                        case 4:
                            Cif.c(sb, SafeParcelReader.h(parcel, iY));
                            break;
                        case 5:
                            Cif.g(sb, SafeParcelReader.b(parcel, iY));
                            break;
                        case 6:
                            Cif.h(sb, SafeParcelReader.e(parcel, iY));
                            break;
                        case 7:
                            Cif.i(sb, SafeParcelReader.p(parcel, iY));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] parcelArrM = SafeParcelReader.m(parcel, iY);
                            int length = parcelArrM.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                if (i2 > 0) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                parcelArrM[i2].setDataPosition(0);
                                i(sb, field.F(), parcelArrM[i2]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.d) {
                        case 0:
                            sb.append(SafeParcelReader.A(parcel, iY));
                            break;
                        case 1:
                            sb.append(SafeParcelReader.c(parcel, iY));
                            break;
                        case 2:
                            sb.append(SafeParcelReader.B(parcel, iY));
                            break;
                        case 3:
                            sb.append(SafeParcelReader.x(parcel, iY));
                            break;
                        case 4:
                            sb.append(SafeParcelReader.w(parcel, iY));
                            break;
                        case 5:
                            sb.append(SafeParcelReader.a(parcel, iY));
                            break;
                        case 6:
                            sb.append(SafeParcelReader.v(parcel, iY));
                            break;
                        case 7:
                            String strO = SafeParcelReader.o(parcel, iY);
                            sb.append("\"");
                            sb.append(vr1.a(strO));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] bArrG = SafeParcelReader.g(parcel, iY);
                            sb.append("\"");
                            sb.append(ok.a(bArrG));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] bArrG2 = SafeParcelReader.g(parcel, iY);
                            sb.append("\"");
                            sb.append(ok.b(bArrG2));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle bundleF2 = SafeParcelReader.f(parcel, iY);
                            Set<String> setKeySet = bundleF2.keySet();
                            sb.append("{");
                            boolean z2 = true;
                            for (String str3 : setKeySet) {
                                if (!z2) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                sb.append("\"");
                                sb.append(str3);
                                sb.append("\":\"");
                                sb.append(vr1.a(bundleF2.getString(str3)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            Parcel parcelL = SafeParcelReader.l(parcel, iY);
                            parcelL.setDataPosition(0);
                            i(sb, field.F(), parcelL);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() == iG) {
            sb.append('}');
            return;
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iG, parcel);
    }

    private static final void j(StringBuilder sb, int i, @Nullable Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(vr1.a(mz2.k(obj).toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(ok.a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(ok.b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                g12.a(sb, (HashMap) mz2.k(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i);
        }
    }

    private static final void k(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        if (!field.f10581c) {
            j(sb, field.f10580b, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            j(sb, field.f10580b, arrayList.get(i));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @Nullable
    public final Map<String, FastJsonResponse.Field<?, ?>> a() {
        zan zanVar = this.d;
        if (zanVar == null) {
            return null;
        }
        return zanVar.r((String) mz2.k(this.e));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public final Object c(@NonNull String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean e(@NonNull String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @NonNull
    public final Parcel h() {
        int i = this.f;
        if (i == 0) {
            int iA = jb3.a(this.f10583b);
            this.g = iA;
            jb3.b(this.f10583b, iA);
            this.f = 2;
        } else if (i == 1) {
            jb3.b(this.f10583b, this.g);
            this.f = 2;
        }
        return this.f10583b;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public final String toString() {
        mz2.l(this.d, "Cannot convert to JSON on client side.");
        Parcel parcelH = h();
        parcelH.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        i(sb, (Map) mz2.k(this.d.r((String) mz2.k(this.e))), parcelH);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.f10582a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.n(parcel, 2, h(), false);
        int i3 = this.f10584c;
        jb3.o(parcel, 3, i3 != 0 ? i3 != 1 ? this.d : this.d : null, i, false);
        jb3.b(parcel, iA);
    }
}
