package n0;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f12386b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f12385a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f12387c = new ArrayList();

    public s(View view) {
        this.f12386b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f12386b == sVar.f12386b && this.f12385a.equals(sVar.f12385a);
    }

    public int hashCode() {
        return (this.f12386b.hashCode() * 31) + this.f12385a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f12386b + "\n") + "    values:";
        for (String str2 : this.f12385a.keySet()) {
            str = str + "    " + str2 + ": " + this.f12385a.get(str2) + "\n";
        }
        return str;
    }
}
