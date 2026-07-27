package defpackage;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.C;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.h60;
import defpackage.qo3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class oo3 extends bm3 {
    private static final Pattern t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private final boolean o;

    @Nullable
    private final po3 p;
    private Map<String, qo3> q;
    private float r;
    private float s;

    public oo3(@Nullable List<byte[]> list) {
        super("SsaDecoder");
        this.r = -3.4028235E38f;
        this.s = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.o = false;
            this.p = null;
            return;
        }
        this.o = true;
        String strD = p54.D(list.get(0));
        mf.a(strD.startsWith("Format:"));
        this.p = (po3) mf.e(po3.a(strD));
        G(new cq2(list.get(1)));
    }

    private static int B(long j, List<Long> list, List<List<h60>> list2) {
        int i;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (list.get(size).longValue() == j) {
                return size;
            }
            if (list.get(size).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList(list2.get(i - 1)));
        return i;
    }

    private static float C(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static h60 D(String str, @Nullable qo3 qo3Var, qo3.b bVar, float f, float f2) {
        SpannableString spannableString = new SpannableString(str);
        h60.b bVarO = new h60.b().o(spannableString);
        if (qo3Var != null) {
            if (qo3Var.f25652c != null) {
                spannableString.setSpan(new ForegroundColorSpan(qo3Var.f25652c.intValue()), 0, spannableString.length(), 33);
            }
            if (qo3Var.j == 3 && qo3Var.d != null) {
                spannableString.setSpan(new BackgroundColorSpan(qo3Var.d.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = qo3Var.e;
            if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                bVarO.q(f3 / f2, 1);
            }
            boolean z = qo3Var.f;
            if (z && qo3Var.g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (qo3Var.g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (qo3Var.h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (qo3Var.i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i = bVar.f25657a;
        if (i == -1) {
            i = qo3Var != null ? qo3Var.f25651b : -1;
        }
        bVarO.p(M(i)).l(L(i)).i(K(i));
        PointF pointF = bVar.f25658b;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            bVarO.k(C(bVarO.d()));
            bVarO.h(C(bVarO.c()), 0);
        } else {
            bVarO.k(pointF.x / f);
            bVarO.h(bVar.f25658b.y / f2, 0);
        }
        return bVarO.a();
    }

    private void E(String str, po3 po3Var, List<List<h60>> list, List<Long> list2) {
        int i;
        mf.a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(Constants.ACCEPT_TIME_SEPARATOR_SP, po3Var.e);
        if (strArrSplit.length != po3Var.e) {
            yy1.i("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long J = J(strArrSplit[po3Var.f25296a]);
        if (J == -9223372036854775807L) {
            yy1.i("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        long J2 = J(strArrSplit[po3Var.f25297b]);
        if (J2 == -9223372036854775807L) {
            yy1.i("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        Map<String, qo3> map = this.q;
        qo3 qo3Var = (map == null || (i = po3Var.f25298c) == -1) ? null : map.get(strArrSplit[i].trim());
        String str2 = strArrSplit[po3Var.d];
        h60 h60VarD = D(qo3.b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), qo3Var, qo3.b.b(str2), this.r, this.s);
        int iB = B(J2, list2, list);
        for (int iB2 = B(J, list2, list); iB2 < iB; iB2++) {
            list.get(iB2).add(h60VarD);
        }
    }

    private void F(cq2 cq2Var, List<List<h60>> list, List<Long> list2) {
        po3 po3VarA = this.o ? this.p : null;
        while (true) {
            String strQ = cq2Var.q();
            if (strQ == null) {
                return;
            }
            if (strQ.startsWith("Format:")) {
                po3VarA = po3.a(strQ);
            } else if (strQ.startsWith("Dialogue:")) {
                if (po3VarA == null) {
                    yy1.i("SsaDecoder", "Skipping dialogue line before complete format: " + strQ);
                } else {
                    E(strQ, po3VarA, list, list2);
                }
            }
        }
    }

    private void G(cq2 cq2Var) {
        while (true) {
            String strQ = cq2Var.q();
            if (strQ == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strQ)) {
                H(cq2Var);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strQ)) {
                this.q = I(cq2Var);
            } else if ("[V4 Styles]".equalsIgnoreCase(strQ)) {
                yy1.f("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strQ)) {
                return;
            }
        }
    }

    private void H(cq2 cq2Var) {
        while (true) {
            String strQ = cq2Var.q();
            if (strQ == null) {
                return;
            }
            if (cq2Var.a() != 0 && cq2Var.h() == 91) {
                return;
            }
            String[] strArrSplit = strQ.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length == 2) {
                String strE = lf.e(strArrSplit[0].trim());
                strE.hashCode();
                if (strE.equals("playresx")) {
                    this.r = Float.parseFloat(strArrSplit[1].trim());
                } else if (strE.equals("playresy")) {
                    try {
                        this.s = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, qo3> I(cq2 cq2Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        qo3.a aVarA = null;
        while (true) {
            String strQ = cq2Var.q();
            if (strQ == null || (cq2Var.a() != 0 && cq2Var.h() == 91)) {
                break;
            }
            if (strQ.startsWith("Format:")) {
                aVarA = qo3.a.a(strQ);
            } else if (strQ.startsWith("Style:")) {
                if (aVarA == null) {
                    yy1.i("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + strQ);
                } else {
                    qo3 qo3VarB = qo3.b(strQ, aVarA);
                    if (qo3VarB != null) {
                        linkedHashMap.put(qo3VarB.f25650a, qo3VarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long J(String str) {
        Matcher matcher = t.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) p54.j(matcher.group(1))) * 60 * 60 * C.MICROS_PER_SECOND) + (Long.parseLong((String) p54.j(matcher.group(2))) * 60 * C.MICROS_PER_SECOND) + (Long.parseLong((String) p54.j(matcher.group(3))) * C.MICROS_PER_SECOND) + (Long.parseLong((String) p54.j(matcher.group(4))) * ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
        }
        return -9223372036854775807L;
    }

    private static int K(int i) {
        switch (i) {
            case -1:
                break;
            case 0:
            default:
                yy1.i("SsaDecoder", "Unknown alignment: " + i);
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

    private static int L(int i) {
        switch (i) {
            case -1:
                break;
            case 0:
            default:
                yy1.i("SsaDecoder", "Unknown alignment: " + i);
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

    @Nullable
    private static Layout.Alignment M(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                yy1.i("SsaDecoder", "Unknown alignment: " + i);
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

    @Override // defpackage.bm3
    protected uq3 z(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cq2 cq2Var = new cq2(bArr, i);
        if (!this.o) {
            G(cq2Var);
        }
        F(cq2Var, arrayList, arrayList2);
        return new ro3(arrayList, arrayList2);
    }
}
