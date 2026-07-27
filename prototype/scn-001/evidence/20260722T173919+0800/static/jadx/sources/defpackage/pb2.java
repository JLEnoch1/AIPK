package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface pb2<Model, Data> {

    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ct1 f25205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<ct1> f25206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final q70<Data> f25207c;

        public a(@NonNull ct1 ct1Var, @NonNull q70<Data> q70Var) {
            this(ct1Var, Collections.emptyList(), q70Var);
        }

        public a(@NonNull ct1 ct1Var, @NonNull List<ct1> list, @NonNull q70<Data> q70Var) {
            this.f25205a = (ct1) pz2.d(ct1Var);
            this.f25206b = (List) pz2.d(list);
            this.f25207c = (q70) pz2.d(q70Var);
        }
    }

    boolean a(@NonNull Model model);

    @Nullable
    a<Data> b(@NonNull Model model, int i, int i2, @NonNull po2 po2Var);
}
