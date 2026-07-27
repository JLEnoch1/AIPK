package com.umeng.analytics.pro;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.ch;
import com.umeng.analytics.pro.ck;
import com.umeng.analytics.pro.cv;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cl implements ck.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18356a = "newver";
    private static final String j = ".um_ncc_init_beacon_987654321";
    private static final String k = ".um_ncc_local_config";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f18358b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<String, ArrayList<cm>> f18357c = new HashMap();
    private static int d = 0;
    private static ArrayList<ArrayList<cm>> e = new ArrayList<>();
    private static volatile int f = -1;
    private static volatile boolean g = false;
    private static volatile boolean h = false;
    private static final Object i = new Object();
    private static volatile JSONObject l = null;
    private static final Object m = new Object();

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f18366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f18367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f18368c;

        public a(String str, int i, int i2) {
            this.f18366a = str;
            this.f18367b = i;
            this.f18368c = i2;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final cl f18369a = new cl();

        private b() {
        }
    }

    public static cl a() {
        return b.f18369a;
    }

    private void c(Context context) {
        try {
            if (new File(context.getFilesDir(), j).exists()) {
                f = 0;
                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Beacon file exists, work mode set to init dispatch");
            } else {
                f = 1;
                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Beacon file not exists, work mode set to foreground dispatch (default)");
            }
        } catch (Throwable th) {
            f = 1;
            UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: Error checking beacon file, work mode set to foreground dispatch (default): " + th.getMessage());
        }
    }

    private void d(Context context) {
        try {
            File file = new File(context.getFilesDir(), j);
            if (file.exists()) {
                return;
            }
            file.createNewFile();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Beacon file created");
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: Error creating beacon file: " + th.getMessage());
        }
    }

    private void e(Context context) {
        try {
            File file = new File(context.getFilesDir(), j);
            if (file.exists()) {
                file.delete();
                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Beacon file deleted");
            }
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: Error deleting beacon file: " + th.getMessage());
        }
    }

    private void f(Context context) {
        ImprintHandler.getImprintService(context).registImprintCallback(f18356a, new UMImprintChangeCallback() { // from class: com.umeng.analytics.pro.cl.4
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                ck.a(UMGlobalContext.getAppContext(), 107, cl.a(), str2);
            }
        });
    }

    public void b() {
        g = true;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: App switched to foreground");
        if (f != 1) {
            if (f == -1) {
                f = 1;
                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Work mode set to foreground dispatch");
                return;
            }
            return;
        }
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext == null) {
            synchronized (i) {
                h = false;
            }
            return;
        }
        synchronized (m) {
            if (l == null) {
                synchronized (i) {
                    h = false;
                }
            }
            synchronized (i) {
                if (h) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Foreground processing is already in progress, ignore new foreground event");
                } else {
                    h = true;
                    ck.a(appContext, 203, a(), l);
                }
            }
        }
    }

    public void a(final Context context) {
        c(context);
        ci.a(new ce() { // from class: com.umeng.analytics.pro.cl.1
            @Override // com.umeng.analytics.pro.ce
            public void a(JSONObject jSONObject) {
                if (jSONObject == null) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: onConfigReady: empty config!");
                    return;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: onConfigReady:" + jSONObject);
                ck.a(context, 201, cl.a(), jSONObject, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
            }
        });
        if (f == 1) {
            ci.a(new ch.a() { // from class: com.umeng.analytics.pro.cl.2
                @Override // com.umeng.analytics.pro.ch.a
                public void a() {
                    cl.this.b();
                }

                @Override // com.umeng.analytics.pro.ch.a
                public void b() {
                    cl.this.c();
                }
            });
        }
    }

    private boolean a(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("code")) {
            return false;
        }
        try {
            if (200 == Integer.valueOf(jSONObject.optInt("code")).intValue() && jSONObject.has("status")) {
                return jSONObject.has("data");
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private JSONObject d() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ax.b(UMUtils.genUmc(), byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ax.a(byteArray, UMUtils.genSin());
            String str = new String(byteArray);
            byteArrayOutputStream.reset();
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void c() {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: App switched to background");
    }

    private synchronized void a(Context context, JSONObject jSONObject, String str) {
        try {
            if (context == null) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: saveConfigFile: context is null!");
                return;
            }
            if (jSONObject == null) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: saveConfigFile: config is null!");
                return;
            }
            if (TextUtils.isEmpty(str)) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: saveConfigFile: version is empty!");
                return;
            }
            long j2 = Long.parseLong(str);
            byte[] bArrA = ax.a(jSONObject.toString().getBytes(), UMConfigure.sAppkey.getBytes());
            if (bArrA != null && bArrA.length > 1) {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir(), k));
                try {
                    fileOutputStream.write(bArrA);
                    fileOutputStream.flush();
                    as.a(fileOutputStream);
                    a(context, j2);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: saveConfigFile success.");
                } catch (Throwable th) {
                    as.a(fileOutputStream);
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    synchronized JSONObject b(Context context) {
        FileInputStream fileInputStreamOpenFileInput;
        JSONObject jSONObject = null;
        try {
            if (!new File(context.getFilesDir(), k).exists()) {
                return null;
            }
            try {
                fileInputStreamOpenFileInput = context.openFileInput(k);
            } catch (Throwable unused) {
                fileInputStreamOpenFileInput = null;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(new String(ax.a(HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput), UMConfigure.sAppkey.getBytes())));
                try {
                    as.a(fileInputStreamOpenFileInput);
                } catch (Throwable unused2) {
                }
                jSONObject = jSONObject2;
            } catch (Throwable unused3) {
                as.a(fileInputStreamOpenFileInput);
            }
        } catch (Throwable unused4) {
        }
        return jSONObject;
    }

    private cm a(cv cvVar, cv.b bVar) {
        int i2;
        long j2;
        if (bVar == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new co(bVar.d()));
            if (bVar.a() != null && !bVar.a().isEmpty()) {
                arrayList.add(new cu(new HashSet(bVar.a())));
            }
            if (bVar.c() != null && !bVar.c().isEmpty()) {
                arrayList.add(new cp(new HashSet(bVar.c())));
            }
            if (bVar.e() != null && bVar.f() != null) {
                arrayList.add(new ct(bVar.e(), bVar.f()));
            }
            String strA = cvVar.e().a();
            if (!TextUtils.isEmpty(strA)) {
                try {
                    i2 = Integer.parseInt(strA);
                } catch (NumberFormatException unused) {
                    i2 = 0;
                }
                arrayList.add(new cr(i2));
            }
            if (bVar.g() != null) {
                try {
                    j2 = Long.parseLong(bVar.g());
                } catch (NumberFormatException unused2) {
                    j2 = 0;
                }
                arrayList.add(new cq(bVar.h(), j2));
            }
            return new cm(bVar.h(), arrayList);
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: buildAction error: " + th.getMessage());
            return null;
        }
    }

    private void b(String str) {
        long j2;
        List<cv.b> listE = null;
        try {
        } catch (Exception unused) {
        }
        synchronized (m) {
            cv cvVarA = cv.a(l);
            if (!a(cvVarA)) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: updateActionExecTime: parse ConfigData error. abort update.");
                return;
            }
            listE = cvVarA.e().e();
            if (listE != null) {
                for (cv.b bVar : listE) {
                    if (str.equals(bVar.h())) {
                        if (bVar.g() != null) {
                            try {
                                j2 = Long.parseLong(bVar.g());
                            } catch (NumberFormatException unused2) {
                                j2 = 0;
                            }
                            new cq(str, j2).d();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    private void a(Context context, long j2) {
        if (j2 > 0) {
            try {
                SharedPreferences sharedPreferencesA = cx.a(context);
                if (sharedPreferencesA != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                    editorEdit.putLong("config_ts", j2);
                    editorEdit.apply();
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: updateVersion : ts = " + j2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void a(cv.a aVar, ArrayList<cm> arrayList) {
        int i2;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i3 = 20;
            if (aVar != null) {
                try {
                    String strB = aVar.b();
                    String strC = aVar.c();
                    try {
                        i2 = Integer.parseInt(strB);
                        try {
                            i3 = Integer.parseInt(strC);
                        } catch (NumberFormatException unused) {
                        }
                    } catch (NumberFormatException unused2) {
                        i2 = 1;
                    }
                } catch (Throwable th) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: processActions error: " + th.getMessage());
                    if (f == 1) {
                        synchronized (i) {
                            h = false;
                            return;
                        }
                    }
                    return;
                }
            } else {
                i2 = 1;
            }
            int size = arrayList.size();
            int iCeil = (int) Math.ceil(((double) size) / ((double) i2));
            if (iCeil > 0) {
                int iMin = Math.min(i2 + 0, size);
                ArrayList<cm> arrayList2 = new ArrayList<>();
                for (int i4 = 0; i4 < iMin; i4++) {
                    arrayList2.add(arrayList.get(i4));
                }
                if (f == 1) {
                    d = 0;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("batch_");
                int i5 = d + 1;
                d = i5;
                sb.append(i5);
                String string = sb.toString();
                f18357c.put(string, arrayList2);
                a(arrayList, i2, iCeil);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("batchId", string);
                jSONObject.put("appsPerBatch", i2);
                jSONObject.put(cj.l, i3);
                jSONObject.put("processedCount", 0);
                jSONObject.put("currentBatchIndex", 0);
                jSONObject.put("totalBatches", iCeil);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("batchParams", jSONObject);
                jSONObject2.put("currentIndex", 0);
                ck.a(UMGlobalContext.getAppContext(), 204, a(), jSONObject2);
                return;
            }
            if (f == 1) {
                synchronized (i) {
                    h = false;
                }
                return;
            }
            return;
        }
        if (f == 1) {
            synchronized (i) {
                h = false;
            }
        }
    }

    private void a(ArrayList<cm> arrayList, int i2, int i3) {
        e.clear();
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * i2;
            int iMin = Math.min(i5 + i2, arrayList.size());
            ArrayList<cm> arrayList2 = new ArrayList<>();
            while (i5 < iMin) {
                arrayList2.add(arrayList.get(i5));
                i5++;
            }
            e.add(arrayList2);
        }
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: checkFetchCondition: online version = " + str);
        try {
            long j2 = Long.parseLong(str);
            if (!TextUtils.isEmpty(this.f18358b) && this.f18358b.equalsIgnoreCase(str)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: local cache version == online version, ignore.");
                return;
            }
            SharedPreferences sharedPreferencesA = cx.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                long j3 = sharedPreferencesA.getLong("config_ts", 0L);
                if (j3 != j2) {
                    this.f18358b = str;
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: local version != online version, send FETCH_NEW_CONFIG msg. local version = " + j3);
                    ck.a(UMGlobalContext.getAppContext(), 101, a(), str, PushUIConfig.dismissTime);
                    return;
                }
                this.f18358b = str;
                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: local version == online version, ignore.");
            }
        } catch (Throwable unused) {
        }
    }

    private JSONObject a(String str, int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("id", "$$_umc_ev1");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("tt", str);
            jSONObject.put(com.umeng.ccg.a.G, i2);
            jSONObject.put("result", i3);
            JSONObject jSONObjectA = ao.a(UMGlobalContext.getAppContext(), new JSONArray("[\"uapp\"]"), "uapp");
            jSONObjectA.put("wkMode", f);
            JSONObject jSONObjectA2 = ao.a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectA2 != null) {
                return ao.a(jSONObjectA, jSONObjectA2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    JSONObject a(String str, String str2, String str3, long j2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", "$$_umc_ev2");
            jSONObject.put("ts", j2);
            jSONObject.put("tt", str);
            jSONObject.put(AgooConstants.MESSAGE_FLAG, str2);
            jSONObject.put("ss", str3);
            if (z) {
                jSONObject.put("cd", 1);
            } else {
                jSONObject.put("cd", 0);
            }
            JSONObject jSONObjectA = ao.a(UMGlobalContext.getAppContext(), new JSONArray(), "");
            JSONObject jSONObjectA2 = ao.a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectA == null || jSONObjectA2 == null) {
                return null;
            }
            return ao.a(jSONObjectA, jSONObjectA2);
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    private void a(Context context, String str, JSONObject jSONObject) {
        JSONObject jSONObjectA;
        Object objA;
        try {
            final String strOptString = jSONObject.has("actionName") ? jSONObject.optString("actionName") : "";
            if (TextUtils.isEmpty(strOptString)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>[ncc]: target is empty, ignore umc_cfg process");
                return;
            }
            final int iOptInt = jSONObject.has(com.umeng.ccg.a.G) ? jSONObject.optInt(com.umeng.ccg.a.G) : 0;
            if (iOptInt == 0) {
                JSONObject jSONObjectD = d();
                if (jSONObjectD == null || (objA = aw.a(jSONObjectD.optString(bt.aD), jSONObjectD.optString("s"), new Class[]{String.class}, context, new Object[]{jSONObjectD.optString(bt.at)})) == null || Build.VERSION.SDK_INT < 23) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("ss", Base64.encodeToString(ax.a(DeviceConfig.getPackageName(context).getBytes(), UMUtils.genSin()), 0).trim());
                aw.a(jSONObjectD.optString("m"), jSONObjectD.optString("x"), new Class[]{String.class, String.class, String[].class, Bundle.class, Activity.class, aw.a(jSONObjectD.optString("z")), Handler.class}, objA, new Object[]{strOptString, "u20@24m_PS_DK_ANA", null, bundle, null, new AccountManagerCallback<Bundle>() { // from class: com.umeng.analytics.pro.cl.3
                    @Override // android.accounts.AccountManagerCallback
                    public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
                        int i2 = 1;
                        try {
                            accountManagerFuture.getResult();
                            i2 = 0;
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [ncc]: umc_cfg p s!");
                        } catch (Throwable unused) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [ncc]: umc_cfg p f!");
                        }
                        ck.a(UMGlobalContext.getAppContext(), 305, cl.a(), cl.this.new a(strOptString, iOptInt, i2));
                    }
                }, null});
                return;
            }
            if (Build.VERSION.SDK_INT < 23 || (jSONObjectA = a(strOptString, iOptInt, 0)) == null) {
                return;
            }
            av.a(new aq(aq.f18235b, jSONObjectA), 0L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
        }
    }

    private boolean a(cv cvVar) {
        if (cvVar.a() == 200 && cvVar.e() != null) {
            if (TextUtils.isEmpty(cvVar.c())) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: invalid config version.");
                return false;
            }
            cv.a aVarE = cvVar.e();
            if (aVarE == null) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: config data is null.");
                return false;
            }
            List<cv.b> listE = aVarE.e();
            if (listE != null && !listE.isEmpty()) {
                return true;
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: targets is empty");
            return false;
        }
        UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: invalid config file.");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v16, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    @Override // com.umeng.analytics.pro.ck.a
    public void a(Object obj, int i2) {
        String str;
        Integer numValueOf;
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        Context appContext;
        JSONObject jSONObject = 0;
        jSONObject = 0;
        try {
            if (i2 != 305) {
                JSONObject jSONObjectB = null;
                switch (i2) {
                    case 101:
                        if (obj == null || !(obj instanceof String)) {
                            return;
                        }
                        JSONObject jSONObjectB2 = ao.b(UMGlobalContext.getAppContext(), (String) obj);
                        if (jSONObjectB2 != null) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc] send request. body: " + jSONObjectB2);
                            av.a(new cw(cw.f18389a, jSONObjectB2), 0L, TimeUnit.SECONDS);
                            return;
                        }
                        return;
                    case 102:
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv FETCH_RESPONSE msg.");
                        if (obj != null && (obj instanceof JSONObject)) {
                            JSONObject jSONObjectOptJSONObject2 = ((JSONObject) obj).optJSONObject("config");
                            if (a(jSONObjectOptJSONObject2)) {
                                ck.a(UMGlobalContext.getAppContext(), 103, a(), jSONObjectOptJSONObject2);
                                return;
                            } else {
                                ck.a(UMGlobalContext.getAppContext(), 104, a(), null);
                                return;
                            }
                        }
                        ck.a(UMGlobalContext.getAppContext(), 104, a(), null);
                        return;
                    case 103:
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv FETCH_SUCCESS msg.");
                        Context appContext2 = UMGlobalContext.getAppContext();
                        if (obj == null || !(obj instanceof JSONObject)) {
                            return;
                        }
                        JSONObject jSONObject2 = (JSONObject) obj;
                        String strOptString = jSONObject2.optString("version");
                        if (!TextUtils.isEmpty(strOptString)) {
                            a(appContext2, jSONObject2, strOptString);
                            return;
                        } else {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: version field missing.");
                            return;
                        }
                    case 104:
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv FETCH_FAILED msg.");
                        return;
                    case 105:
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv LOAD_CONFIG msg.");
                        Integer num = 0;
                        try {
                            try {
                                jSONObjectB = b(UMGlobalContext.getAppContext());
                                if (jSONObjectB != null && a(jSONObjectB)) {
                                    numValueOf = Integer.valueOf(num.intValue() | 1);
                                } else {
                                    numValueOf = Integer.valueOf(num.intValue() | 0);
                                }
                                jSONObject = new JSONObject();
                                jSONObject.put("result", numValueOf);
                            } catch (Throwable unused) {
                                jSONObject = new JSONObject();
                                jSONObject.put("result", num);
                                if (0 != 0) {
                                    str = "config";
                                    jSONObject = jSONObject;
                                }
                            }
                            if (jSONObjectB != null) {
                                str = "config";
                                jSONObject = jSONObject;
                                jSONObject.put(str, jSONObjectB);
                            }
                            break;
                        } catch (Throwable unused2) {
                        }
                        ck.a(UMGlobalContext.getAppContext(), 106, a(), jSONObject);
                        return;
                    case 106:
                        if (obj == null || !(obj instanceof JSONObject)) {
                            return;
                        }
                        JSONObject jSONObject3 = (JSONObject) obj;
                        if (jSONObject3.has("result") && (jSONObject3.optInt("result") & 1) != 0) {
                            if (!jSONObject3.has("config") || (jSONObjectOptJSONObject = jSONObject3.optJSONObject("config")) == null) {
                                z = false;
                            } else {
                                ci.b(jSONObjectOptJSONObject);
                                z = true;
                            }
                            if (!z) {
                                ci.b((JSONObject) null);
                            }
                        }
                        f(UMGlobalContext.getAppContext());
                        String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f18356a, "");
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: manual check imprint newver value: " + strImprintProperty);
                        a(strImprintProperty);
                        return;
                    case 107:
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv IMPRINT_NEWVER_CHANGED msg.");
                        if (obj != null) {
                            try {
                                if (obj instanceof String) {
                                    String str2 = (String) obj;
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: newver value changed newver : " + str2);
                                    a(str2);
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                UMRTLog.e(UMRTLog.RTLOG_TAG, "[imprint] process error " + th.getMessage());
                                return;
                            }
                        }
                        return;
                    default:
                        switch (i2) {
                            case 201:
                                try {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv PARSE_CONFIG msg.");
                                    if (obj == null || !(obj instanceof JSONObject)) {
                                        return;
                                    }
                                    JSONObject jSONObject4 = (JSONObject) obj;
                                    if ((jSONObject4.has("status") ? jSONObject4.optInt("status") : 1) == 1) {
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: status is 1, don't dispatch.");
                                        return;
                                    }
                                    if (jSONObject4.has("data")) {
                                        JSONObject jSONObjectOptJSONObject3 = jSONObject4.optJSONObject("data");
                                        if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject3.length() > 0) {
                                            if (jSONObjectOptJSONObject3.has(cj.j)) {
                                                try {
                                                    if (Integer.parseInt(jSONObjectOptJSONObject3.optString(cj.j, "1")) == 0) {
                                                        Context appContext3 = UMGlobalContext.getAppContext();
                                                        if (appContext3 != null) {
                                                            d(appContext3);
                                                        }
                                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Init dispatch mode, beacon file will be created");
                                                    } else {
                                                        Context appContext4 = UMGlobalContext.getAppContext();
                                                        if (appContext4 != null) {
                                                            e(appContext4);
                                                        }
                                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Foreground dispatch mode, beacon file will be deleted");
                                                    }
                                                } catch (NumberFormatException unused3) {
                                                    Context appContext5 = UMGlobalContext.getAppContext();
                                                    if (appContext5 != null) {
                                                        e(appContext5);
                                                    }
                                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Foreground dispatch mode (default), beacon file will be deleted");
                                                }
                                            } else {
                                                Context appContext6 = UMGlobalContext.getAppContext();
                                                if (appContext6 != null) {
                                                    e(appContext6);
                                                }
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Foreground dispatch mode (default), beacon file will be deleted");
                                            }
                                            synchronized (m) {
                                                l = jSONObject4;
                                                if (f == 0 && l != null) {
                                                    ck.a(UMGlobalContext.getAppContext(), 202, a(), l, 2000L);
                                                }
                                                if (f == 1 && g && l != null) {
                                                    synchronized (i) {
                                                        if (!h && (appContext = UMGlobalContext.getAppContext()) != null) {
                                                            h = true;
                                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Supplement sending PROCESS_WHEN_TO_FRONT msg after PARSE_CONFIG");
                                                            ck.a(appContext, 203, a(), l);
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                            return;
                                        }
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: empty config value, don't dispatch.");
                                        return;
                                    }
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: no data field, don't dispatch.");
                                    return;
                                } catch (Throwable th2) {
                                    UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: PARSE_CONFIG error: " + th2.getMessage());
                                    return;
                                }
                            case 202:
                                try {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv PROCESS_WHEN_INIT msg.");
                                    if (!com.umeng.ccg.b.a(com.umeng.ccg.a.i)) {
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Local switch of [umc_cfg] is off, ignore this command.");
                                        return;
                                    }
                                    if (f != 0) {
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Work mode is not init dispatch, ignore PROCESS_WHEN_INIT");
                                        return;
                                    }
                                    int iB = ci.b();
                                    if (iB > 0) {
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Ignore act up action because act up flag value is: " + iB);
                                        return;
                                    }
                                    if (obj instanceof JSONObject) {
                                        cv cvVarA = cv.a((JSONObject) obj);
                                        if (!a(cvVarA)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: invalid config data, just stop dispatch.");
                                            return;
                                        }
                                        if (cvVarA.d() == 1) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: config status is 1, not allow dispatch when INIT");
                                            return;
                                        }
                                        cv.a aVarE = cvVarA.e();
                                        if (aVarE == null) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: config data is null when INIT, just stop dispatch.");
                                            return;
                                        }
                                        ArrayList<cm> arrayList = new ArrayList<>();
                                        Iterator<cv.b> it = cvVarA.e().e().iterator();
                                        while (it.hasNext()) {
                                            cm cmVarA = a(cvVarA, it.next());
                                            if (cmVarA != null) {
                                                arrayList.add(cmVarA);
                                            }
                                        }
                                        if (arrayList.isEmpty()) {
                                            return;
                                        }
                                        a(aVarE, arrayList);
                                        return;
                                    }
                                    return;
                                } catch (Throwable th3) {
                                    UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: PROCESS_WHEN_INIT error: " + th3.getMessage());
                                    return;
                                }
                            case 203:
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv PROCESS_WHEN_TO_FRONT msg.");
                                if (!com.umeng.ccg.b.a(com.umeng.ccg.a.i)) {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Local switch of [umc_cfg] is off, ignore this command.");
                                    return;
                                }
                                int iB2 = ci.b();
                                if (iB2 > 0) {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Ignore act up action because act up flag value is: " + iB2);
                                    return;
                                }
                                if (f != 1) {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: Work mode is not foreground dispatch, ignore PROCESS_WHEN_TO_FRONT");
                                    synchronized (i) {
                                        h = false;
                                        break;
                                    }
                                    return;
                                }
                                try {
                                    if (obj instanceof JSONObject) {
                                        cv cvVarA2 = cv.a((JSONObject) obj);
                                        if (!a(cvVarA2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: invalid config data, just stop dispatch.");
                                            return;
                                        }
                                        if (cvVarA2.d() == 1) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: config status is 1, not allow dispatch when foreground");
                                            return;
                                        }
                                        cv.a aVarE2 = cvVarA2.e();
                                        if (aVarE2 == null) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: config data is null when to foreground");
                                            return;
                                        }
                                        List<cv.b> listE = aVarE2.e();
                                        if (listE != null && !listE.isEmpty()) {
                                            ArrayList<cm> arrayList2 = new ArrayList<>();
                                            Iterator<cv.b> it2 = listE.iterator();
                                            while (it2.hasNext()) {
                                                cm cmVarA2 = a(cvVarA2, it2.next());
                                                if (cmVarA2 != null) {
                                                    arrayList2.add(cmVarA2);
                                                }
                                            }
                                            if (arrayList2.isEmpty()) {
                                                return;
                                            }
                                            a(aVarE2, arrayList2);
                                            return;
                                        }
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: targets is empty when to foreground");
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: PROCESS_WHEN_TO_FRONT error: " + th4.getMessage());
                                    return;
                                }
                            case 204:
                                try {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv PROCESS_ONE_TASK msg.");
                                    if (obj instanceof JSONObject) {
                                        JSONObject jSONObject5 = (JSONObject) obj;
                                        int iOptInt = jSONObject5.optInt("currentIndex", 0);
                                        JSONObject jSONObjectOptJSONObject4 = jSONObject5.optJSONObject("batchParams");
                                        if (jSONObjectOptJSONObject4 == null) {
                                            UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: batchParams is null");
                                            return;
                                        }
                                        String strOptString2 = jSONObjectOptJSONObject4.optString("batchId");
                                        int iOptInt2 = jSONObjectOptJSONObject4.optInt("appsPerBatch", 1);
                                        int iOptInt3 = jSONObjectOptJSONObject4.optInt(cj.l, 20);
                                        int iOptInt4 = jSONObjectOptJSONObject4.optInt("processedCount", 0);
                                        int iOptInt5 = jSONObjectOptJSONObject4.optInt("currentBatchIndex", 0);
                                        int iOptInt6 = jSONObjectOptJSONObject4.optInt("totalBatches", 1);
                                        ArrayList<cm> arrayList3 = f18357c.get(strOptString2);
                                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                                            if (iOptInt >= arrayList3.size()) {
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: batch processing completed for batchId: " + strOptString2);
                                                f18357c.remove(strOptString2);
                                                int i3 = iOptInt5 + 1;
                                                if (i3 < iOptInt6) {
                                                    if (i3 < e.size()) {
                                                        ArrayList<cm> arrayList4 = e.get(i3);
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("batch_");
                                                        int i4 = d + 1;
                                                        d = i4;
                                                        sb.append(i4);
                                                        String string = sb.toString();
                                                        f18357c.put(string, arrayList4);
                                                        JSONObject jSONObject6 = new JSONObject();
                                                        jSONObject6.put("batchId", string);
                                                        jSONObject6.put("appsPerBatch", iOptInt2);
                                                        jSONObject6.put(cj.l, iOptInt3);
                                                        jSONObject6.put("processedCount", 0);
                                                        jSONObject6.put("currentBatchIndex", i3);
                                                        jSONObject6.put("totalBatches", iOptInt6);
                                                        JSONObject jSONObject7 = new JSONObject();
                                                        jSONObject7.put("batchParams", jSONObject6);
                                                        jSONObject7.put("currentIndex", 0);
                                                        ck.a(UMGlobalContext.getAppContext(), 204, a(), jSONObject7, ((long) iOptInt3) * 1000);
                                                    }
                                                } else {
                                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: all batches processing completed");
                                                    if (f == 1) {
                                                        synchronized (i) {
                                                            h = false;
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                            cm cmVar = arrayList3.get(iOptInt);
                                            JSONObject jSONObjectB3 = cmVar.b();
                                            jSONObjectOptJSONObject4.put("processedCount", iOptInt4 + 1);
                                            if (jSONObjectB3 != null) {
                                                String strOptString3 = jSONObjectB3.optString("actionName");
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: processing task: " + strOptString3);
                                                a(UMGlobalContext.getAppContext(), strOptString3, jSONObjectB3);
                                                b(strOptString3);
                                            } else {
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: action " + cmVar.a() + " not allowed to execute, skip");
                                            }
                                            int i5 = iOptInt + 1;
                                            if (i5 < arrayList3.size()) {
                                                JSONObject jSONObject8 = new JSONObject();
                                                jSONObject8.put("batchParams", jSONObjectOptJSONObject4);
                                                jSONObject8.put("currentIndex", i5);
                                                ck.a(UMGlobalContext.getAppContext(), 204, a(), jSONObject8);
                                                return;
                                            }
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: batch processing completed for batchId: " + strOptString2);
                                            f18357c.remove(strOptString2);
                                            int i6 = iOptInt5 + 1;
                                            if (i6 < iOptInt6) {
                                                if (i6 < e.size()) {
                                                    ArrayList<cm> arrayList5 = e.get(i6);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append("batch_");
                                                    int i7 = d + 1;
                                                    d = i7;
                                                    sb2.append(i7);
                                                    String string2 = sb2.toString();
                                                    f18357c.put(string2, arrayList5);
                                                    JSONObject jSONObject9 = new JSONObject();
                                                    jSONObject9.put("batchId", string2);
                                                    jSONObject9.put("appsPerBatch", iOptInt2);
                                                    jSONObject9.put(cj.l, iOptInt3);
                                                    jSONObject9.put("processedCount", 0);
                                                    jSONObject9.put("currentBatchIndex", i6);
                                                    jSONObject9.put("totalBatches", iOptInt6);
                                                    JSONObject jSONObject10 = new JSONObject();
                                                    jSONObject10.put("batchParams", jSONObject9);
                                                    jSONObject10.put("currentIndex", 0);
                                                    ck.a(UMGlobalContext.getAppContext(), 204, a(), jSONObject10, ((long) iOptInt3) * 1000);
                                                    return;
                                                }
                                                return;
                                            }
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: all batches processing completed");
                                            if (f == 1) {
                                                synchronized (i) {
                                                    h = false;
                                                    break;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: actions is null or empty for batchId: " + strOptString2);
                                        return;
                                    }
                                    return;
                                } catch (Throwable th5) {
                                    UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: PROCESS_ONE_TASK error: " + th5.getMessage());
                                    if (f == 1) {
                                        synchronized (i) {
                                            h = false;
                                            return;
                                        }
                                    }
                                    return;
                                }
                            default:
                                return;
                        }
                }
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: recv GET_UMC_PROCESS_RESULT msg.");
            a aVar = (a) obj;
            JSONObject jSONObjectA = a(aVar.f18366a, aVar.f18367b, aVar.f18368c);
            if (jSONObjectA != null) {
                av.a(new aq(aq.f18235b, jSONObjectA), 0L, TimeUnit.SECONDS);
            }
        } catch (Throwable unused4) {
        }
    }
}
