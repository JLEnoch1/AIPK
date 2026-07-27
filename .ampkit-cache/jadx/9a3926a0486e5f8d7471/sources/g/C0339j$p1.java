package g;

/* JADX INFO: renamed from: g.j$p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0339j$p1 extends AbstractC0343j$q1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f10447d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0339j$p1(j$A0 j_a0, Object obj) {
        this(j_a0, obj, 0);
        this.f10446c = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0339j$p1(j$B0 j_b0, Object obj, int i6) {
        super(j_b0);
        this.f10446c = i6;
        this.f10447d = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0339j$p1(j$B0 j_b0, Object[] objArr) {
        this(j_b0, objArr, 1);
        this.f10446c = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0339j$p1(C0339j$p1 c0339j$p1, j$A0 j_a0, int i6) {
        super(c0339j$p1, j_a0, i6);
        this.f10446c = 0;
        this.f10447d = c0339j$p1.f10447d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0339j$p1(C0339j$p1 c0339j$p1, j$B0 j_b0, int i6) {
        super(c0339j$p1, j_b0, i6);
        this.f10446c = 1;
        this.f10447d = (Object[]) c0339j$p1.f10447d;
    }

    @Override // g.AbstractC0343j$q1
    final void a() {
        switch (this.f10446c) {
            case 0:
                ((j$A0) this.f10454a).u(this.f10455b, this.f10447d);
                break;
            default:
                this.f10454a.p((Object[]) this.f10447d, this.f10455b);
                break;
        }
    }

    @Override // g.AbstractC0343j$q1
    final C0339j$p1 b(int i6, int i7) {
        switch (this.f10446c) {
            case 0:
                return new C0339j$p1(this, ((j$A0) this.f10454a).c(i6), i7);
            default:
                return new C0339j$p1(this, this.f10454a.c(i6), i7);
        }
    }
}
