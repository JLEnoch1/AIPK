package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import c1.a0;
import c1.w;
import c1.x;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.k0;
import com.google.android.exoplayer2.util.y;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class u implements c1.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f4507g = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f4508h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0 f4510b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c1.k f4512d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4514f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f4511c = new y();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f4513e = new byte[Segment.SHARE_MINIMUM];

    public u(String str, k0 k0Var) {
        this.f4509a = str;
        this.f4510b = k0Var;
    }

    private a0 b(long j6) {
        a0 a0VarE = this.f4512d.e(0, 3);
        a0VarE.e(new s0.b().e0("text/vtt").V(this.f4509a).i0(j6).E());
        this.f4512d.g();
        return a0VarE;
    }

    private void e() throws f1 {
        y yVar = new y(this.f4513e);
        n2.i.e(yVar);
        long jF = 0;
        long jD = 0;
        for (String strM = yVar.m(); !TextUtils.isEmpty(strM); strM = yVar.m()) {
            if (strM.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f4507g.matcher(strM);
                if (!matcher.find()) {
                    throw new f1(strM.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strM) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "));
                }
                Matcher matcher2 = f4508h.matcher(strM);
                if (!matcher2.find()) {
                    throw new f1(strM.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strM) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "));
                }
                jD = n2.i.d((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
                jF = k0.f(Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher2.group(1))));
            }
        }
        Matcher matcherA = n2.i.a(yVar);
        if (matcherA == null) {
            b(0L);
            return;
        }
        long jD2 = n2.i.d((String) com.google.android.exoplayer2.util.a.e(matcherA.group(1)));
        long jB = this.f4510b.b(k0.j((jF + jD2) - jD));
        a0 a0VarB = b(jB - jD2);
        this.f4511c.K(this.f4513e, this.f4514f);
        a0VarB.a(this.f4511c, this.f4514f);
        a0VarB.d(jB, 1, this.f4514f, 0, null);
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(c1.k kVar) {
        this.f4512d = kVar;
        kVar.r(new x.b(-9223372036854775807L));
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        throw new IllegalStateException();
    }

    @Override // c1.i
    public int g(c1.j jVar, w wVar) throws f1 {
        com.google.android.exoplayer2.util.a.e(this.f4512d);
        int iA = (int) jVar.a();
        int i6 = this.f4514f;
        byte[] bArr = this.f4513e;
        if (i6 == bArr.length) {
            this.f4513e = Arrays.copyOf(bArr, ((iA != -1 ? iA : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f4513e;
        int i7 = this.f4514f;
        int i8 = jVar.read(bArr2, i7, bArr2.length - i7);
        if (i8 != -1) {
            int i9 = this.f4514f + i8;
            this.f4514f = i9;
            if (iA == -1 || i9 != iA) {
                return 0;
            }
        }
        e();
        return -1;
    }

    @Override // c1.i
    public boolean h(c1.j jVar) {
        jVar.l(this.f4513e, 0, 6, false);
        this.f4511c.K(this.f4513e, 6);
        if (n2.i.b(this.f4511c)) {
            return true;
        }
        jVar.l(this.f4513e, 6, 3, false);
        this.f4511c.K(this.f4513e, 9);
        return n2.i.b(this.f4511c);
    }
}
