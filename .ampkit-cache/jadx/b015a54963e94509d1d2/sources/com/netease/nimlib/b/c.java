package com.netease.nimlib.b;

import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.model.LocalAntiSpamResult;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f14331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static CountDownLatch f14332c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static List<b> f14330a = new ArrayList();
    private static boolean d = false;

    public static void a(File file) {
        f14332c = new CountDownLatch(1);
        f14330a.clear();
        f14331b = System.currentTimeMillis();
        StringBuffer stringBuffer = new StringBuffer();
        try {
            FileReader fileReader = new FileReader(file);
            try {
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            stringBuffer.append(line);
                        }
                    } finally {
                    }
                }
                bufferedReader.close();
                fileReader.close();
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        String string = stringBuffer.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        a(string);
    }

    private static void a(String str) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("thesaurus");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<Integer> arrayList4 = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    d dVar = new d(jSONObject, arrayList, arrayList2, arrayList3);
                    if (!arrayList4.contains(Integer.valueOf(dVar.a()))) {
                        arrayList4.add(Integer.valueOf(dVar.a()));
                    }
                }
            }
            for (Integer num : arrayList4) {
                if (num.intValue() == 1) {
                    f14330a.add(new b(num.intValue(), arrayList));
                } else if (num.intValue() == 2) {
                    f14330a.add(new b(num.intValue(), arrayList2));
                } else if (num.intValue() == 3) {
                    f14330a.add(new b(num.intValue(), arrayList3));
                }
            }
            f14332c.countDown();
            d = true;
            com.netease.nimlib.log.c.b.a.N("load thesaurus cost time = " + (System.currentTimeMillis() - f14331b));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static LocalAntiSpamResult a(String str, String str2) {
        CountDownLatch countDownLatch;
        if (!d && (countDownLatch = f14332c) != null) {
            try {
                countDownLatch.await(100L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        Iterator<b> it = f14330a.iterator();
        while (it.hasNext()) {
            LocalAntiSpamResult localAntiSpamResultA = it.next().a(str, str2);
            if (localAntiSpamResultA != null) {
                return localAntiSpamResultA;
            }
        }
        return new LocalAntiSpamResult(0, str);
    }
}
