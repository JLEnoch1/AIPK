package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.av;
import defpackage.ks1;
import defpackage.pn1;
import defpackage.t43;
import defpackage.zr1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.h0;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes3.dex */
public final class cp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f8746a;

    static {
        Set setF = h0.f(t43.b(Boolean.TYPE), t43.b(Character.TYPE), t43.b(Float.TYPE), t43.b(Double.TYPE), t43.b(Byte.TYPE), t43.b(Short.TYPE), t43.b(Integer.TYPE), t43.b(Long.TYPE));
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(setF, 10));
        Iterator it = setF.iterator();
        while (it.hasNext()) {
            arrayList.add(zr1.b((ks1) it.next()).getName() + StringUtil.EMPTY_LIST_STRING);
        }
        f8746a = arrayList;
    }

    public static final boolean a(av.d dVar) {
        pn1.f(dVar, "$this$isSkippablePrimitiveWrapperArray");
        return f8746a.contains(dVar.f());
    }
}
