package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class cs0 implements vq3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i60 f19919a = new i60();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yq3 f19920b = new yq3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Deque<zq3> f19921c = new ArrayDeque();
    private int d;
    private boolean e;

    class a extends zq3 {
        a() {
        }

        @Override // defpackage.ba0
        public void p() {
            cs0.this.i(this);
        }
    }

    private static final class b implements uq3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f19922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImmutableList<h60> f19923b;

        public b(long j, ImmutableList<h60> immutableList) {
            this.f19922a = j;
            this.f19923b = immutableList;
        }

        @Override // defpackage.uq3
        public int a(long j) {
            return this.f19922a > j ? 0 : -1;
        }

        @Override // defpackage.uq3
        public List<h60> c(long j) {
            return j >= this.f19922a ? this.f19923b : ImmutableList.of();
        }

        @Override // defpackage.uq3
        public long d(int i) {
            mf.a(i == 0);
            return this.f19922a;
        }

        @Override // defpackage.uq3
        public int e() {
            return 1;
        }
    }

    public cs0() {
        for (int i = 0; i < 2; i++) {
            this.f19921c.addFirst(new a());
        }
        this.d = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(zq3 zq3Var) {
        mf.g(this.f19921c.size() < 2);
        mf.a(!this.f19921c.contains(zq3Var));
        zq3Var.g();
        this.f19921c.addFirst(zq3Var);
    }

    @Override // defpackage.vq3
    public void a(long j) {
    }

    @Override // defpackage.x90
    @Nullable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public yq3 d() throws SubtitleDecoderException {
        mf.g(!this.e);
        if (this.d != 0) {
            return null;
        }
        this.d = 1;
        return this.f19920b;
    }

    @Override // defpackage.x90
    public void flush() {
        mf.g(!this.e);
        this.f19920b.g();
        this.d = 0;
    }

    @Override // defpackage.x90
    @Nullable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public zq3 b() throws SubtitleDecoderException {
        mf.g(!this.e);
        if (this.d != 2 || this.f19921c.isEmpty()) {
            return null;
        }
        zq3 zq3VarRemoveFirst = this.f19921c.removeFirst();
        if (this.f19920b.l()) {
            zq3VarRemoveFirst.f(4);
        } else {
            yq3 yq3Var = this.f19920b;
            zq3VarRemoveFirst.q(this.f19920b.e, new b(yq3Var.e, this.f19919a.a(((ByteBuffer) mf.e(yq3Var.f9360c)).array())), 0L);
        }
        this.f19920b.g();
        this.d = 0;
        return zq3VarRemoveFirst;
    }

    @Override // defpackage.x90
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(yq3 yq3Var) throws SubtitleDecoderException {
        mf.g(!this.e);
        mf.g(this.d == 1);
        mf.a(this.f19920b == yq3Var);
        this.d = 2;
    }

    @Override // defpackage.x90
    public void release() {
        this.e = true;
    }
}
