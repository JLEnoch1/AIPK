package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.jb3;
import defpackage.mz2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f10592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10593c;

    zan(int i, ArrayList arrayList, String str) {
        this.f10591a = i;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zal zalVar = (zal) arrayList.get(i2);
            String str2 = zalVar.f10586b;
            HashMap map2 = new HashMap();
            int size2 = ((ArrayList) mz2.k(zalVar.f10587c)).size();
            for (int i3 = 0; i3 < size2; i3++) {
                zam zamVar = (zam) zalVar.f10587c.get(i3);
                map2.put(zamVar.f10589b, zamVar.f10590c);
            }
            map.put(str2, map2);
        }
        this.f10592b = map;
        this.f10593c = (String) mz2.k(str);
        w();
    }

    public final String q() {
        return this.f10593c;
    }

    @Nullable
    public final Map r(String str) {
        return (Map) this.f10592b.get(str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f10592b.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map = (Map) this.f10592b.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    public final void w() {
        Iterator it = this.f10592b.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.f10592b.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it2.next())).H(this);
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10591a);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f10592b.keySet()) {
            arrayList.add(new zal(str, (Map) this.f10592b.get(str)));
        }
        jb3.u(parcel, 2, arrayList, false);
        jb3.q(parcel, 3, this.f10593c, false);
        jb3.b(parcel, iA);
    }
}
