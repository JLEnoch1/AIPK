package com.google.android.exoplayer2.extractor.flv;

import androidx.annotation.Nullable;
import defpackage.cq2;
import defpackage.pm0;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class c extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f9432c;
    private long[] d;

    public c() {
        super(new pm0());
        this.f9431b = -9223372036854775807L;
        this.f9432c = new long[0];
        this.d = new long[0];
    }

    private static Boolean g(cq2 cq2Var) {
        return Boolean.valueOf(cq2Var.F() == 1);
    }

    @Nullable
    private static Object h(cq2 cq2Var, int i) {
        if (i == 0) {
            return j(cq2Var);
        }
        if (i == 1) {
            return g(cq2Var);
        }
        if (i == 2) {
            return n(cq2Var);
        }
        if (i == 3) {
            return l(cq2Var);
        }
        if (i == 8) {
            return k(cq2Var);
        }
        if (i == 10) {
            return m(cq2Var);
        }
        if (i != 11) {
            return null;
        }
        return i(cq2Var);
    }

    private static Date i(cq2 cq2Var) {
        Date date = new Date((long) j(cq2Var).doubleValue());
        cq2Var.T(2);
        return date;
    }

    private static Double j(cq2 cq2Var) {
        return Double.valueOf(Double.longBitsToDouble(cq2Var.y()));
    }

    private static HashMap<String, Object> k(cq2 cq2Var) {
        int iJ = cq2Var.J();
        HashMap<String, Object> map = new HashMap<>(iJ);
        for (int i = 0; i < iJ; i++) {
            String strN = n(cq2Var);
            Object objH = h(cq2Var, o(cq2Var));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    private static HashMap<String, Object> l(cq2 cq2Var) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strN = n(cq2Var);
            int iO = o(cq2Var);
            if (iO == 9) {
                return map;
            }
            Object objH = h(cq2Var, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    private static ArrayList<Object> m(cq2 cq2Var) {
        int iJ = cq2Var.J();
        ArrayList<Object> arrayList = new ArrayList<>(iJ);
        for (int i = 0; i < iJ; i++) {
            Object objH = h(cq2Var, o(cq2Var));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    private static String n(cq2 cq2Var) {
        int iL = cq2Var.L();
        int iF = cq2Var.f();
        cq2Var.T(iL);
        return new String(cq2Var.e(), iF, iL);
    }

    private static int o(cq2 cq2Var) {
        return cq2Var.F();
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean b(cq2 cq2Var) {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean c(cq2 cq2Var, long j) {
        if (o(cq2Var) != 2 || !"onMetaData".equals(n(cq2Var)) || cq2Var.a() == 0 || o(cq2Var) != 8) {
            return false;
        }
        HashMap<String, Object> mapK = k(cq2Var);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f9431b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapK.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f9432c = new long[size];
                this.d = new long[size];
                for (int i = 0; i < size; i++) {
                    Object obj5 = list.get(i);
                    Object obj6 = list2.get(i);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f9432c = new long[0];
                        this.d = new long[0];
                        break;
                    }
                    this.f9432c[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.d[i] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f9431b;
    }

    public long[] e() {
        return this.d;
    }

    public long[] f() {
        return this.f9432c;
    }
}
