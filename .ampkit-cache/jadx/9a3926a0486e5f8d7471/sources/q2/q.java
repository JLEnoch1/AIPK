package q2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import q2.e;

/* JADX INFO: loaded from: classes.dex */
public final class q implements e, i0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.common.collect.z f13051p = j();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.common.collect.y f13052q = com.google.common.collect.y.of(6100000L, 3800000L, 2100000L, 1300000L, 590000L);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.common.collect.y f13053r = com.google.common.collect.y.of(218000L, 159000L, 145000L, 130000L, 112000L);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.common.collect.y f13054s = com.google.common.collect.y.of(2200000L, 1300000L, 930000L, 730000L, 530000L);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.common.collect.y f13055t = com.google.common.collect.y.of(4800000L, 2700000L, 1800000L, 1200000L, 630000L);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.common.collect.y f13056u = com.google.common.collect.y.of(12000000L, 8800000L, 5900000L, 3500000L, 1800000L);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static q f13057v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.common.collect.a0 f13059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a.C0207a f13060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.e0 f13061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f13062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f13064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f13065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f13067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f13068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f13069l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f13070m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f13071n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f13072o;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f13073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f13074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f13075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.android.exoplayer2.util.c f13076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f13077e;

        public b(Context context) {
            this.f13073a = context == null ? null : context.getApplicationContext();
            this.f13074b = c(s0.L(context));
            this.f13075c = 2000;
            this.f13076d = com.google.android.exoplayer2.util.c.f4717a;
            this.f13077e = true;
        }

        private static com.google.common.collect.y b(String str) {
            com.google.common.collect.y yVarMo1get = q.f13051p.mo1get((Object) str);
            return yVarMo1get.isEmpty() ? com.google.common.collect.y.of(2, 2, 2, 2, 2) : yVarMo1get;
        }

        private static Map c(String str) {
            com.google.common.collect.y yVarB = b(str);
            HashMap map = new HashMap(6);
            map.put(0, 1000000L);
            com.google.common.collect.y yVar = q.f13052q;
            map.put(2, (Long) yVar.get(((Integer) yVarB.get(0)).intValue()));
            map.put(3, (Long) q.f13053r.get(((Integer) yVarB.get(1)).intValue()));
            map.put(4, (Long) q.f13054s.get(((Integer) yVarB.get(2)).intValue()));
            map.put(5, (Long) q.f13055t.get(((Integer) yVarB.get(3)).intValue()));
            map.put(9, (Long) q.f13056u.get(((Integer) yVarB.get(4)).intValue()));
            map.put(7, (Long) yVar.get(((Integer) yVarB.get(0)).intValue()));
            return map;
        }

        public q a() {
            return new q(this.f13073a, this.f13074b, this.f13075c, this.f13076d, this.f13077e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static c f13078c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f13079a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList f13080b = new ArrayList();

        private c() {
        }

        public static synchronized c b(Context context) {
            if (f13078c == null) {
                f13078c = new c();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(f13078c, intentFilter);
            }
            return f13078c;
        }

        private void e() {
            for (int size = this.f13080b.size() - 1; size >= 0; size--) {
                if (((q) ((WeakReference) this.f13080b.get(size)).get()) == null) {
                    this.f13080b.remove(size);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(q qVar) {
            qVar.o();
        }

        public synchronized void d(final q qVar) {
            e();
            this.f13080b.add(new WeakReference(qVar));
            this.f13079a.post(new Runnable() { // from class: q2.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13081a.c(qVar);
                }
            });
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            e();
            for (int i6 = 0; i6 < this.f13080b.size(); i6++) {
                q qVar = (q) ((WeakReference) this.f13080b.get(i6)).get();
                if (qVar != null) {
                    c(qVar);
                }
            }
        }
    }

    private q(Context context, Map map, int i6, com.google.android.exoplayer2.util.c cVar, boolean z5) {
        this.f13058a = context == null ? null : context.getApplicationContext();
        this.f13059b = com.google.common.collect.a0.copyOf(map);
        this.f13060c = new e.a.C0207a();
        this.f13061d = new com.google.android.exoplayer2.util.e0(i6);
        this.f13062e = cVar;
        int iW = context == null ? 0 : s0.W(context);
        this.f13066i = iW;
        this.f13069l = k(iW);
        if (context == null || !z5) {
            return;
        }
        c.b(context).d(this);
    }

    private static com.google.common.collect.z j() {
        z.a aVarBuilder = com.google.common.collect.z.builder();
        aVarBuilder.m("AD", 1, 2, 0, 0, 2);
        aVarBuilder.m("AE", 1, 4, 4, 4, 1);
        aVarBuilder.m("AF", 4, 4, 3, 4, 2);
        aVarBuilder.m("AG", 2, 2, 1, 1, 2);
        aVarBuilder.m("AI", 1, 2, 2, 2, 2);
        aVarBuilder.m("AL", 1, 1, 0, 1, 2);
        aVarBuilder.m("AM", 2, 2, 1, 2, 2);
        aVarBuilder.m("AO", 3, 4, 4, 2, 2);
        aVarBuilder.m("AR", 2, 4, 2, 2, 2);
        aVarBuilder.m("AS", 2, 2, 4, 3, 2);
        aVarBuilder.m("AT", 0, 3, 0, 0, 2);
        aVarBuilder.m("AU", 0, 2, 0, 1, 1);
        aVarBuilder.m("AW", 1, 2, 0, 4, 2);
        aVarBuilder.m("AX", 0, 2, 2, 2, 2);
        aVarBuilder.m("AZ", 3, 3, 3, 4, 2);
        aVarBuilder.m("BA", 1, 1, 0, 1, 2);
        aVarBuilder.m("BB", 0, 2, 0, 0, 2);
        aVarBuilder.m("BD", 2, 0, 3, 3, 2);
        aVarBuilder.m("BE", 0, 1, 2, 3, 2);
        aVarBuilder.m("BF", 4, 4, 4, 2, 2);
        aVarBuilder.m("BG", 0, 1, 0, 0, 2);
        aVarBuilder.m("BH", 1, 0, 2, 4, 2);
        aVarBuilder.m("BI", 4, 4, 4, 4, 2);
        aVarBuilder.m("BJ", 4, 4, 3, 4, 2);
        aVarBuilder.m("BL", 1, 2, 2, 2, 2);
        aVarBuilder.m("BM", 1, 2, 0, 0, 2);
        aVarBuilder.m("BN", 4, 0, 1, 1, 2);
        aVarBuilder.m("BO", 2, 3, 3, 2, 2);
        aVarBuilder.m("BQ", 1, 2, 1, 2, 2);
        aVarBuilder.m("BR", 2, 4, 2, 1, 2);
        aVarBuilder.m("BS", 3, 2, 2, 3, 2);
        aVarBuilder.m("BT", 3, 0, 3, 2, 2);
        aVarBuilder.m("BW", 3, 4, 2, 2, 2);
        aVarBuilder.m("BY", 1, 0, 2, 1, 2);
        aVarBuilder.m("BZ", 2, 2, 2, 1, 2);
        aVarBuilder.m("CA", 0, 3, 1, 2, 3);
        aVarBuilder.m("CD", 4, 3, 2, 2, 2);
        aVarBuilder.m("CF", 4, 2, 2, 2, 2);
        aVarBuilder.m("CG", 3, 4, 1, 1, 2);
        aVarBuilder.m("CH", 0, 1, 0, 0, 0);
        aVarBuilder.m("CI", 3, 3, 3, 3, 2);
        aVarBuilder.m("CK", 3, 2, 1, 0, 2);
        aVarBuilder.m("CL", 1, 1, 2, 3, 2);
        aVarBuilder.m("CM", 3, 4, 3, 2, 2);
        aVarBuilder.m("CN", 2, 2, 2, 1, 3);
        aVarBuilder.m("CO", 2, 4, 3, 2, 2);
        aVarBuilder.m("CR", 2, 3, 4, 4, 2);
        aVarBuilder.m("CU", 4, 4, 2, 1, 2);
        aVarBuilder.m("CV", 2, 3, 3, 3, 2);
        aVarBuilder.m("CW", 1, 2, 0, 0, 2);
        aVarBuilder.m("CY", 1, 2, 0, 0, 2);
        aVarBuilder.m("CZ", 0, 1, 0, 0, 2);
        aVarBuilder.m("DE", 0, 1, 1, 2, 0);
        aVarBuilder.m("DJ", 4, 1, 4, 4, 2);
        aVarBuilder.m("DK", 0, 0, 1, 0, 2);
        aVarBuilder.m("DM", 1, 2, 2, 2, 2);
        aVarBuilder.m("DO", 3, 4, 4, 4, 2);
        aVarBuilder.m("DZ", 3, 2, 4, 4, 2);
        aVarBuilder.m("EC", 2, 4, 3, 2, 2);
        aVarBuilder.m("EE", 0, 0, 0, 0, 2);
        aVarBuilder.m("EG", 3, 4, 2, 1, 2);
        aVarBuilder.m("EH", 2, 2, 2, 2, 2);
        aVarBuilder.m("ER", 4, 2, 2, 2, 2);
        aVarBuilder.m("ES", 0, 1, 2, 1, 2);
        aVarBuilder.m("ET", 4, 4, 4, 1, 2);
        aVarBuilder.m("FI", 0, 0, 1, 0, 0);
        aVarBuilder.m("FJ", 3, 0, 3, 3, 2);
        aVarBuilder.m("FK", 2, 2, 2, 2, 2);
        aVarBuilder.m("FM", 4, 2, 4, 3, 2);
        aVarBuilder.m("FO", 0, 2, 0, 0, 2);
        aVarBuilder.m("FR", 1, 0, 2, 1, 2);
        aVarBuilder.m("GA", 3, 3, 1, 0, 2);
        aVarBuilder.m("GB", 0, 0, 1, 2, 2);
        aVarBuilder.m("GD", 1, 2, 2, 2, 2);
        aVarBuilder.m("GE", 1, 0, 1, 3, 2);
        aVarBuilder.m("GF", 2, 2, 2, 4, 2);
        aVarBuilder.m("GG", 0, 2, 0, 0, 2);
        aVarBuilder.m("GH", 3, 2, 3, 2, 2);
        aVarBuilder.m("GI", 0, 2, 0, 0, 2);
        aVarBuilder.m("GL", 1, 2, 2, 1, 2);
        aVarBuilder.m("GM", 4, 3, 2, 4, 2);
        aVarBuilder.m("GN", 4, 3, 4, 2, 2);
        aVarBuilder.m("GP", 2, 2, 3, 4, 2);
        aVarBuilder.m("GQ", 4, 2, 3, 4, 2);
        aVarBuilder.m("GR", 1, 1, 0, 1, 2);
        aVarBuilder.m("GT", 3, 2, 3, 2, 2);
        aVarBuilder.m("GU", 1, 2, 4, 4, 2);
        aVarBuilder.m("GW", 3, 4, 4, 3, 2);
        aVarBuilder.m("GY", 3, 3, 1, 0, 2);
        aVarBuilder.m("HK", 0, 2, 3, 4, 2);
        aVarBuilder.m("HN", 3, 0, 3, 3, 2);
        aVarBuilder.m("HR", 1, 1, 0, 1, 2);
        aVarBuilder.m("HT", 4, 3, 4, 4, 2);
        aVarBuilder.m("HU", 0, 1, 0, 0, 2);
        aVarBuilder.m("ID", 3, 2, 2, 3, 2);
        aVarBuilder.m("IE", 0, 0, 1, 1, 2);
        aVarBuilder.m("IL", 1, 0, 2, 3, 2);
        aVarBuilder.m("IM", 0, 2, 0, 1, 2);
        aVarBuilder.m("IN", 2, 1, 3, 3, 2);
        aVarBuilder.m("IO", 4, 2, 2, 4, 2);
        aVarBuilder.m("IQ", 3, 2, 4, 3, 2);
        aVarBuilder.m("IR", 4, 2, 3, 4, 2);
        aVarBuilder.m("IS", 0, 2, 0, 0, 2);
        aVarBuilder.m("IT", 0, 0, 1, 1, 2);
        aVarBuilder.m("JE", 2, 2, 0, 2, 2);
        aVarBuilder.m("JM", 3, 3, 4, 4, 2);
        aVarBuilder.m("JO", 1, 2, 1, 1, 2);
        aVarBuilder.m("JP", 0, 2, 0, 1, 3);
        aVarBuilder.m("KE", 3, 4, 2, 2, 2);
        aVarBuilder.m("KG", 1, 0, 2, 2, 2);
        aVarBuilder.m("KH", 2, 0, 4, 3, 2);
        aVarBuilder.m("KI", 4, 2, 3, 1, 2);
        aVarBuilder.m("KM", 4, 2, 2, 3, 2);
        aVarBuilder.m("KN", 1, 2, 2, 2, 2);
        aVarBuilder.m("KP", 4, 2, 2, 2, 2);
        aVarBuilder.m("KR", 0, 2, 1, 1, 1);
        aVarBuilder.m("KW", 2, 3, 1, 1, 1);
        aVarBuilder.m("KY", 1, 2, 0, 0, 2);
        aVarBuilder.m("KZ", 1, 2, 2, 3, 2);
        aVarBuilder.m("LA", 2, 2, 1, 1, 2);
        aVarBuilder.m("LB", 3, 2, 0, 0, 2);
        aVarBuilder.m("LC", 1, 1, 0, 0, 2);
        aVarBuilder.m("LI", 0, 2, 2, 2, 2);
        aVarBuilder.m("LK", 2, 0, 2, 3, 2);
        aVarBuilder.m("LR", 3, 4, 3, 2, 2);
        aVarBuilder.m("LS", 3, 3, 2, 3, 2);
        aVarBuilder.m("LT", 0, 0, 0, 0, 2);
        aVarBuilder.m("LU", 0, 0, 0, 0, 2);
        aVarBuilder.m("LV", 0, 0, 0, 0, 2);
        aVarBuilder.m("LY", 4, 2, 4, 3, 2);
        aVarBuilder.m("MA", 2, 1, 2, 1, 2);
        aVarBuilder.m("MC", 0, 2, 2, 2, 2);
        aVarBuilder.m("MD", 1, 2, 0, 0, 2);
        aVarBuilder.m("ME", 1, 2, 1, 2, 2);
        aVarBuilder.m("MF", 1, 2, 1, 0, 2);
        aVarBuilder.m("MG", 3, 4, 3, 3, 2);
        aVarBuilder.m("MH", 4, 2, 2, 4, 2);
        aVarBuilder.m("MK", 1, 0, 0, 0, 2);
        aVarBuilder.m("ML", 4, 4, 1, 1, 2);
        aVarBuilder.m("MM", 2, 3, 2, 2, 2);
        aVarBuilder.m("MN", 2, 4, 1, 1, 2);
        aVarBuilder.m("MO", 0, 2, 4, 4, 2);
        aVarBuilder.m("MP", 0, 2, 2, 2, 2);
        aVarBuilder.m("MQ", 2, 2, 2, 3, 2);
        aVarBuilder.m("MR", 3, 0, 4, 2, 2);
        aVarBuilder.m("MS", 1, 2, 2, 2, 2);
        aVarBuilder.m("MT", 0, 2, 0, 1, 2);
        aVarBuilder.m("MU", 3, 1, 2, 3, 2);
        aVarBuilder.m("MV", 4, 3, 1, 4, 2);
        aVarBuilder.m("MW", 4, 1, 1, 0, 2);
        aVarBuilder.m("MX", 2, 4, 3, 3, 2);
        aVarBuilder.m("MY", 2, 0, 3, 3, 2);
        aVarBuilder.m("MZ", 3, 3, 2, 3, 2);
        aVarBuilder.m("NA", 4, 3, 2, 2, 2);
        aVarBuilder.m("NC", 2, 0, 4, 4, 2);
        aVarBuilder.m("NE", 4, 4, 4, 4, 2);
        aVarBuilder.m("NF", 2, 2, 2, 2, 2);
        aVarBuilder.m("NG", 3, 3, 2, 2, 2);
        aVarBuilder.m("NI", 3, 1, 4, 4, 2);
        aVarBuilder.m("NL", 0, 2, 4, 2, 0);
        aVarBuilder.m("NO", 0, 1, 1, 0, 2);
        aVarBuilder.m("NP", 2, 0, 4, 3, 2);
        aVarBuilder.m("NR", 4, 2, 3, 1, 2);
        aVarBuilder.m("NU", 4, 2, 2, 2, 2);
        aVarBuilder.m("NZ", 0, 2, 1, 2, 4);
        aVarBuilder.m("OM", 2, 2, 0, 2, 2);
        aVarBuilder.m("PA", 1, 3, 3, 4, 2);
        aVarBuilder.m("PE", 2, 4, 4, 4, 2);
        aVarBuilder.m("PF", 2, 2, 1, 1, 2);
        aVarBuilder.m("PG", 4, 3, 3, 2, 2);
        aVarBuilder.m("PH", 3, 0, 3, 4, 4);
        aVarBuilder.m("PK", 3, 2, 3, 3, 2);
        aVarBuilder.m("PL", 1, 0, 2, 2, 2);
        aVarBuilder.m("PM", 0, 2, 2, 2, 2);
        aVarBuilder.m("PR", 1, 2, 2, 3, 4);
        aVarBuilder.m("PS", 3, 3, 2, 2, 2);
        aVarBuilder.m("PT", 1, 1, 0, 0, 2);
        aVarBuilder.m("PW", 1, 2, 3, 0, 2);
        aVarBuilder.m("PY", 2, 0, 3, 3, 2);
        aVarBuilder.m("QA", 2, 3, 1, 2, 2);
        aVarBuilder.m("RE", 1, 0, 2, 1, 2);
        aVarBuilder.m("RO", 1, 1, 1, 2, 2);
        aVarBuilder.m("RS", 1, 2, 0, 0, 2);
        aVarBuilder.m("RU", 0, 1, 0, 1, 2);
        aVarBuilder.m("RW", 4, 3, 3, 4, 2);
        aVarBuilder.m("SA", 2, 2, 2, 1, 2);
        aVarBuilder.m("SB", 4, 2, 4, 2, 2);
        aVarBuilder.m("SC", 4, 2, 0, 1, 2);
        aVarBuilder.m("SD", 4, 4, 4, 3, 2);
        aVarBuilder.m("SE", 0, 0, 0, 0, 2);
        aVarBuilder.m("SG", 0, 0, 3, 3, 4);
        aVarBuilder.m("SH", 4, 2, 2, 2, 2);
        aVarBuilder.m("SI", 0, 1, 0, 0, 2);
        aVarBuilder.m("SJ", 2, 2, 2, 2, 2);
        aVarBuilder.m("SK", 0, 1, 0, 0, 2);
        aVarBuilder.m("SL", 4, 3, 3, 1, 2);
        aVarBuilder.m("SM", 0, 2, 2, 2, 2);
        aVarBuilder.m("SN", 4, 4, 4, 3, 2);
        aVarBuilder.m("SO", 3, 4, 4, 4, 2);
        aVarBuilder.m("SR", 3, 2, 3, 1, 2);
        aVarBuilder.m("SS", 4, 1, 4, 2, 2);
        aVarBuilder.m("ST", 2, 2, 1, 2, 2);
        aVarBuilder.m("SV", 2, 1, 4, 4, 2);
        aVarBuilder.m("SX", 2, 2, 1, 0, 2);
        aVarBuilder.m("SY", 4, 3, 2, 2, 2);
        aVarBuilder.m("SZ", 3, 4, 3, 4, 2);
        aVarBuilder.m("TC", 1, 2, 1, 0, 2);
        aVarBuilder.m("TD", 4, 4, 4, 4, 2);
        aVarBuilder.m("TG", 3, 2, 1, 0, 2);
        aVarBuilder.m("TH", 1, 3, 4, 3, 0);
        aVarBuilder.m("TJ", 4, 4, 4, 4, 2);
        aVarBuilder.m("TL", 4, 1, 4, 4, 2);
        aVarBuilder.m("TM", 4, 2, 1, 2, 2);
        aVarBuilder.m("TN", 2, 1, 1, 1, 2);
        aVarBuilder.m("TO", 3, 3, 4, 2, 2);
        aVarBuilder.m("TR", 1, 2, 1, 1, 2);
        aVarBuilder.m("TT", 1, 3, 1, 3, 2);
        aVarBuilder.m("TV", 3, 2, 2, 4, 2);
        aVarBuilder.m("TW", 0, 0, 0, 0, 1);
        aVarBuilder.m("TZ", 3, 3, 3, 2, 2);
        aVarBuilder.m("UA", 0, 3, 0, 0, 2);
        aVarBuilder.m("UG", 3, 2, 2, 3, 2);
        aVarBuilder.m("US", 0, 1, 3, 3, 3);
        aVarBuilder.m("UY", 2, 1, 1, 1, 2);
        aVarBuilder.m("UZ", 2, 0, 3, 2, 2);
        aVarBuilder.m("VC", 2, 2, 2, 2, 2);
        aVarBuilder.m("VE", 4, 4, 4, 4, 2);
        aVarBuilder.m("VG", 2, 2, 1, 2, 2);
        aVarBuilder.m("VI", 1, 2, 2, 4, 2);
        aVarBuilder.m("VN", 0, 1, 4, 4, 2);
        aVarBuilder.m("VU", 4, 1, 3, 1, 2);
        aVarBuilder.m("WS", 3, 1, 4, 2, 2);
        aVarBuilder.m("XK", 1, 1, 1, 0, 2);
        aVarBuilder.m("YE", 4, 4, 4, 4, 2);
        aVarBuilder.m("YT", 3, 2, 1, 3, 2);
        aVarBuilder.m("ZA", 2, 3, 2, 2, 2);
        aVarBuilder.m("ZM", 3, 2, 2, 3, 2);
        aVarBuilder.m("ZW", 3, 3, 3, 3, 2);
        return aVarBuilder.h();
    }

    private long k(int i6) {
        Long l6 = (Long) this.f13059b.get(Integer.valueOf(i6));
        if (l6 == null) {
            l6 = (Long) this.f13059b.get(0);
        }
        if (l6 == null) {
            l6 = 1000000L;
        }
        return l6.longValue();
    }

    public static synchronized q l(Context context) {
        if (f13057v == null) {
            f13057v = new b(context).a();
        }
        return f13057v;
    }

    private static boolean m(o oVar, boolean z5) {
        return z5 && !oVar.d(8);
    }

    private void n(int i6, long j6, long j7) {
        if (i6 == 0 && j6 == 0 && j7 == this.f13070m) {
            return;
        }
        this.f13070m = j7;
        this.f13060c.c(i6, j6, j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o() {
        int iW;
        if (this.f13071n) {
            iW = this.f13072o;
        } else {
            Context context = this.f13058a;
            iW = context == null ? 0 : s0.W(context);
        }
        if (this.f13066i == iW) {
            return;
        }
        this.f13066i = iW;
        if (iW != 1 && iW != 0 && iW != 8) {
            this.f13069l = k(iW);
            long jC = this.f13062e.c();
            n(this.f13063f > 0 ? (int) (jC - this.f13064g) : 0, this.f13065h, this.f13069l);
            this.f13064g = jC;
            this.f13065h = 0L;
            this.f13068k = 0L;
            this.f13067j = 0L;
            this.f13061d.i();
        }
    }

    @Override // q2.i0
    public synchronized void a(l lVar, o oVar, boolean z5) {
        if (m(oVar, z5)) {
            if (this.f13063f == 0) {
                this.f13064g = this.f13062e.c();
            }
            this.f13063f++;
        }
    }

    @Override // q2.e
    public void b(e.a aVar) {
        this.f13060c.e(aVar);
    }

    @Override // q2.e
    public i0 c() {
        return this;
    }

    @Override // q2.i0
    public synchronized void d(l lVar, o oVar, boolean z5) {
        if (m(oVar, z5)) {
            com.google.android.exoplayer2.util.a.g(this.f13063f > 0);
            long jC = this.f13062e.c();
            int i6 = (int) (jC - this.f13064g);
            this.f13067j += (long) i6;
            long j6 = this.f13068k;
            long j7 = this.f13065h;
            this.f13068k = j6 + j7;
            if (i6 > 0) {
                this.f13061d.c((int) Math.sqrt(j7), (j7 * 8000.0f) / i6);
                if (this.f13067j >= 2000 || this.f13068k >= 524288) {
                    this.f13069l = (long) this.f13061d.f(0.5f);
                }
                n(i6, this.f13065h, this.f13069l);
                this.f13064g = jC;
                this.f13065h = 0L;
            }
            this.f13063f--;
        }
    }

    @Override // q2.e
    public synchronized long e() {
        return this.f13069l;
    }

    @Override // q2.i0
    public void f(l lVar, o oVar, boolean z5) {
    }

    @Override // q2.i0
    public synchronized void g(l lVar, o oVar, boolean z5, int i6) {
        if (m(oVar, z5)) {
            this.f13065h += (long) i6;
        }
    }

    @Override // q2.e
    public void h(Handler handler, e.a aVar) {
        com.google.android.exoplayer2.util.a.e(handler);
        com.google.android.exoplayer2.util.a.e(aVar);
        this.f13060c.b(handler, aVar);
    }
}
