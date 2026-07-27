package com.fluttercandies.photo_manager.core.entity.filter;

import com.fluttercandies.photo_manager.constant.AssetType;
import com.fluttercandies.photo_manager.core.utils.RequestTypeUtils;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.e31;
import defpackage.pn1;
import defpackage.u40;
import defpackage.vo2;
import defpackage.ww0;
import defpackage.x80;
import defpackage.xw0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class CommonFilterOption extends xw0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ww0 f9170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ww0 f9171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ww0 f9172c;
    private final x80 d;
    private final x80 e;
    private final boolean f;
    private final List<vo2> g;

    public CommonFilterOption(Map<?, ?> map) {
        pn1.f(map, "map");
        u40 u40Var = u40.f26706a;
        this.f9170a = u40Var.h(map, AssetType.Video);
        this.f9171b = u40Var.h(map, AssetType.Image);
        this.f9172c = u40Var.h(map, AssetType.Audio);
        Object obj = map.get("createDate");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        this.d = u40Var.d((Map) obj);
        Object obj2 = map.get("updateDate");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        this.e = u40Var.d((Map) obj2);
        Object obj3 = map.get("containsPathModified");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        this.f = ((Boolean) obj3).booleanValue();
        Object obj4 = map.get("orders");
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<*>");
        this.g = u40Var.g((List) obj4);
    }

    private final String e(ArrayList<String> arrayList, x80 x80Var, String str) {
        if (x80Var.a()) {
            return "";
        }
        long jC = x80Var.c();
        long jB = x80Var.b();
        String str2 = "AND ( " + str + " >= ? AND " + str + " <= ? )";
        long j = 1000;
        arrayList.add(String.valueOf(jC / j));
        arrayList.add(String.valueOf(jB / j));
        return str2;
    }

    private final String f(int i, CommonFilterOption commonFilterOption, ArrayList<String> arrayList) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        RequestTypeUtils requestTypeUtils = RequestTypeUtils.f9186a;
        boolean zC = requestTypeUtils.c(i);
        boolean zD = requestTypeUtils.d(i);
        boolean zB = requestTypeUtils.b(i);
        String str3 = "";
        if (zC) {
            ww0 ww0Var = commonFilterOption.f9171b;
            str = "media_type = ? ";
            arrayList.add("1");
            if (!ww0Var.d().a()) {
                String strI = ww0Var.i();
                str = str + " AND " + strI;
                t.x(arrayList, ww0Var.h());
            }
        } else {
            str = "";
        }
        if (zD) {
            ww0 ww0Var2 = commonFilterOption.f9170a;
            String strB = ww0Var2.b();
            String[] strArrA = ww0Var2.a();
            str2 = "media_type = ? AND " + strB;
            arrayList.add("3");
            t.x(arrayList, strArrA);
        } else {
            str2 = "";
        }
        if (zB) {
            ww0 ww0Var3 = commonFilterOption.f9172c;
            String strB2 = ww0Var3.b();
            String[] strArrA2 = ww0Var3.a();
            str3 = "media_type = ? AND " + strB2;
            arrayList.add("2");
            t.x(arrayList, strArrA2);
        }
        if (zC) {
            sb.append("( " + str + " )");
        }
        if (zD) {
            if (sb.length() > 0) {
                sb.append("OR ");
            }
            sb.append("( " + str2 + " )");
        }
        if (zB) {
            if (sb.length() > 0) {
                sb.append("OR ");
            }
            sb.append("( " + str3 + " )");
        }
        return "( " + ((Object) sb) + " )";
    }

    private final String g(ArrayList<String> arrayList, CommonFilterOption commonFilterOption) {
        return e(arrayList, commonFilterOption.d, "date_added") + ' ' + e(arrayList, commonFilterOption.e, "date_modified");
    }

    private final RequestTypeUtils h() {
        return RequestTypeUtils.f9186a;
    }

    private final String i(Integer num, CommonFilterOption commonFilterOption) {
        String str = "";
        if (commonFilterOption.f9171b.d().a() || num == null || !h().c(num.intValue())) {
            return "";
        }
        if (h().d(num.intValue())) {
            str = "OR ( media_type = 3 )";
        }
        if (h().b(num.intValue())) {
            str = str + " OR ( media_type = 2 )";
        }
        return "AND (" + ("( media_type = 1 AND width > 0 AND height > 0 )") + ' ' + str + ')';
    }

    @Override // defpackage.xw0
    public boolean a() {
        return this.f;
    }

    @Override // defpackage.xw0
    public String b(int i, ArrayList<String> arrayList, boolean z) {
        pn1.f(arrayList, "args");
        String str = f(i, this, arrayList) + ' ' + g(arrayList, this) + ' ' + i(Integer.valueOf(i), this);
        if (StringsKt__StringsKt.C0(str).toString().length() == 0) {
            return "";
        }
        if (z) {
            return " AND ( " + str + " )";
        }
        return " ( " + str + " ) ";
    }

    @Override // defpackage.xw0
    public String d() {
        if (this.g.isEmpty()) {
            return null;
        }
        return CollectionsKt___CollectionsKt.U(this.g, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new e31<vo2, CharSequence>() { // from class: com.fluttercandies.photo_manager.core.entity.filter.CommonFilterOption$orderByCondString$1
            @Override // defpackage.e31
            public final CharSequence invoke(vo2 vo2Var) {
                pn1.f(vo2Var, "it");
                return vo2Var.a();
            }
        }, 30, null);
    }
}
