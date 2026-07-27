package defpackage;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class q03 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray<Priority> f25398a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<Priority, Integer> f25399b;

    static {
        HashMap<Priority, Integer> map = new HashMap<>();
        f25399b = map;
        map.put(Priority.DEFAULT, 0);
        f25399b.put(Priority.VERY_LOW, 1);
        f25399b.put(Priority.HIGHEST, 2);
        for (Priority priority : f25399b.keySet()) {
            f25398a.append(f25399b.get(priority).intValue(), priority);
        }
    }

    public static int a(@NonNull Priority priority) {
        Integer num = f25399b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    @NonNull
    public static Priority b(int i) {
        Priority priority = f25398a.get(i);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
