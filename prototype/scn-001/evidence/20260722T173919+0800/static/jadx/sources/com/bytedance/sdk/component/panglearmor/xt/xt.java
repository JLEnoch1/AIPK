package com.bytedance.sdk.component.panglearmor.xt;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.panglearmor.SoftDecTool;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static volatile xt j;
    private LinkedList<JSONObject> cw;
    private long m;
    private LinkedList<JSONObject> r;
    private LinkedList<JSONObject> up;
    private SharedPreferences xt;

    public xt() {
        this.xt = null;
        this.cw = null;
        this.r = null;
        this.up = null;
        this.m = 0L;
        this.xt = SoftDecTool.getSharedPreferences("pithar");
        this.cw = cw("sp_angle");
        this.r = cw("sp_screen");
        this.up = cw("sp_net");
        this.m = up.j().cw() / up.j().r();
    }

    private LinkedList<JSONObject> cw(String str) {
        LinkedList<JSONObject> linkedList = new LinkedList<>();
        SharedPreferences sharedPreferences = this.xt;
        if (sharedPreferences == null) {
            return linkedList;
        }
        String string = sharedPreferences.getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            for (String str2 : string.split("\\|")) {
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        linkedList.add(new JSONObject(str2));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return linkedList;
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt();
                }
            }
        }
        return j;
    }

    public synchronized void xt(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ("android.intent.action.SCREEN_OFF".equals(str)) {
            LinkedList<JSONObject> linkedListJ = j("sp_screen");
            int iOptInt = 1;
            if (linkedListJ != null && linkedListJ.size() > 0) {
                JSONObject last = linkedListJ.getLast();
                if (last.optLong("t", 0L) / 3600000 == jCurrentTimeMillis / 3600000) {
                    iOptInt = 1 + last.optInt("val", 0);
                    linkedListJ.removeLast();
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("t", jCurrentTimeMillis);
                jSONObject.put("val", iOptInt);
                j(jSONObject, "sp_screen");
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public LinkedList<JSONObject> j(String str) {
        if ("sp_angle".equals(str)) {
            return this.cw;
        }
        if ("sp_screen".equals(str)) {
            return this.r;
        }
        if ("sp_net".equals(str)) {
            return this.up;
        }
        return null;
    }

    public void j(JSONObject jSONObject, String str) {
        LinkedList<JSONObject> linkedListJ = j(str);
        if (linkedListJ == null) {
            return;
        }
        linkedListJ.add(jSONObject);
        if (linkedListJ.size() > this.m) {
            linkedListJ.removeFirst();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCw = jCurrentTimeMillis - up.j().cw();
        Iterator<JSONObject> it = linkedListJ.iterator();
        JSONObject jSONObject2 = null;
        while (it.hasNext()) {
            JSONObject next = it.next();
            long jOptLong = next.optLong("t", 0L);
            if (jOptLong < jCw) {
                it.remove();
                jSONObject2 = next;
            } else if (jOptLong > jCurrentTimeMillis) {
                it.remove();
            }
        }
        if (jSONObject2 != null && linkedListJ.size() < 2) {
            linkedListJ.addFirst(jSONObject2);
        }
        j(str, linkedListJ);
    }

    public synchronized void j(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOptInt = i == 4 ? 1 : i > 0 ? 2 : 0;
        LinkedList<JSONObject> linkedListJ = j("sp_net");
        if (linkedListJ != null && linkedListJ.size() > 0) {
            JSONObject last = linkedListJ.getLast();
            if (last.optLong("t", 0L) / 3600000 == jCurrentTimeMillis / 3600000) {
                iOptInt |= last.optInt("val", 0);
                linkedListJ.removeLast();
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", jCurrentTimeMillis);
            jSONObject.put("val", iOptInt);
            j(jSONObject, "sp_net");
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public void j(String str, LinkedList<JSONObject> linkedList) {
        if (linkedList == null || this.xt == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<JSONObject> it = linkedList.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append("\\|");
        }
        SharedPreferences.Editor editorEdit = this.xt.edit();
        editorEdit.putString(str, sb.toString());
        editorEdit.apply();
    }

    public LinkedList<JSONObject> j(long j2) {
        if (j2 == 0) {
            return this.cw;
        }
        LinkedList<JSONObject> linkedList = new LinkedList<>();
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = null;
        for (JSONObject jSONObject2 : this.cw) {
            if (jCurrentTimeMillis - jSONObject2.optLong("t", 0L) < j2) {
                linkedList.add(jSONObject2);
            } else {
                jSONObject = jSONObject2;
            }
        }
        if (jSONObject != null && linkedList.size() < 2) {
            linkedList.addFirst(jSONObject);
        }
        return linkedList;
    }
}
