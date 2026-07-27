package com.bytedance.sdk.openadsdk.core.up.r;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.rn.h;
import com.bytedance.sdk.openadsdk.core.up.r.up;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements com.bytedance.sdk.openadsdk.core.up.r.j {
    private static final com.bytedance.sdk.component.r.j.xt j = h.j("open_ad_sdk_meta_cache_kv");

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.up.r.cw$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[up.j.xt.values().length];
            j = iArr;
            try {
                iArr[up.j.xt.TimeLast.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[up.j.xt.CustomPriority.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private String cw(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        return "sp_reward_video_cache_".concat(String.valueOf(str));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str, up.xt xtVar, boolean z, long j2, up.j jVar) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(j.xt(cw(str), copyOnWriteArraySet));
        if (jVar.cw() <= 0) {
            return;
        }
        if (jVar.cw() > 0 && copyOnWriteArraySet.size() >= jVar.cw()) {
            String str2 = null;
            long j3 = 0;
            for (String str3 : copyOnWriteArraySet) {
                j jVarJ = j.j(str3);
                if (str2 == null || j3 < jVarJ.j) {
                    j3 = jVarJ.j;
                    str2 = str3;
                }
            }
            copyOnWriteArraySet.remove(str2);
        }
        copyOnWriteArraySet.add(new j(xtVar.cw, xtVar.j, xtVar.xt, z, xtVar.up, j2).toString());
        j.j(cw(str), copyOnWriteArraySet);
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void xt(String str) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(j.xt(cw(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            j jVarJ = j.j((String) it.next());
            jVarJ.cw = false;
            copyOnWriteArraySet2.add(jVarJ.toString());
        }
        j.j(cw(str), copyOnWriteArraySet2);
    }

    private static class j {
        long ae;
        boolean cw;
        long j;
        String m;
        String r;
        int up;
        long xt;

        public j(String str, long j, long j2, boolean z, String str2, long j3, int i) {
            this.j = j;
            this.xt = j2;
            this.cw = z;
            this.r = str;
            this.m = str2;
            this.ae = j3;
            this.up = i;
        }

        public static j j(String str) {
            String str2;
            long jOptLong;
            long jOptLong2;
            boolean z;
            int i;
            String str3;
            long jOptLong3;
            String str4;
            boolean z2;
            int i2;
            long j;
            long j2;
            JSONObject jSONObject;
            String strOptString = "";
            try {
                jSONObject = new JSONObject(str);
                jOptLong = jSONObject.optLong("create_time", 0L);
                try {
                    jOptLong2 = jSONObject.optLong("expire_time", 0L);
                } catch (JSONException unused) {
                    str2 = "";
                    jOptLong2 = 0;
                }
            } catch (JSONException unused2) {
                str2 = "";
                jOptLong = 0;
                jOptLong2 = 0;
            }
            try {
                boolean zOptBoolean = jSONObject.optBoolean("is_using", false);
                try {
                    String strOptString2 = jSONObject.optString("material_data", "");
                    try {
                        int iOptInt = jSONObject.optInt("save_version", 0);
                        try {
                            strOptString = jSONObject.optString("uuid", "");
                            str4 = strOptString;
                            jOptLong3 = jSONObject.optLong(RemoteMessageConst.Notification.PRIORITY, 0L);
                            z2 = zOptBoolean;
                            i2 = iOptInt;
                            j = jOptLong;
                            j2 = jOptLong2;
                            str3 = strOptString2;
                        } catch (JSONException unused3) {
                            i = iOptInt;
                            z = zOptBoolean;
                            str2 = strOptString;
                            strOptString = strOptString2;
                            str3 = strOptString;
                            jOptLong3 = 0;
                            str4 = str2;
                            z2 = z;
                            i2 = i;
                            j = jOptLong;
                            j2 = jOptLong2;
                        }
                    } catch (JSONException unused4) {
                        z = zOptBoolean;
                        i = 0;
                    }
                } catch (JSONException unused5) {
                    z = zOptBoolean;
                    i = 0;
                    str2 = "";
                }
            } catch (JSONException unused6) {
                str2 = "";
                z = true;
                i = 0;
                str3 = strOptString;
                jOptLong3 = 0;
                str4 = str2;
                z2 = z;
                i2 = i;
                j = jOptLong;
                j2 = jOptLong2;
                return new j(str3, j, j2, z2, str4, jOptLong3, i2);
            }
            return new j(str3, j, j2, z2, str4, jOptLong3, i2);
        }

        public String toString() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("create_time", this.j);
                jSONObject.put("expire_time", this.xt);
                jSONObject.put("is_using", this.cw);
                jSONObject.put("material_data", this.r);
                jSONObject.put("save_version", this.up);
                jSONObject.put("uuid", this.m);
                jSONObject.put(RemoteMessageConst.Notification.PRIORITY, this.ae);
            } catch (JSONException unused) {
            }
            return jSONObject.toString();
        }

        public boolean xt(up.j jVar) {
            if (System.currentTimeMillis() <= this.xt && !TextUtils.isEmpty(this.r)) {
                return jVar.xt() && 7012 != this.up;
            }
            return true;
        }

        public j(String str, long j, long j2, boolean z, String str2, long j3) {
            this(str, j, j2, z, str2, j3, 7012);
        }

        public boolean j(up.j jVar) {
            return (xt(jVar) || this.cw) ? false : true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public up.xt j(String str, up.j jVar, long j2) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        copyOnWriteArraySet.addAll(j.xt(cw(str), copyOnWriteArraySet));
        return j(copyOnWriteArraySet, jVar, j2, (List<String>) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public up.xt j(String str, up.j jVar, long j2, List<String> list) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        copyOnWriteArraySet.addAll(j.xt(cw(str), copyOnWriteArraySet));
        return j(copyOnWriteArraySet, jVar, j2, list);
    }

    private up.xt j(CopyOnWriteArraySet<String> copyOnWriteArraySet, up.j jVar, long j2, List<String> list) {
        Iterator<String> it = copyOnWriteArraySet.iterator();
        j jVar2 = null;
        while (it.hasNext()) {
            j jVarJ = j.j(it.next());
            if (jVarJ.j(jVar)) {
                String str = jVarJ.m;
                if (list == null || str == null || !list.contains(str)) {
                    if (j2 <= 0 || jVarJ.j >= j2) {
                        int i = AnonymousClass1.j[jVar.r().ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                return new up.xt(jVarJ.r, jVarJ.j, jVarJ.xt, jVarJ.m);
                            }
                            if (jVar2 == null || jVar2.ae < jVarJ.ae) {
                                jVar2 = jVarJ;
                            }
                        } else if (jVar2 == null || jVar2.j < jVarJ.j) {
                            jVar2 = jVarJ;
                        }
                    }
                }
            }
        }
        if (jVar2 != null) {
            return new up.xt(jVar2.r, jVar2.j, jVar2.xt, jVar2.m);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str) {
        j.j(cw(str));
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(up.j jVar) {
        j.j();
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str, up.j jVar) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(j.xt(cw(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            j jVarJ = j.j((String) it.next());
            if (!jVarJ.xt(jVar)) {
                copyOnWriteArraySet2.add(jVarJ.toString());
            }
        }
        j.j(cw(str), copyOnWriteArraySet2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str, String str2) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(j.xt(cw(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        for (String str3 : copyOnWriteArraySet) {
            if (!TextUtils.equals(j.j(str3).m, str2)) {
                copyOnWriteArraySet2.add(str3);
            }
        }
        j.j(cw(str), copyOnWriteArraySet2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str, String str2, boolean z) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(j.xt(cw(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        for (String str3 : copyOnWriteArraySet) {
            j jVarJ = j.j(str3);
            if (TextUtils.equals(jVarJ.m, str2)) {
                jVarJ.cw = z;
                copyOnWriteArraySet2.add(jVarJ.toString());
            } else {
                copyOnWriteArraySet2.add(str3);
            }
        }
        j.j(cw(str), copyOnWriteArraySet2);
    }
}
