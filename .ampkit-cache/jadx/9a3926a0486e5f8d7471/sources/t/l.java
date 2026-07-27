package t;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f13587a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f13588b;

    public interface a {
        Intent e();
    }

    private l(Context context) {
        this.f13588b = context;
    }

    public static l d(Context context) {
        return new l(context);
    }

    public l a(Intent intent) {
        this.f13587a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l b(Activity activity) {
        Intent intentE = activity instanceof a ? ((a) activity).e() : null;
        if (intentE == null) {
            intentE = j.a(activity);
        }
        if (intentE != null) {
            ComponentName component = intentE.getComponent();
            if (component == null) {
                component = intentE.resolveActivity(this.f13588b.getPackageManager());
            }
            c(component);
            a(intentE);
        }
        return this;
    }

    public l c(ComponentName componentName) {
        int size = this.f13587a.size();
        try {
            Context context = this.f13588b;
            while (true) {
                Intent intentB = j.b(context, componentName);
                if (intentB == null) {
                    return this;
                }
                this.f13587a.add(size, intentB);
                context = this.f13588b;
                componentName = intentB.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e6) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e6);
        }
    }

    public void e() {
        f(null);
    }

    public void f(Bundle bundle) {
        if (this.f13587a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        ArrayList arrayList = this.f13587a;
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (u.c.h(this.f13588b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f13588b.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f13587a.iterator();
    }
}
