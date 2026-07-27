package defpackage;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class wf5 {
    private static volatile wf5 e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f27407a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, ri5> f27408b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, Integer> f27409c = new HashMap<>();
    private List<String> d = new CopyOnWriteArrayList();

    public static wf5 b() {
        if (e == null) {
            synchronized (wf5.class) {
                if (e == null) {
                    e = new wf5();
                }
            }
        }
        return e;
    }

    @WorkerThread
    public static void c(cw cwVar) {
        if (cwVar == null || j.j(cwVar.ae()).j("delete_file_after_install", 0) == 0) {
            return;
        }
        try {
            String str = cwVar.qv() + File.separator + cwVar.tl();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File file = new File(str);
            if (file.isFile() && file.exists()) {
                file.delete();
            }
        } catch (Exception e2) {
            vl.j(e2);
        }
    }

    @WorkerThread
    public static void f(ml5 ml5Var) {
        cw cwVarTl;
        if (ml5Var == null || ml5Var.xt() <= 0 || (cwVarTl = ae.xt(ij5.getContext()).tl(ml5Var.mi())) == null) {
            return;
        }
        c(cwVarTl);
    }

    void a() {
        this.f27407a = System.currentTimeMillis();
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f27408b.remove(str);
    }

    public void e(String str, ri5 ri5Var) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f27408b.put(str, ri5Var);
    }

    public int g(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (this.f27409c == null) {
            this.f27409c = new HashMap<>();
        }
        if (this.f27409c.containsKey(str)) {
            return this.f27409c.get(str).intValue();
        }
        return 0;
    }

    long h() {
        return this.f27407a;
    }
}
