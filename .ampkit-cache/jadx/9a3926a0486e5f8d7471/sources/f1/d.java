package f1;

import c1.h;
import com.google.android.exoplayer2.util.y;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f9993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f9994d;

    public d() {
        super(new h());
        this.f9992b = -9223372036854775807L;
        this.f9993c = new long[0];
        this.f9994d = new long[0];
    }

    private static Boolean g(y yVar) {
        return Boolean.valueOf(yVar.A() == 1);
    }

    private static Object h(y yVar, int i6) {
        if (i6 == 0) {
            return j(yVar);
        }
        if (i6 == 1) {
            return g(yVar);
        }
        if (i6 == 2) {
            return n(yVar);
        }
        if (i6 == 3) {
            return l(yVar);
        }
        if (i6 == 8) {
            return k(yVar);
        }
        if (i6 == 10) {
            return m(yVar);
        }
        if (i6 != 11) {
            return null;
        }
        return i(yVar);
    }

    private static Date i(y yVar) {
        Date date = new Date((long) j(yVar).doubleValue());
        yVar.N(2);
        return date;
    }

    private static Double j(y yVar) {
        return Double.valueOf(Double.longBitsToDouble(yVar.t()));
    }

    private static HashMap k(y yVar) {
        int iE = yVar.E();
        HashMap map = new HashMap(iE);
        for (int i6 = 0; i6 < iE; i6++) {
            String strN = n(yVar);
            Object objH = h(yVar, o(yVar));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    private static HashMap l(y yVar) {
        HashMap map = new HashMap();
        while (true) {
            String strN = n(yVar);
            int iO = o(yVar);
            if (iO == 9) {
                return map;
            }
            Object objH = h(yVar, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    private static ArrayList m(y yVar) {
        int iE = yVar.E();
        ArrayList arrayList = new ArrayList(iE);
        for (int i6 = 0; i6 < iE; i6++) {
            Object objH = h(yVar, o(yVar));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    private static String n(y yVar) {
        int iG = yVar.G();
        int iD = yVar.d();
        yVar.N(iG);
        return new String(yVar.c(), iD, iG);
    }

    private static int o(y yVar) {
        return yVar.A();
    }

    @Override // f1.e
    protected boolean b(y yVar) {
        return true;
    }

    @Override // f1.e
    protected boolean c(y yVar, long j6) {
        if (o(yVar) != 2 || !"onMetaData".equals(n(yVar)) || o(yVar) != 8) {
            return false;
        }
        HashMap mapK = k(yVar);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f9992b = (long) (dDoubleValue * 1000000.0d);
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
                this.f9993c = new long[size];
                this.f9994d = new long[size];
                for (int i6 = 0; i6 < size; i6++) {
                    Object obj5 = list.get(i6);
                    Object obj6 = list2.get(i6);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f9993c = new long[0];
                        this.f9994d = new long[0];
                        break;
                    }
                    this.f9993c[i6] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f9994d[i6] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f9992b;
    }

    public long[] e() {
        return this.f9994d;
    }

    public long[] f() {
        return this.f9993c;
    }
}
