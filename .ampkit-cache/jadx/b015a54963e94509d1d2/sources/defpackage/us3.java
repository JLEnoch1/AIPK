package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes3.dex */
public class us3 {
    public static void a(@NonNull Status status, @NonNull ns3<Void> ns3Var) {
        b(status, null, ns3Var);
    }

    public static <ResultT> void b(@NonNull Status status, @Nullable ResultT resultt, @NonNull ns3<ResultT> ns3Var) {
        if (status.F()) {
            ns3Var.setResult(resultt);
        } else {
            ns3Var.b(k9.a(status));
        }
    }

    @NonNull
    @Deprecated
    public static Task1<Void> c(@NonNull Task1<Boolean> task1) {
        return task1.h(new tn5());
    }

    @ResultIgnorabilityUnspecified
    public static <ResultT> boolean d(@NonNull Status status, @Nullable ResultT resultt, @NonNull ns3<ResultT> ns3Var) {
        return status.F() ? ns3Var.d(resultt) : ns3Var.c(k9.a(status));
    }
}
