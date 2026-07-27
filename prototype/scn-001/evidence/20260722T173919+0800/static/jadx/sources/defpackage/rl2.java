package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class rl2 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f25945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f25946b;

        /* synthetic */ a(Object obj, mr5 mr5Var) {
            mz2.k(obj);
            this.f25946b = obj;
            this.f25945a = new ArrayList();
        }

        @NonNull
        @CanIgnoreReturnValue
        public a a(@NonNull String str, @Nullable Object obj) {
            mz2.k(str);
            this.f25945a.add(str + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(obj));
            return this;
        }

        @NonNull
        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f25946b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f25945a.size();
            for (int i = 0; i < size; i++) {
                sb.append((String) this.f25945a.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(@NonNull Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @NonNull
    public static a c(@NonNull Object obj) {
        return new a(obj, null);
    }
}
