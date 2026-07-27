package com.efs.sdk.memleaksdk.monitor;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Pair;
import com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult;
import com.efs.sdk.memleaksdk.monitor.internal.aa;
import com.efs.sdk.memleaksdk.monitor.internal.ah;
import com.efs.sdk.memleaksdk.monitor.internal.ak;
import com.efs.sdk.memleaksdk.monitor.internal.al;
import com.efs.sdk.memleaksdk.monitor.internal.ar;
import com.efs.sdk.memleaksdk.monitor.internal.at;
import com.efs.sdk.memleaksdk.monitor.internal.au;
import com.efs.sdk.memleaksdk.monitor.internal.av;
import com.efs.sdk.memleaksdk.monitor.internal.ay;
import com.efs.sdk.memleaksdk.monitor.internal.bc;
import com.efs.sdk.memleaksdk.monitor.internal.bg;
import com.efs.sdk.memleaksdk.monitor.internal.bi;
import com.efs.sdk.memleaksdk.monitor.internal.bk;
import com.efs.sdk.memleaksdk.monitor.internal.bp;
import com.efs.sdk.memleaksdk.monitor.internal.bs;
import com.efs.sdk.memleaksdk.monitor.internal.e;
import com.efs.sdk.memleaksdk.monitor.internal.g;
import com.efs.sdk.memleaksdk.monitor.internal.z;
import io.flutter.embedding.android.KeyboardMap;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class UMonitorService extends IntentService {
    private static final String ACTIVITY_CLASS_NAME = "android.app.Activity";
    private static final String ANDROIDX_FRAGMENT_CLASS_NAME = "androidx.fragment.app.Fragment";
    private static final String CURRENT_PAGE = "CURRENT_PAGE";
    private static final String DESTROYED_FIELD_NAME = "mDestroyed";
    private static final String FD = "FD";
    private static final String FINISHED_FIELD_NAME = "mFinished";
    private static final String FRAGMENT_MANAGER_FIELD_NAME = "mFragmentManager";
    private static final String FRAGMENT_MCALLED_FIELD_NAME = "mCalled";
    public static final String HPROF_FILE = "HPROF_FILE";
    public static final String JSON_FILE = "JSON_FILE";
    private static final String MANUFACTURE = "MANUFACTURE";
    private static final String MODEL = "MODEL";
    private static final String NATIVE_FRAGMENT_CLASS_NAME = "android.app.Fragment";
    private static final String REASON = "REASON";
    public static final String RESULT_RECEIVER = "RESULT_RECEIVER";
    public static final String ROOT_PATH = "ROOT_PATH";
    private static final String SDK = "SDK";
    private static final String SUPPORT_FRAGMENT_CLASS_NAME = "androidx.fragment.app.Fragment";
    private static final String TAG = "UMonitor.Service";
    private static final String THREAD = "THREAD";
    private static final String TIME = "TIME";
    private static final String USAGE_TIME = "USAGE_TIME";
    private au mHeapGraph;
    private final aa mLeakModel;
    private final Map<Long, String> mLeakReasonTable;
    private final Set<Long> mLeakingObjectIds;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8345b;

        private a() {
        }

        /* synthetic */ a(byte b2) {
            this();
        }
    }

    public UMonitorService() {
        super("UMonitorService");
        this.mLeakModel = new aa();
        this.mLeakingObjectIds = new HashSet();
        this.mLeakReasonTable = new HashMap();
    }

    private void buildIndex(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g.b(TAG, "start analyze");
        HashSet hashSet = new HashSet();
        hashSet.add(bc.ROOT_JNI_GLOBAL);
        hashSet.add(bc.ROOT_JNI_LOCAL);
        hashSet.add(bc.ROOT_NATIVE_STACK);
        hashSet.add(bc.ROOT_STICKY_CLASS);
        hashSet.add(bc.ROOT_THREAD_BLOCK);
        hashSet.add(bc.ROOT_THREAD_OBJECT);
        this.mHeapGraph = ay.f8538a.a(new File(str), (bs) null, hashSet);
    }

    private void buildJson(Intent intent) throws Throwable {
        if (intent == null) {
            return;
        }
        final aa.c cVar = new aa.c();
        this.mLeakModel.f8348a = cVar;
        cVar.f8358a = intent.getStringExtra(THREAD);
        cVar.f8359b = intent.getStringExtra(FD);
        cVar.e = intent.getStringExtra("SDK");
        cVar.f = intent.getStringExtra(MANUFACTURE);
        cVar.g = intent.getStringExtra(MODEL);
        cVar.j = intent.getStringExtra(USAGE_TIME);
        cVar.i = intent.getStringExtra(CURRENT_PAGE);
        cVar.k = intent.getStringExtra("TIME");
        cVar.l = intent.getStringExtra(REASON);
        File fileA = e.a(e.e());
        e.a(fileA, new e.a() { // from class: com.efs.sdk.memleaksdk.monitor.UMonitorService.1
            @Override // com.efs.sdk.memleaksdk.monitor.internal.e.a
            public boolean a(String str) {
                cVar.d.add(str);
                return true;
            }
        });
        fileA.delete();
        File fileA2 = e.a(e.d());
        e.a(fileA2, new e.a() { // from class: com.efs.sdk.memleaksdk.monitor.UMonitorService.2
            @Override // com.efs.sdk.memleaksdk.monitor.internal.e.a
            public boolean a(String str) {
                cVar.f8360c.add(str);
                return true;
            }
        });
        fileA2.delete();
    }

    private void fillJsonFile(String str) throws Throwable {
        try {
            e.a(new File(str), this.mLeakModel.b().toString());
        } catch (Exception e) {
            g.b(TAG, "json write failed", e);
        }
    }

    private void filterLeakingObjects() {
        long j;
        Iterator<av.c> it;
        at atVarB;
        at atVarB2;
        Boolean boolA;
        at atVarB3;
        long jA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        g.b(TAG, "filterLeakingObjects " + Thread.currentThread());
        au auVar = this.mHeapGraph;
        if (auVar == null) {
            return;
        }
        av.b bVarA = auVar.a(ACTIVITY_CLASS_NAME);
        av.b bVarA2 = this.mHeapGraph.a("androidx.fragment.app.Fragment");
        if (bVarA2 == null && (bVarA2 = this.mHeapGraph.a(NATIVE_FRAGMENT_CLASS_NAME)) == null) {
            bVarA2 = this.mHeapGraph.a("androidx.fragment.app.Fragment");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<av.c> it2 = this.mHeapGraph.e().iterator();
        while (it2.hasNext()) {
            av.c next = it2.next();
            if (!next.f()) {
                long j2 = next.f8524c.f8715a;
                Pair pairCreate = (Pair) linkedHashMap.get(Long.valueOf(j2));
                if (pairCreate == null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<av.b> it3 = next.i().k().iterator();
                    while (it3.hasNext()) {
                        arrayList.add(it3.next());
                    }
                    if (arrayList.size() >= 2) {
                        jA = ((av.b) arrayList.get(arrayList.size() - 2)).a();
                        it = it2;
                    } else {
                        it = it2;
                        jA = 0;
                    }
                    j = jCurrentTimeMillis;
                    pairCreate = Pair.create(Long.valueOf(jA), Long.valueOf(arrayList.size() >= 5 ? ((av.b) arrayList.get(arrayList.size() - 5)).a() : 0L));
                    linkedHashMap.put(Long.valueOf(j2), pairCreate);
                } else {
                    j = jCurrentTimeMillis;
                    it = it2;
                }
                if (bVarA != null && bVarA.a() == ((Long) pairCreate.second).longValue()) {
                    at atVarB4 = next.b(ACTIVITY_CLASS_NAME, DESTROYED_FIELD_NAME);
                    if (atVarB4 != null && (atVarB3 = next.b(ACTIVITY_CLASS_NAME, FINISHED_FIELD_NAME)) != null) {
                        Boolean boolA2 = atVarB4.f8516c.a();
                        Boolean boolA3 = atVarB3.f8516c.a();
                        Boolean bool = Boolean.TRUE;
                        if (boolA2 == bool || boolA3 == bool) {
                            updateClassObjectCounterMap(linkedHashMap2, j2, true);
                            g.b(TAG, "activity name : " + next.h() + " mDestroyed:" + boolA2 + " mFinished:" + boolA3 + " objectId:" + (next.a() & KeyboardMap.kValueMask));
                            this.mLeakingObjectIds.add(Long.valueOf(next.a()));
                            this.mLeakReasonTable.put(Long.valueOf(next.a()), "Activity Leak");
                            StringBuilder sb = new StringBuilder();
                            sb.append(next.h());
                            sb.append(" objectId:");
                            sb.append(next.a());
                            g.b(TAG, sb.toString());
                        }
                    }
                } else if (bVarA2 != null && bVarA2.a() == ((Long) pairCreate.first).longValue() && (atVarB = next.b(bVarA2.f(), FRAGMENT_MANAGER_FIELD_NAME)) != null && atVarB.f8516c.f() != null && (atVarB2 = next.b(bVarA2.f(), FRAGMENT_MCALLED_FIELD_NAME)) != null && (boolA = atVarB2.f8516c.a()) != null) {
                    updateClassObjectCounterMap(linkedHashMap2, j2, boolA.booleanValue());
                    g.b(TAG, "fragment name:" + next.h() + " isLeak:" + boolA);
                    if (boolA.booleanValue()) {
                        this.mLeakingObjectIds.add(Long.valueOf(next.a()));
                        this.mLeakReasonTable.put(Long.valueOf(next.a()), "Fragment Leak");
                        g.b(TAG, next.h() + " objectId:" + next.a());
                    }
                }
                it2 = it;
                jCurrentTimeMillis = j;
            }
        }
        long j3 = jCurrentTimeMillis;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            aa.a aVar = new aa.a();
            av.b bVarD = this.mHeapGraph.a(((Long) entry.getKey()).longValue()).d();
            if (bVarD != null) {
                aVar.f8351a = bVarD.f();
            }
            aVar.f8352b = ((a) entry.getValue()).f8344a + "";
            this.mLeakModel.f8350c.add(aVar);
            g.b(TAG, String.format(Locale.US, "class: %s, leak count:%s", aVar.f8351a, aVar.f8352b));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        aa.c cVar = this.mLeakModel.f8348a;
        if (cVar != null) {
            cVar.o = ((jCurrentTimeMillis2 - j3) / 1000.0f) + "";
        }
        g.b(TAG, "filter leaking objects cost: " + ((jCurrentTimeMillis2 - j3) / 1000.0f) + "s");
    }

    private void findPathsToGcRoot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ar.c cVarA = new ar(new bp() { // from class: com.efs.sdk.memleaksdk.monitor.UMonitorService.3
            @Override // com.efs.sdk.memleaksdk.monitor.internal.bp
            public void a(bp.b bVar) {
                g.b(UMonitorService.TAG, "heap analysis start: " + bVar.name());
            }
        }).a(new ar.a(this.mHeapGraph, ak.b(), true, new ArrayList()), this.mLeakingObjectIds);
        g.b(TAG, "size: " + cVarA.f8496a.size());
        for (al alVar : cVarA.f8496a) {
            g.b(TAG, alVar.b() + ", signature:" + alVar.a() + ", trace size:" + alVar.c().size());
            List<bg> listC = alVar.c();
            if (!listC.isEmpty()) {
                bg bgVar = listC.get(0);
                String str = bgVar.f8604a.j;
                bi biVar = bgVar.f8606c;
                Set<String> set = biVar.f8615c;
                bgVar.f8606c.a(String.valueOf(this.mLeakReasonTable.get(Long.valueOf(biVar.f8613a))));
                g.b(TAG, str + ", class:" + bgVar.f8606c.f8614b + ", type:" + bgVar.f8606c.b() + ", labels:" + set + ", reason:" + bgVar.f8606c.e + ", objId:" + (bgVar.f8606c.f8613a & KeyboardMap.kValueMask));
                aa.b bVar = new aa.b();
                bVar.f8356c = str;
                bi biVar2 = bgVar.f8606c;
                bVar.d = biVar2.f8614b;
                bVar.f8355b = biVar2.e;
                bVar.e = alVar.a();
                StringBuilder sb = new StringBuilder();
                sb.append("signature origin: \n");
                sb.append(alVar.c().get(0).toString());
                g.b(TAG, sb.toString());
                bVar.f8354a = Integer.valueOf(alVar.c().size());
                this.mLeakModel.f8349b.add(bVar);
                for (bk bkVar : bgVar.f8605b) {
                    String str2 = bkVar.f8624a.f8614b;
                    String strB = bkVar.b();
                    aa.b.a aVar = new aa.b.a();
                    if (strB.startsWith("[")) {
                        aVar.f8357a = "array " + str2 + ".[" + bkVar.f8624a.g + "]";
                    } else {
                        aVar.f8357a = str2 + "." + strB;
                    }
                    g.a(TAG, "\t" + aVar.f8357a);
                    bVar.g.add(aVar);
                }
                aa.b.a aVar2 = new aa.b.a();
                aVar2.f8357a = bgVar.f8606c.f8614b;
                bVar.f = bgVar.f8606c.f + "";
                bVar.g.add(aVar2);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        aa.c cVar = this.mLeakModel.f8348a;
        if (cVar != null) {
            cVar.p = ((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0f) + "";
        }
        g.b(TAG, "find paths to GcRoot cost: " + ((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0f) + "s");
    }

    public static void startAnalysisService(Context context, String str, String str2, z zVar, UMonitorHeapResult.a aVar) {
        try {
            g.b(TAG, "startService");
            UMonitorHeapResult uMonitorHeapResult = new UMonitorHeapResult();
            uMonitorHeapResult.a(aVar);
            Intent intent = new Intent(context, (Class<?>) UMonitorService.class);
            intent.putExtra(HPROF_FILE, str);
            intent.putExtra(JSON_FILE, str2);
            intent.putExtra(ROOT_PATH, e.a().getPath());
            intent.putExtra(RESULT_RECEIVER, uMonitorHeapResult);
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles();
            intent.putExtra(FD, String.valueOf(fileArrListFiles != null ? fileArrListFiles.length : 0));
            intent.putExtra(THREAD, String.valueOf(ah.e.f8377a));
            intent.putExtra(MANUFACTURE, Build.MANUFACTURER);
            intent.putExtra("SDK", String.valueOf(Build.VERSION.SDK_INT));
            intent.putExtra(MODEL, Build.MODEL);
            intent.putExtra("TIME", new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(new Date()));
            String str3 = zVar.f8840a;
            if (str3 != null) {
                intent.putExtra(REASON, str3);
            }
            String str4 = zVar.f8842c;
            if (str4 != null) {
                intent.putExtra(CURRENT_PAGE, str4);
            }
            String str5 = zVar.f8841b;
            if (str5 != null) {
                intent.putExtra(USAGE_TIME, str5);
            }
            context.startService(intent);
        } catch (Throwable th) {
            g.b(TAG, "startAnalysisService", th);
        }
    }

    private a updateClassObjectCounterMap(Map<Long, a> map, long j, boolean z) {
        a aVar = map.get(Long.valueOf(j));
        if (aVar == null) {
            aVar = new a((byte) 0);
            map.put(Long.valueOf(j), aVar);
        }
        aVar.f8344a++;
        if (z) {
            aVar.f8345b++;
        }
        return aVar;
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        ResultReceiver resultReceiver = (ResultReceiver) intent.getParcelableExtra(RESULT_RECEIVER);
        try {
            String stringExtra = intent.getStringExtra(HPROF_FILE);
            String stringExtra2 = intent.getStringExtra(JSON_FILE);
            e.a(getApplicationContext(), intent.getStringExtra(ROOT_PATH));
            buildIndex(stringExtra);
            buildJson(intent);
            filterLeakingObjects();
            findPathsToGcRoot();
            if (this.mLeakModel.a()) {
                fillJsonFile(stringExtra2);
                if (resultReceiver != null) {
                    resultReceiver.send(1001, null);
                }
            } else {
                g.b(TAG, "not found leak");
                if (resultReceiver != null) {
                    resultReceiver.send(1003, null);
                }
            }
        } catch (Throwable th) {
            g.b(TAG, "onHandleIntent", th);
            if (resultReceiver != null) {
                try {
                    resultReceiver.send(1002, null);
                } catch (Throwable th2) {
                    g.b(TAG, "send result failed", th2);
                }
            }
        }
        System.exit(0);
    }
}
