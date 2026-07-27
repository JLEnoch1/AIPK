package defpackage;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.cw;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a65 {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Collection f1184a;

        a(Collection collection) {
            this.f1184a = collection;
        }

        @Override // java.lang.Runnable
        public void run() {
            SharedPreferences.Editor editorEdit = a65.this.a().edit();
            for (ml5 ml5Var : this.f1184a) {
                if (ml5Var != null && ml5Var.xt() != 0) {
                    editorEdit.putString(String.valueOf(ml5Var.xt()), ml5Var.z0().toString());
                }
            }
            editorEdit.apply();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f1186a;

        b(List list) {
            this.f1186a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            SharedPreferences.Editor editorEdit = a65.this.a().edit();
            Iterator it = this.f1186a.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
            editorEdit.apply();
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a65 f1188a = new a65(null);
    }

    private a65() {
    }

    /* synthetic */ a65(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SharedPreferences a() {
        return cw.j(ij5.getContext(), "sp_ad_download_event", 0);
    }

    public static a65 c() {
        return c.f1188a;
    }

    public synchronized void d(Collection<ml5> collection) {
        if (collection != null) {
            if (!collection.isEmpty()) {
                mc5.c().f(new a(collection), true);
            }
        }
    }

    public void e(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mc5.c().f(new b(list), true);
    }

    public void f(ml5 ml5Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ml5Var);
        d(arrayList);
    }

    @NonNull
    ConcurrentHashMap<Long, ml5> g() {
        ConcurrentHashMap<Long, ml5> concurrentHashMap = new ConcurrentHashMap<>();
        Map<String, ?> all = a().getAll();
        if (all == null) {
            return concurrentHashMap;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() != null) {
                try {
                    long jLongValue = Long.valueOf(entry.getKey()).longValue();
                    ml5 ml5VarV0 = ml5.V0(new JSONObject(String.valueOf(entry.getValue())));
                    if (jLongValue > 0 && ml5VarV0 != null) {
                        concurrentHashMap.put(Long.valueOf(jLongValue), ml5VarV0);
                    }
                } catch (Exception e) {
                    vl.j(e);
                }
            }
        }
        return concurrentHashMap;
    }
}
