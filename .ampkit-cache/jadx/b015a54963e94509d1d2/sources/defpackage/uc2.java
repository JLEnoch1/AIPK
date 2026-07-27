package defpackage;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class uc2 implements fk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final fk1 f26760c;

    @Nullable
    private final Integer d;

    public uc2(int i, boolean z, @Nullable fk1 fk1Var, @Nullable Integer num) {
        this.f26758a = i;
        this.f26759b = z;
        this.f26760c = fk1Var;
        this.d = num;
    }

    @Nullable
    private ek1 b(si1 si1Var, boolean z) {
        fk1 fk1Var = this.f26760c;
        if (fk1Var == null) {
            return null;
        }
        return fk1Var.a(si1Var, z);
    }

    @Nullable
    private ek1 c(si1 si1Var, boolean z) {
        Integer num = this.d;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return d(si1Var, z);
        }
        if (iIntValue == 1) {
            return e(si1Var, z);
        }
        throw new IllegalArgumentException("Invalid ImageTranscoderType");
    }

    @Nullable
    private ek1 d(si1 si1Var, boolean z) {
        return new nd2(this.f26758a, this.f26759b).a(si1Var, z);
    }

    private ek1 e(si1 si1Var, boolean z) {
        return new vl3(this.f26758a).a(si1Var, z);
    }

    @Override // defpackage.fk1
    public ek1 a(si1 si1Var, boolean z) {
        ek1 ek1VarB = b(si1Var, z);
        if (ek1VarB == null) {
            ek1VarB = c(si1Var, z);
        }
        if (ek1VarB == null) {
            ek1VarB = d(si1Var, z);
        }
        return ek1VarB == null ? e(si1Var, z) : ek1VarB;
    }
}
