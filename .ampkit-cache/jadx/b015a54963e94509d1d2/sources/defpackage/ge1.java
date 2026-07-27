package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.pb2;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class ge1 implements pb2<ta1, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final rn2<Integer> f21536b = rn2.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final lb2<ta1, ta1> f21537a;

    public static class a implements qb2<ta1, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final lb2<ta1, ta1> f21538a = new lb2<>(500);

        @Override // defpackage.qb2
        @NonNull
        public pb2<ta1, InputStream> c(wc2 wc2Var) {
            return new ge1(this.f21538a);
        }
    }

    public ge1(@Nullable lb2<ta1, ta1> lb2Var) {
        this.f21537a = lb2Var;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<InputStream> b(@NonNull ta1 ta1Var, int i, int i2, @NonNull po2 po2Var) {
        lb2<ta1, ta1> lb2Var = this.f21537a;
        if (lb2Var != null) {
            ta1 ta1VarA = lb2Var.a(ta1Var, 0, 0);
            if (ta1VarA == null) {
                this.f21537a.b(ta1Var, 0, 0, ta1Var);
            } else {
                ta1Var = ta1VarA;
            }
        }
        return new pb2.a<>(ta1Var, new je1(ta1Var, ((Integer) po2Var.c(f21536b)).intValue()));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ta1 ta1Var) {
        return true;
    }
}
