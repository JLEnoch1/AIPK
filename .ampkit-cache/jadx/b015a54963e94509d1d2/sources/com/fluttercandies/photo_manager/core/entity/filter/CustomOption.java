package com.fluttercandies.photo_manager.core.entity.filter;

import com.fluttercandies.photo_manager.core.utils.RequestTypeUtils;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.e31;
import defpackage.pn1;
import defpackage.xw0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomOption extends xw0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<?, ?> f9173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9174b;

    public CustomOption(Map<?, ?> map) {
        pn1.f(map, "map");
        this.f9173a = map;
        Object obj = map.get("containsPathModified");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        this.f9174b = ((Boolean) obj).booleanValue();
    }

    @Override // defpackage.xw0
    public boolean a() {
        return this.f9174b;
    }

    @Override // defpackage.xw0
    public String b(int i, ArrayList<String> arrayList, boolean z) {
        pn1.f(arrayList, "args");
        Object obj = this.f9173a.get("where");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        String strE = RequestTypeUtils.f9186a.e(i);
        if (StringsKt__StringsKt.C0(str).toString().length() == 0) {
            if (!z) {
                return strE;
            }
            return "AND " + strE;
        }
        if (z) {
            if (StringsKt__StringsKt.C0(str).toString().length() > 0) {
                return "AND ( " + str + " )";
            }
        }
        return "( " + str + " )";
    }

    @Override // defpackage.xw0
    public String d() {
        Object obj = this.f9173a.get("orderBy");
        List list = obj instanceof List ? (List) obj : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        return CollectionsKt___CollectionsKt.U(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new e31<Object, CharSequence>() { // from class: com.fluttercandies.photo_manager.core.entity.filter.CustomOption$orderByCondString$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.e31
            public final CharSequence invoke(Object obj2) {
                pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                Map map = (Map) obj2;
                Object obj3 = map.get("column");
                pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
                Object obj4 = map.get("isAsc");
                pn1.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                StringBuilder sb = new StringBuilder();
                sb.append((String) obj3);
                sb.append(' ');
                sb.append(zBooleanValue ? "ASC" : "DESC");
                return sb.toString();
            }
        }, 30, null);
    }
}
