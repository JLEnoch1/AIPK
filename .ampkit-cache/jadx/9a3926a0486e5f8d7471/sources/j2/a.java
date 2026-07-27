package j2;

import android.graphics.PointF;
import android.text.Layout;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import e2.b;
import e2.f;
import j2.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e2.d {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f11422t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f11423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b f11424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map f11425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f11426r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f11427s;

    public a(List list) {
        super("SsaDecoder");
        this.f11426r = -3.4028235E38f;
        this.f11427s = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.f11423o = false;
            this.f11424p = null;
            return;
        }
        this.f11423o = true;
        String strE = s0.E((byte[]) list.get(0));
        com.google.android.exoplayer2.util.a.a(strE.startsWith("Format:"));
        this.f11424p = (b) com.google.android.exoplayer2.util.a.e(b.a(strE));
        H(new y((byte[]) list.get(1)));
    }

    private static int C(long j6, List list, List list2) {
        int i6;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i6 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j6) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j6) {
                i6 = size + 1;
                break;
            }
            size--;
        }
        list.add(i6, Long.valueOf(j6));
        list2.add(i6, i6 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i6 - 1)));
        return i6;
    }

    private static float D(int i6) {
        if (i6 == 0) {
            return 0.05f;
        }
        if (i6 != 1) {
            return i6 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static e2.b E(String str, c cVar, c.b bVar, float f6, float f7) {
        float fD;
        b.C0158b c0158bM = new b.C0158b().m(str);
        int i6 = bVar.f11442a;
        if (i6 == -1) {
            i6 = cVar != null ? cVar.f11434b : -1;
        }
        c0158bM.n(N(i6)).k(M(i6)).i(L(i6));
        PointF pointF = bVar.f11443b;
        if (pointF == null || f7 == -3.4028235E38f || f6 == -3.4028235E38f) {
            c0158bM.j(D(c0158bM.d()));
            fD = D(c0158bM.c());
        } else {
            c0158bM.j(pointF.x / f6);
            fD = bVar.f11443b.y / f7;
        }
        c0158bM.h(fD, 0);
        return c0158bM.a();
    }

    private void F(String str, b bVar, List list, List list2) {
        int i6;
        com.google.android.exoplayer2.util.a.a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", bVar.f11432e);
        if (strArrSplit.length != bVar.f11432e) {
            n.h("SsaDecoder", str.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(str) : new String("Skipping dialogue line with fewer columns than format: "));
            return;
        }
        long jK = K(strArrSplit[bVar.f11428a]);
        if (jK == -9223372036854775807L) {
            n.h("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        long jK2 = K(strArrSplit[bVar.f11429b]);
        if (jK2 == -9223372036854775807L) {
            n.h("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        Map map = this.f11425q;
        c cVar = (map == null || (i6 = bVar.f11430c) == -1) ? null : (c) map.get(strArrSplit[i6].trim());
        String str2 = strArrSplit[bVar.f11431d];
        e2.b bVarE = E(c.b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), cVar, c.b.b(str2), this.f11426r, this.f11427s);
        int iC = C(jK2, list2, list);
        for (int iC2 = C(jK, list2, list); iC2 < iC; iC2++) {
            ((List) list.get(iC2)).add(bVarE);
        }
    }

    private void G(y yVar, List list, List list2) {
        b bVarA = this.f11423o ? this.f11424p : null;
        while (true) {
            String strM = yVar.m();
            if (strM == null) {
                return;
            }
            if (strM.startsWith("Format:")) {
                bVarA = b.a(strM);
            } else if (strM.startsWith("Dialogue:")) {
                if (bVarA == null) {
                    n.h("SsaDecoder", strM.length() != 0 ? "Skipping dialogue line before complete format: ".concat(strM) : new String("Skipping dialogue line before complete format: "));
                } else {
                    F(strM, bVarA, list, list2);
                }
            }
        }
    }

    private void H(y yVar) {
        while (true) {
            String strM = yVar.m();
            if (strM == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM)) {
                I(yVar);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM)) {
                this.f11425q = J(yVar);
            } else if ("[V4 Styles]".equalsIgnoreCase(strM)) {
                n.f("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM)) {
                return;
            }
        }
    }

    private void I(y yVar) {
        while (true) {
            String strM = yVar.m();
            if (strM == null) {
                return;
            }
            if (yVar.a() != 0 && yVar.g() == 91) {
                return;
            }
            String[] strArrSplit = strM.split(":");
            if (strArrSplit.length == 2) {
                String strS0 = s0.S0(strArrSplit[0].trim());
                strS0.hashCode();
                if (strS0.equals("playresx")) {
                    this.f11426r = Float.parseFloat(strArrSplit[1].trim());
                } else if (strS0.equals("playresy")) {
                    try {
                        this.f11427s = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map J(y yVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strM = yVar.m();
            if (strM == null || (yVar.a() != 0 && yVar.g() == 91)) {
                break;
            }
            if (strM.startsWith("Format:")) {
                aVarA = c.a.a(strM);
            } else if (strM.startsWith("Style:")) {
                if (aVarA == null) {
                    n.h("SsaDecoder", strM.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(strM) : new String("Skipping 'Style:' line before 'Format:' line: "));
                } else {
                    c cVarB = c.b(strM, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.f11433a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long K(String str) {
        Matcher matcher = f11422t.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) s0.j(matcher.group(1))) * 60 * 60 * 1000000) + (Long.parseLong((String) s0.j(matcher.group(2))) * 60 * 1000000) + (Long.parseLong((String) s0.j(matcher.group(3))) * 1000000) + (Long.parseLong((String) s0.j(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    private static int L(int i6) {
        switch (i6) {
            case -1:
                break;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i6);
                n.h("SsaDecoder", sb.toString());
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 7:
            case 8:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    private static int M(int i6) {
        switch (i6) {
            case -1:
                break;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i6);
                n.h("SsaDecoder", sb.toString());
                break;
            case 1:
            case 4:
            case 7:
                break;
            case 2:
            case 5:
            case 8:
                break;
            case 3:
            case 6:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    private static Layout.Alignment N(int i6) {
        switch (i6) {
            case -1:
                return null;
            case 0:
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown alignment: ");
                sb.append(i6);
                n.h("SsaDecoder", sb.toString());
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // e2.d
    protected f A(byte[] bArr, int i6, boolean z5) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        y yVar = new y(bArr, i6);
        if (!this.f11423o) {
            H(yVar);
        }
        G(yVar, arrayList, arrayList2);
        return new d(arrayList, arrayList2);
    }
}
