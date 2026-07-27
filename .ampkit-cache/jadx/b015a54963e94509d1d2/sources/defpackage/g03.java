package defpackage;

import android.graphics.Rect;
import android.util.Log;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g03 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21415a = "g03";

    class a implements Comparator<jm3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ jm3 f21416a;

        a(jm3 jm3Var) {
            this.f21416a = jm3Var;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(jm3 jm3Var, jm3 jm3Var2) {
            return Float.compare(g03.this.c(jm3Var2, this.f21416a), g03.this.c(jm3Var, this.f21416a));
        }
    }

    public List<jm3> a(List<jm3> list, jm3 jm3Var) {
        if (jm3Var == null) {
            return list;
        }
        Collections.sort(list, new a(jm3Var));
        return list;
    }

    public jm3 b(List<jm3> list, jm3 jm3Var) {
        List<jm3> listA = a(list, jm3Var);
        String str = f21415a;
        Log.i(str, "Viewfinder size: " + jm3Var);
        Log.i(str, "Preview in order of preference: " + listA);
        return listA.get(0);
    }

    protected abstract float c(jm3 jm3Var, jm3 jm3Var2);

    public abstract Rect d(jm3 jm3Var, jm3 jm3Var2);
}
