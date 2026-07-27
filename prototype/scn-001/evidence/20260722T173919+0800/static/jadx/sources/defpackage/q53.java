package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q53 {
    private static final Map d = new EnumMap(BaseModel.class);

    @NonNull
    @VisibleForTesting
    public static final Map e = new EnumMap(BaseModel.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f25456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final BaseModel f25457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ModelType f25458c;

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q53)) {
            return false;
        }
        q53 q53Var = (q53) obj;
        return rl2.a(this.f25456a, q53Var.f25456a) && rl2.a(this.f25457b, q53Var.f25457b) && rl2.a(this.f25458c, q53Var.f25458c);
    }

    public int hashCode() {
        return rl2.b(this.f25456a, this.f25457b, this.f25458c);
    }

    @NonNull
    public String toString() {
        in6 in6VarA = oo6.a("RemoteModel");
        in6VarA.a("modelName", this.f25456a);
        in6VarA.a("baseModel", this.f25457b);
        in6VarA.a("modelType", this.f25458c);
        return in6VarA.toString();
    }
}
