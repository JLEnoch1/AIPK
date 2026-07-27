package com.secret.prettyhezi;

import android.graphics.Color;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.Registration.AmpQEoT;
import com.secret.prettyhezi.Registration.XLP4p1wpM;
import com.secret.prettyhezi.ScoreExchange.DmPULkH;
import com.secret.prettyhezi.ScoreExchange.XWO8XRKV;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.controls.f0;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.message.LN8s2nY;
import java.io.IOException;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static i f8614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static Ringtone f8615k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f8620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f8621f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f8622g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f8623h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f8624i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.secret.prettyhezi.ScoreExchange.b[][] f8616a = new com.secret.prettyhezi.ScoreExchange.b[4][];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f8617b = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f8618c = {"buyStatus", "selStatus", "buyCodeStatus", "sellCodeStatus"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean[] f8619d = new boolean[4];

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8625a;

        a(Yclh4J3zF yclh4J3zF) {
            this.f8625a = yclh4J3zF;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.u(this.f8625a);
            Yclh4J3zF yclh4J3zF = this.f8625a;
            if (!(yclh4J3zF instanceof LN8s2nY) || yclh4J3zF.isDestroyed() || this.f8625a.isFinishing()) {
                return;
            }
            ((LN8s2nY) this.f8625a).n1();
        }
    }

    class b extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f8627a;

        b(int i6) {
            this.f8627a = i6;
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            i.this.f8619d[this.f8627a] = false;
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
            boolean[] zArr = i.this.f8619d;
            int i7 = this.f8627a;
            zArr[i7] = false;
            if (i7 == 2) {
                com.secret.prettyhezi.Registration.f.a();
            }
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            boolean z5;
            boolean z6;
            boolean z7 = false;
            i.this.f8619d[this.f8627a] = false;
            com.secret.prettyhezi.ScoreExchange.c cVar = (com.secret.prettyhezi.ScoreExchange.c) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.ScoreExchange.c.class);
            if (cVar.code != 200) {
                d();
                return;
            }
            com.secret.prettyhezi.ScoreExchange.b[] bVarArr = cVar.data;
            if (bVarArr.length > 0) {
                int length = bVarArr.length;
                int i6 = 0;
                z6 = false;
                while (true) {
                    if (i6 >= length) {
                        z5 = false;
                        break;
                    }
                    com.secret.prettyhezi.ScoreExchange.b bVar = bVarArr[i6];
                    if (bVar.canTalk()) {
                        z5 = true;
                        break;
                    } else {
                        if (bVar.status == 0) {
                            z6 = true;
                        }
                        i6++;
                    }
                }
            } else {
                z5 = false;
                z6 = false;
            }
            if (!z5 && !z6) {
                i.this.r(this.f8627a, 1);
            }
            if (!z5) {
                i.this.f8620e.f8631a[this.f8627a] = false;
            }
            i iVar = i.this;
            if (!iVar.m(iVar.f8616a[this.f8627a], cVar.data)) {
                int i7 = this.f8627a;
                if (i7 == 1 || i7 == 3) {
                    i iVar2 = i.this;
                    boolean zK = iVar2.k(iVar2.f8616a[i7], cVar.data, 1);
                    i iVar3 = i.this;
                    boolean zK2 = iVar3.k(iVar3.f8616a[this.f8627a], cVar.data, 2);
                    boolean zL = i.this.l(cVar.data, 1);
                    boolean zL2 = i.this.l(cVar.data, 2);
                    if (zK || zK2) {
                        i.p();
                    }
                    int i8 = this.f8627a;
                    if (i8 == 1) {
                        e eVar = i.this.f8620e;
                        eVar.f8634d = zL && (eVar.f8634d || zK);
                        if (zL2 && (eVar.f8635e || zK2)) {
                            z7 = true;
                        }
                        eVar.f8635e = z7;
                    } else if (i8 == 3) {
                        e eVar2 = i.this.f8620e;
                        eVar2.f8636f = zL && (eVar2.f8636f || zK);
                        if (zL2 && (eVar2.f8637g || zK2)) {
                            z7 = true;
                        }
                        eVar2.f8637g = z7;
                    }
                } else if (i7 == 0) {
                    i iVar4 = i.this;
                    iVar4.f8620e.f8632b = iVar4.l(cVar.data, 1);
                } else if (i7 == 2) {
                    i iVar5 = i.this;
                    iVar5.f8620e.f8633c = iVar5.l(cVar.data, 1);
                }
                i iVar6 = i.this;
                iVar6.f8616a[this.f8627a] = cVar.data;
                iVar6.t();
            }
            if (z5) {
                i.this.i();
            }
        }

        void d() {
            i.this.f8619d[this.f8627a] = false;
        }
    }

    class c extends j.e {
        c() {
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            i.this.f8624i = false;
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
            i.this.f8624i = false;
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            e eVar;
            i.this.f8624i = false;
            h hVar = (h) com.secret.prettyhezi.f.d(str, h.class);
            if (hVar.code != 200) {
                d();
                return;
            }
            if (hVar.countAll() > 0) {
                h hVar2 = i.this.f8623h;
                if (hVar2 != null && hVar2.isSame(hVar)) {
                    return;
                }
                i iVar = i.this;
                iVar.f8623h = hVar;
                eVar = iVar.f8620e;
            } else {
                i iVar2 = i.this;
                iVar2.f8623h = null;
                eVar = iVar2.f8620e;
            }
            eVar.f();
            i.this.t();
        }

        void d() {
            i.this.f8624i = false;
        }
    }

    public class d extends Thread {
        public d() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!i.this.f8622g && MainApplication.f() != 0 && i.this.n()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                i iVar = i.this;
                if (jCurrentTimeMillis - iVar.f8621f >= 30000) {
                    iVar.f8621f = jCurrentTimeMillis;
                    for (int i6 = 0; i6 < 4; i6++) {
                        i iVar2 = i.this;
                        if (iVar2.f8617b[i6] == 2) {
                            iVar2.h(i6);
                        }
                    }
                }
                try {
                    Thread.sleep(20000L);
                } catch (Exception unused) {
                }
            }
            i.this.f8621f = 0L;
        }
    }

    class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean[] f8631a = new boolean[4];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f8632b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8633c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f8634d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f8635e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f8636f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f8637g = false;

        public e() {
        }

        boolean a() {
            return this.f8631a[2];
        }

        boolean b() {
            return this.f8631a[0];
        }

        boolean c() {
            return this.f8631a[3] || this.f8636f || this.f8637g;
        }

        boolean d() {
            return this.f8631a[1] || this.f8634d || this.f8635e;
        }

        boolean e() {
            for (int i6 = 0; i6 < 4; i6++) {
                if (this.f8631a[i6]) {
                    return false;
                }
            }
            return (this.f8634d || this.f8635e || this.f8636f || this.f8637g || this.f8632b || this.f8633c) ? false : true;
        }

        void f() {
            for (int i6 = 0; i6 < 4; i6++) {
                i iVar = i.this;
                h hVar = iVar.f8623h;
                boolean z5 = hVar != null && hVar.count(iVar.f8616a[i6]) > 0;
                if (z5 && !this.f8631a[i6]) {
                    i.p();
                }
                this.f8631a[i6] = z5;
            }
        }
    }

    class f extends LinearLayout {

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ i f8640d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Yclh4J3zF f8641e;

            a(i iVar, Yclh4J3zF yclh4J3zF) {
                this.f8640d = iVar;
                this.f8641e = yclh4J3zF;
            }

            @Override // g4.e
            public void a(View view) {
                ((ViewGroup) f.this.getParent()).removeView(f.this);
                this.f8641e.f8220b = false;
                i.s();
                e eVar = i.this.f8620e;
                boolean[] zArr = eVar.f8631a;
                if (!zArr[0]) {
                    if (!zArr[1]) {
                        if (!zArr[3]) {
                            if (eVar.d()) {
                                eVar = i.this.f8620e;
                            } else if (i.this.f8620e.c()) {
                                eVar = i.this.f8620e;
                            } else {
                                e eVar2 = i.this.f8620e;
                                if (!eVar2.f8632b) {
                                    if (eVar2.f8631a[2] || eVar2.f8633c) {
                                        this.f8641e.A0(XLP4p1wpM.class);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        eVar.f8636f = false;
                        eVar.f8637g = false;
                        this.f8641e.A0(AmpQEoT.class);
                        return;
                    }
                    eVar.f8634d = false;
                    eVar.f8635e = false;
                    this.f8641e.A0(XWO8XRKV.class);
                    return;
                }
                this.f8641e.A0(DmPULkH.class);
            }
        }

        public f(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
            setPadding(g4.h.r(6.0f), g4.h.r(4.0f), g4.h.r(6.0f), g4.h.r(4.0f));
            setOrientation(0);
            setBackground(g4.h.c(Color.parseColor("#eeffffff"), 1.0f, -65536, 4.0f));
            setGravity(17);
            String str = "您有买单需要处理，请立刻处理以免超时";
            int i6 = 15;
            if (!i.this.f8620e.b()) {
                if (i.this.f8620e.d()) {
                    str = "您有卖单需要处理，请立刻处理以免超时影响您的售卖积分权限";
                } else if (i.this.f8620e.c()) {
                    str = "您有卖单需要处理，请立刻处理以免超时影响您的售卖注册码权限";
                } else {
                    e eVar = i.this.f8620e;
                    if (!eVar.f8632b && !eVar.a()) {
                        if (i.this.f8620e.f8633c) {
                            str = "您正在购买注册码，请立刻处理以免超时";
                        } else {
                            str = HttpUrl.FRAGMENT_ENCODE_SET;
                        }
                    }
                }
                i6 = 14;
            }
            addView(g4.d.c(yclh4J3zF, i6, -65536, str, 17), new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (i.this.f8620e.f8632b) {
                com.secret.prettyhezi.ScoreExchange.b bVarJ = i.this.j(i.this.f8616a[0], 1);
                if (bVarJ != null) {
                    addView(new f0(yclh4J3zF, (int) (1800 - ((System.currentTimeMillis() / 1000) - (bVarJ.update_time + ((long) g4.h.o()))))), new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(40.0f)));
                } else {
                    i.this.f8620e.f8632b = false;
                }
            }
            if (i.this.f8620e.f8633c) {
                com.secret.prettyhezi.ScoreExchange.b bVarJ2 = i.this.j(i.this.f8616a[2], 1);
                if (bVarJ2 != null) {
                    addView(new f0(yclh4J3zF, (int) (1800 - ((System.currentTimeMillis() / 1000) - (bVarJ2.update_time + ((long) g4.h.o()))))), new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(40.0f)));
                } else {
                    i.this.f8620e.f8633c = false;
                }
            }
            setOnClickListener(new a(i.this, yclh4J3zF));
        }
    }

    static class g implements Serializable {
        public long chat_id;
        public int msgs;

        g() {
        }
    }

    public static class h extends com.secret.prettyhezi.Server.w {
        public g[] data;

        public int count(com.secret.prettyhezi.ScoreExchange.b[] bVarArr) {
            g[] gVarArr;
            if (bVarArr == null || bVarArr.length == 0 || (gVarArr = this.data) == null || gVarArr.length == 0) {
                return 0;
            }
            int i6 = 0;
            for (com.secret.prettyhezi.ScoreExchange.b bVar : bVarArr) {
                g[] gVarArr2 = this.data;
                int length = gVarArr2.length;
                int i7 = 0;
                while (true) {
                    if (i7 < length) {
                        g gVar = gVarArr2[i7];
                        if (gVar.chat_id == bVar.chat_id) {
                            i6 += gVar.msgs;
                            break;
                        }
                        i7++;
                    }
                }
            }
            return i6;
        }

        public int countAll() {
            g[] gVarArr = this.data;
            if (gVarArr == null || gVarArr.length == 0) {
                return 0;
            }
            int i6 = 0;
            for (g gVar : gVarArr) {
                i6 += gVar.msgs;
            }
            return i6;
        }

        public int getCountFor(long j6) {
            for (g gVar : this.data) {
                if (gVar.chat_id == j6) {
                    return gVar.msgs;
                }
            }
            return 0;
        }

        public boolean isSame(h hVar) {
            g[] gVarArr = this.data;
            if (gVarArr.length != hVar.data.length) {
                return false;
            }
            for (g gVar : gVarArr) {
                if (gVar.msgs != hVar.getCountFor(gVar.chat_id)) {
                    return false;
                }
            }
            return true;
        }
    }

    public i() {
        for (int i6 = 0; i6 < 4; i6++) {
            this.f8617b[i6] = g4.f.a().d(this.f8618c[i6], 0);
            int[] iArr = this.f8617b;
            if (iArr[i6] != 1) {
                iArr[i6] = 2;
            }
        }
        o();
        this.f8620e = new e();
        f8614j = this;
    }

    public static void p() {
        Ringtone ringtone = RingtoneManager.getRingtone(MainApplication.f6868r, RingtoneManager.getDefaultUri(2));
        f8615k = ringtone;
        ringtone.play();
    }

    public static void s() {
        Ringtone ringtone = f8615k;
        if (ringtone != null) {
            if (ringtone.isPlaying()) {
                f8615k.stop();
            }
            f8615k = null;
        }
    }

    public void a() {
        if (n() && this.f8621f == 0 && MainApplication.f() != 0) {
            new d().start();
        }
    }

    public void b(long j6) {
        h hVar = this.f8623h;
        if (hVar == null) {
            return;
        }
        for (g gVar : hVar.data) {
            if (gVar.chat_id == j6) {
                gVar.msgs = 0;
            }
        }
        this.f8620e.f();
    }

    public void c() {
        this.f8622g = true;
    }

    public com.secret.prettyhezi.ScoreExchange.b d(int i6, long j6) {
        com.secret.prettyhezi.ScoreExchange.b[] bVarArr = this.f8616a[i6];
        if (bVarArr != null && bVarArr.length != 0) {
            for (com.secret.prettyhezi.ScoreExchange.b bVar : bVarArr) {
                if (bVar.chat_id == j6) {
                    return bVar;
                }
            }
        }
        return null;
    }

    public int e(long j6) {
        h hVar = this.f8623h;
        if (hVar == null) {
            return 0;
        }
        return hVar.getCountFor(j6);
    }

    public void f() {
        a0 a0VarR = MainApplication.f6868r.r();
        for (int i6 = 0; i6 < 4; i6++) {
            int i7 = 2;
            if (a0VarR != null && ((i6 != 2 && a0VarR.grade == 0) || (i6 == 2 && a0VarR.grade > 0))) {
                i7 = 1;
            }
            this.f8617b[i6] = i7;
            g4.f.a().o(this.f8618c[i6], i7);
        }
        a();
    }

    public void g(int i6) {
        int[] iArr = this.f8617b;
        if (iArr[i6] == 2) {
            return;
        }
        iArr[i6] = 2;
        g4.f.a().o(this.f8618c[i6], 2);
        a();
    }

    public void h(int i6) {
        String str;
        com.secret.prettyhezi.Registration.g gVar;
        boolean[] zArr = this.f8619d;
        if (zArr[i6]) {
            return;
        }
        zArr[i6] = true;
        b bVar = new b(i6);
        if (i6 == 0 || i6 == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append(com.secret.prettyhezi.Server.v.f7323a);
            sb.append(i6 == 0 ? "transaction/buyer/json" : "transaction/seller/json");
            j.o(sb.toString(), true, bVar);
            return;
        }
        if (i6 == 3) {
            str = com.secret.prettyhezi.Server.v.f7323a + "registration/seller/json";
            gVar = new com.secret.prettyhezi.Registration.g("a");
        } else {
            if (i6 != 2) {
                return;
            }
            str = com.secret.prettyhezi.Server.v.f7323a + "registration/buyer/json";
            gVar = new com.secret.prettyhezi.Registration.g("a");
        }
        j.r(str, gVar, true, bVar);
    }

    void i() {
        if (this.f8624i) {
            return;
        }
        this.f8624i = true;
        j.o(com.secret.prettyhezi.Server.v.f7323a + "chat/msgs/json", true, new c());
    }

    com.secret.prettyhezi.ScoreExchange.b j(com.secret.prettyhezi.ScoreExchange.b[] bVarArr, int i6) {
        if (bVarArr != null && bVarArr.length != 0) {
            for (com.secret.prettyhezi.ScoreExchange.b bVar : bVarArr) {
                if (bVar.status == i6) {
                    return bVar;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x003c, code lost:
    
        if (r8 != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003e, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean k(com.secret.prettyhezi.ScoreExchange.b[] bVarArr, com.secret.prettyhezi.ScoreExchange.b[] bVarArr2, int i6) {
        boolean z5;
        if (bVarArr2 != null && bVarArr2.length != 0) {
            boolean z6 = bVarArr != null && bVarArr.length > 0;
            for (com.secret.prettyhezi.ScoreExchange.b bVar : bVarArr2) {
                if (bVar.status == i6) {
                    if (!z6) {
                        return true;
                    }
                    int length = bVarArr.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length) {
                            z5 = false;
                            break;
                        }
                        com.secret.prettyhezi.ScoreExchange.b bVar2 = bVarArr[i7];
                        if (bVar2.id != bVar.id) {
                            i7++;
                        } else {
                            if (bVar2.status != i6) {
                                return true;
                            }
                            z5 = true;
                        }
                    }
                }
            }
        }
        return false;
    }

    boolean l(com.secret.prettyhezi.ScoreExchange.b[] bVarArr, int i6) {
        return j(bVarArr, i6) != null;
    }

    boolean m(com.secret.prettyhezi.ScoreExchange.b[] bVarArr, com.secret.prettyhezi.ScoreExchange.b[] bVarArr2) {
        boolean z5;
        boolean z6 = bVarArr != null && bVarArr.length > 0;
        if (z6 != (bVarArr2 != null && bVarArr2.length > 0)) {
            return false;
        }
        if (!z6) {
            return true;
        }
        if (bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (com.secret.prettyhezi.ScoreExchange.b bVar : bVarArr) {
            int length = bVarArr2.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    z5 = false;
                    break;
                }
                com.secret.prettyhezi.ScoreExchange.b bVar2 = bVarArr2[i6];
                if (bVar2.id != bVar.id) {
                    i6++;
                } else {
                    if (bVar2.status != bVar.status) {
                        return false;
                    }
                    z5 = true;
                }
            }
            if (!z5) {
                return false;
            }
        }
        return true;
    }

    boolean n() {
        for (int i6 = 0; i6 < 4; i6++) {
            if (this.f8617b[i6] != 1) {
                return true;
            }
        }
        return false;
    }

    void o() {
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR != null) {
            if (a0VarR.grade != 0) {
                this.f8617b[2] = 1;
                return;
            }
            int[] iArr = this.f8617b;
            iArr[1] = 1;
            iArr[0] = 1;
            iArr[3] = 1;
        }
    }

    public void q(View view) {
        if (view == null || !(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (viewGroup.getChildAt(i6) instanceof f) {
                ((f) viewGroup.getChildAt(i6)).removeAllViews();
                viewGroup.removeViewAt(i6);
                return;
            }
        }
    }

    public void r(int i6, int i7) {
        this.f8617b[i6] = i7;
        g4.f.a().o(this.f8618c[i6], i7);
    }

    void t() {
        Yclh4J3zF yclh4J3zFJ = g4.h.j();
        if (yclh4J3zFJ != null) {
            yclh4J3zFJ.runOnUiThread(new a(yclh4J3zFJ));
        }
    }

    public void u(Yclh4J3zF yclh4J3zF) {
        ViewGroup.MarginLayoutParams layoutParams;
        if (!(!this.f8620e.e())) {
            if (yclh4J3zF.f8220b) {
                yclh4J3zF.f8220b = false;
                q(yclh4J3zF.n0());
                return;
            }
            return;
        }
        if (this.f8620e.c() && (yclh4J3zF instanceof AmpQEoT)) {
            e eVar = this.f8620e;
            eVar.f8636f = false;
            eVar.f8637g = false;
            ((AmpQEoT) yclh4J3zF).T0();
            return;
        }
        if (this.f8620e.d() && (yclh4J3zF instanceof XWO8XRKV)) {
            e eVar2 = this.f8620e;
            eVar2.f8634d = false;
            eVar2.f8635e = false;
            ((XWO8XRKV) yclh4J3zF).T0();
            return;
        }
        if (this.f8620e.b() && (yclh4J3zF instanceof DmPULkH)) {
            ((DmPULkH) yclh4J3zF).T0();
            return;
        }
        if (this.f8620e.a() && (yclh4J3zF instanceof XLP4p1wpM)) {
            ((XLP4p1wpM) yclh4J3zF).T0();
            return;
        }
        View viewN0 = yclh4J3zF.n0();
        if (viewN0 == null || !(viewN0 instanceof ViewGroup)) {
            return;
        }
        q(viewN0);
        ViewGroup viewGroup = (ViewGroup) viewN0;
        yclh4J3zF.f8220b = true;
        View fVar = new f(yclh4J3zF);
        int iR = g4.h.r(52.0f);
        if (viewGroup instanceof LinearLayout) {
            layoutParams = new LinearLayout.LayoutParams(-1, iR);
            int iR2 = g4.h.r(46.0f);
            layoutParams.rightMargin = iR2;
            layoutParams.leftMargin = iR2;
            viewGroup.addView(fVar, 0, layoutParams);
        } else {
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, iR);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, iR);
            } else {
                layoutParams = null;
            }
            int iR3 = g4.h.r(46.0f);
            layoutParams.rightMargin = iR3;
            layoutParams.leftMargin = iR3;
            viewGroup.addView(fVar, layoutParams);
        }
        if (layoutParams == null) {
            yclh4J3zF.f8220b = false;
        }
    }
}
