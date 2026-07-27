package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.k14;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes3.dex */
public enum br {
    BOOLEAN(4, 1),
    CHAR(5, 2),
    FLOAT(6, 4),
    DOUBLE(7, 8),
    BYTE(8, 1),
    SHORT(9, 2),
    INT(10, 4),
    LONG(11, 8);

    public static final a k = new a(0 == true ? 1 : 0);
    private static final Map<Integer, Integer> m;
    private static final Map<Integer, br> n;
    public final int i;
    public final int j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        br[] brVarArrValues = values();
        ArrayList arrayList = new ArrayList(brVarArrValues.length);
        for (br brVar : brVarArrValues) {
            arrayList.add(k14.a(Integer.valueOf(brVar.i), Integer.valueOf(brVar.j)));
        }
        m = b0.r(arrayList);
        br[] brVarArrValues2 = values();
        ArrayList arrayList2 = new ArrayList(brVarArrValues2.length);
        for (br brVar2 : brVarArrValues2) {
            arrayList2.add(k14.a(Integer.valueOf(brVar2.i), brVar2));
        }
        n = b0.r(arrayList2);
    }

    br(int i, int i2) {
        this.i = i;
        this.j = i2;
    }
}
