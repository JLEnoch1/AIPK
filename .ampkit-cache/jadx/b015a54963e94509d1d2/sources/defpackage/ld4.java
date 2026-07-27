package defpackage;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.v0;
import defpackage.sd3;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ld4 implements ns0 {
    private static final Pattern g = Pattern.compile("LOCAL:([^,]+)");
    private static final Pattern h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f23886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wx3 f23887b;
    private ps0 d;
    private int f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f23888c = new cq2();
    private byte[] e = new byte[1024];

    public ld4(@Nullable String str, wx3 wx3Var) {
        this.f23886a = str;
        this.f23887b = wx3Var;
    }

    @RequiresNonNull({"output"})
    private cz3 b(long j) {
        cz3 cz3VarF = this.d.f(0, 3);
        cz3VarF.d(new v0.b().g0("text/vtt").X(this.f23886a).k0(j).G());
        this.d.s();
        return cz3VarF;
    }

    @RequiresNonNull({"output"})
    private void f() throws ParserException {
        cq2 cq2Var = new cq2(this.e);
        md4.e(cq2Var);
        long jF = 0;
        long jD = 0;
        for (String strQ = cq2Var.q(); !TextUtils.isEmpty(strQ); strQ = cq2Var.q()) {
            if (strQ.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = g.matcher(strQ);
                if (!matcher.find()) {
                    throw ParserException.createForMalformedContainer("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strQ, null);
                }
                Matcher matcher2 = h.matcher(strQ);
                if (!matcher2.find()) {
                    throw ParserException.createForMalformedContainer("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strQ, null);
                }
                jD = md4.d((String) mf.e(matcher.group(1)));
                jF = wx3.f(Long.parseLong((String) mf.e(matcher2.group(1))));
            }
        }
        Matcher matcherA = md4.a(cq2Var);
        if (matcherA == null) {
            b(0L);
            return;
        }
        long jD2 = md4.d((String) mf.e(matcherA.group(1)));
        long jB = this.f23887b.b(wx3.j((jF + jD2) - jD));
        cz3 cz3VarB = b(jB - jD2);
        this.f23888c.Q(this.e, this.f);
        cz3VarB.a(this.f23888c, this.f);
        cz3VarB.b(jB, 1, this.f, 0, null);
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.d = ps0Var;
        ps0Var.p(new sd3.b(-9223372036854775807L));
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        mf.e(this.d);
        int length = (int) os0Var.getLength();
        int i = this.f;
        byte[] bArr = this.e;
        if (i == bArr.length) {
            this.e = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.e;
        int i2 = this.f;
        int i3 = os0Var.read(bArr2, i2, bArr2.length - i2);
        if (i3 != -1) {
            int i4 = this.f + i3;
            this.f = i4;
            if (length == -1 || i4 != length) {
                return 0;
            }
        }
        f();
        return -1;
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        os0Var.c(this.e, 0, 6, false);
        this.f23888c.Q(this.e, 6);
        if (md4.b(this.f23888c)) {
            return true;
        }
        os0Var.c(this.e, 6, 3, false);
        this.f23888c.Q(this.e, 9);
        return md4.b(this.f23888c);
    }

    @Override // defpackage.ns0
    public void release() {
    }
}
