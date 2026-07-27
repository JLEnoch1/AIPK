package com.fluttercandies.photo_manager.core.utils;

import defpackage.e31;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class RequestTypeUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RequestTypeUtils f9186a = new RequestTypeUtils();

    private RequestTypeUtils() {
    }

    private final boolean a(int i, int i2) {
        return (i & i2) == i2;
    }

    public final boolean b(int i) {
        return a(i, 4);
    }

    public final boolean c(int i) {
        return a(i, 1);
    }

    public final boolean d(int i) {
        return a(i, 2);
    }

    public final String e(int i) {
        ArrayList arrayList = new ArrayList();
        if (c(i)) {
            arrayList.add(1);
        }
        if (b(i)) {
            arrayList.add(2);
        }
        if (d(i)) {
            arrayList.add(3);
        }
        return "( " + CollectionsKt___CollectionsKt.U(arrayList, " OR ", null, null, 0, null, new e31<Integer, CharSequence>() { // from class: com.fluttercandies.photo_manager.core.utils.RequestTypeUtils$toWhere$where$1
            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final CharSequence invoke(int i2) {
                return "media_type = " + i2;
            }
        }, 30, null) + " )";
    }
}
