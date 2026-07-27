package com.bytedance.sdk.openadsdk.jy.j;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.up;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.az;
import com.bytedance.sdk.component.xt.j.oq;
import com.bytedance.sdk.component.xt.j.ws;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.jy.j.j;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.agoo.a.a.b;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends j {
    private static final ConcurrentLinkedDeque<String> tl = new ConcurrentLinkedDeque<>();
    private long g;
    private final String oq;
    private String qv;

    public xt(com.bytedance.sdk.openadsdk.jy.j jVar, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        super(jVar, str, str2, jSONObject, str3, str4);
        this.oq = "index_censorship.json";
    }

    private boolean xt(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            com.bytedance.sdk.openadsdk.jy.xt.xt.j(str, str2);
            return true;
        } catch (Throwable th) {
            vl.j(th);
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void cw() {
        if (tl.contains(this.xt)) {
            this.j.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jy.j.xt.3
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.j(null, com.bytedance.sdk.openadsdk.jy.r.xt(v.getContext()), v.getContext(), -1L, -1L);
                }
            });
        } else if (this.r.compareAndSet(false, true)) {
            this.j.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jy.j.xt.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        xt.this.up.set(true);
                        xt.this.up();
                        xt.this.r.set(false);
                    } catch (Throwable th) {
                        vl.j(th);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void j(String str) {
    }

    public boolean r() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x019b A[Catch: Exception -> 0x01b4, LOOP:0: B:85:0x019b->B:87:0x01a3, LOOP_START, TryCatch #5 {Exception -> 0x01b4, blocks: (B:83:0x0197, B:85:0x019b, B:87:0x01a3, B:88:0x01a7, B:90:0x01af), top: B:94:0x0197 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void up() {
        long j;
        ConcurrentLinkedDeque<String> concurrentLinkedDeque;
        byte[] bytes;
        File file;
        this.g = System.currentTimeMillis();
        Context context = v.getContext();
        String strJ = j(context);
        if (r()) {
            return;
        }
        if (v.xt().b() == 1 && !ws.r(context)) {
            j(null, com.bytedance.sdk.openadsdk.jy.r.xt(context), context, -1L, -1L);
            return;
        }
        if (com.bytedance.sdk.openadsdk.jy.r.cw()) {
            Runtime runtime = Runtime.getRuntime();
            long jFreeMemory = runtime.freeMemory() + (runtime.maxMemory() - runtime.totalMemory());
            File file2 = null;
            try {
                bytes = this.m.toString().getBytes(StandardCharsets.UTF_8);
                if (v.xt().q() != 1 && !com.bytedance.sdk.openadsdk.jy.xt.j.j(new ByteArrayInputStream(bytes), strJ, "index_censorship.json", -2147483648L)) {
                    throw new r(false);
                }
                String strXt = com.bytedance.sdk.openadsdk.jy.r.xt(context);
                File file3 = new File(strXt);
                if (!file3.exists()) {
                    file3.mkdirs();
                }
                String str = strXt + File.separator + this.xt + "-compress.zip";
                v.xt().q();
                file = new File(str);
            } catch (r e) {
                e = e;
            } catch (IOException e2) {
                e = e2;
            }
            try {
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                String absolutePath = file.getAbsolutePath();
                if (v.xt().q() == 1) {
                    HashMap<String, byte[]> map = new HashMap<>();
                    map.put("index_censorship.json", bytes);
                    this.j.j().put("index_censorship.json", map);
                    if (TextUtils.isEmpty(strJ) || !com.bytedance.sdk.openadsdk.jy.xt.xt.j(this.j.j(), absolutePath)) {
                        throw new r(false);
                    }
                } else if (!xt(strJ, absolutePath)) {
                    throw new r(false);
                }
                byte[] bArrJ = com.bytedance.sdk.openadsdk.jy.xt.j.j(absolutePath);
                long length = (int) new File(absolutePath).length();
                try {
                    long jZ = ((long) v.xt().z()) * 1048576;
                    v.xt().z();
                    if (length > jZ) {
                        throw new r(false);
                    }
                    if (length > jFreeMemory - 1048576) {
                        throw new r(false);
                    }
                    byte[] bArrJ2 = j(bArrJ, (int) length);
                    if (bArrJ2 != null && bArrJ2.length <= jZ) {
                        if (j(bArrJ2, v.xt().hl(), file) != 200) {
                            throw new r(false, bArrJ2.length);
                        }
                        throw new r(true, bArrJ2.length);
                    }
                    throw new r(false, true, bArrJ2 == null ? 0L : bArrJ2.length);
                } catch (r e3) {
                    e = e3;
                    j = length;
                    file2 = file;
                    vl.j(e);
                    try {
                        if (e.j) {
                            while (true) {
                                concurrentLinkedDeque = tl;
                                if (concurrentLinkedDeque.size() <= 0) {
                                    break;
                                } else {
                                    concurrentLinkedDeque.pollLast();
                                }
                            }
                            if (!TextUtils.isEmpty(this.xt)) {
                                concurrentLinkedDeque.push(this.xt);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    j(file2, strJ, context, j, jFreeMemory);
                } catch (IOException e4) {
                    e = e4;
                    j = length;
                    file2 = file;
                    vl.j(e);
                    j(file2, strJ, context, j, jFreeMemory);
                }
            } catch (r e5) {
                e = e5;
                file2 = file;
                j = 0;
                vl.j(e);
                if (e.j) {
                }
                j(file2, strJ, context, j, jFreeMemory);
            } catch (IOException e6) {
                e = e6;
                file2 = file;
                j = 0;
                vl.j(e);
                j(file2, strJ, context, j, jFreeMemory);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void j(final String str, final String str2) {
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.jy.j.xt.1
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("cid", str);
                    jSONObject.put("req_id", str2);
                } catch (Exception e) {
                    vl.j(e);
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("web_upload_start").xt(jSONObject.toString());
            }
        }, "web_upload_start");
    }

    public void j(final String str, final String str2, final long j, final String str3, final long j2, final long j3) {
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.jy.j.xt.2
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("cid", str);
                    jSONObject.put("req_id", str2);
                    jSONObject.put("duration", System.currentTimeMillis() - j);
                    jSONObject.put("weburl", str3);
                    jSONObject.put("size", j2);
                    jSONObject.put("avail_mem", j3);
                } catch (Exception e) {
                    vl.j(e);
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("web_upload_finish").xt(jSONObject.toString());
            }
        }, "web_upload_finish");
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public boolean j(WebView webView) {
        if (webView == null || tl.contains(this.xt)) {
            return true;
        }
        AtomicBoolean atomicBoolean = this.up;
        return (atomicBoolean != null && atomicBoolean.get()) || this.j.xt().get() > 0;
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void xt(Context context, String str, com.bytedance.sdk.openadsdk.jy.xt xtVar, WebResourceResponse webResourceResponse, oq oqVar, Map<String, Object> map) {
        try {
            if (com.bytedance.sdk.openadsdk.jy.r.cw()) {
                String strJ = j(context);
                String string = xtVar.j().toString();
                String strXt = oqVar.xt();
                if (TextUtils.equals(strXt.toLowerCase(), "javascript")) {
                    strXt = "js";
                }
                File file = new File(strJ);
                if (!file.exists()) {
                    file.mkdirs();
                }
                String str2 = up.xt(string) + "." + strXt;
                File file2 = new File(strJ, str2);
                if (file2.exists()) {
                    file2.delete();
                    file2.createNewFile();
                }
                file2.getAbsolutePath();
                v.xt().hh();
                if (com.bytedance.sdk.openadsdk.jy.xt.j.j(webResourceResponse.getData(), strJ, str2, v.xt().hh())) {
                    j(this.m, str, oqVar, str2, string, xtVar.cw(), map);
                }
            }
        } catch (Exception e) {
            vl.j(e);
            e.getMessage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(Context context, String str, com.bytedance.sdk.openadsdk.jy.xt xtVar, WebResourceResponse webResourceResponse, oq oqVar, Map<String, Object> map) {
        int i;
        if (com.bytedance.sdk.openadsdk.jy.r.cw()) {
            String string = xtVar.j().toString();
            String strXt = oqVar.xt();
            if (TextUtils.equals(strXt.toLowerCase(), "javascript")) {
                strXt = "js";
            }
            String str2 = up.xt(string) + "." + strXt;
            if (TextUtils.isEmpty(strXt)) {
                return;
            }
            HashMap<String, byte[]> map2 = this.j.j().get(strXt);
            if (map2 == null) {
                map2 = new HashMap<>();
                this.j.j().put(strXt, map2);
            }
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[1024];
            InputStream data = webResourceResponse.getData();
            while (true) {
                try {
                    try {
                        i = 0;
                        if (data.read(bArr) == -1) {
                            break;
                        }
                        while (i < 1024) {
                            arrayList.add(Byte.valueOf(bArr[i]));
                            i++;
                        }
                    } catch (Exception e) {
                        vl.j(e);
                        if (data != null) {
                            try {
                                data.close();
                                return;
                            } catch (IOException e2) {
                                vl.j(e2);
                                return;
                            }
                        }
                        return;
                    }
                } catch (Throwable th) {
                    if (data != null) {
                    }
                    throw th;
                }
                if (data != null) {
                    try {
                        data.close();
                    } catch (IOException e3) {
                        vl.j(e3);
                    }
                }
                throw th;
            }
            byte[] bArr2 = new byte[arrayList.size()];
            while (i < arrayList.size()) {
                bArr2[i] = ((Byte) arrayList.get(i)).byteValue();
                i++;
            }
            if (arrayList.size() <= ((long) v.xt().hh()) * 1048576) {
                map2.put(str2, bArr2);
                j(this.m, str, oqVar, str2, string, xtVar.cw(), map);
            }
            try {
                data.close();
            } catch (IOException e4) {
                vl.j(e4);
            }
        }
    }

    private int xt(byte[] bArr, int i, File file) {
        if (i <= 0) {
            return -1;
        }
        return j(bArr, i - 1, file);
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    protected void j(JSONObject jSONObject, String str, oq oqVar, String str2, String str3, Map<String, String> map, Map<String, Object> map2) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("name", str2);
            jSONObject2.putOpt("url", str3);
            if (map != null) {
                jSONObject2.putOpt("request_headers", new JSONObject(map));
            }
            if (oqVar != null) {
                String lowerCase = oqVar.toString().toLowerCase();
                if (lowerCase.contains("image")) {
                    j(jSONObject2, jSONObject, "sub_pic");
                    return;
                }
                if (!lowerCase.contains("js") && !lowerCase.contains("javascript")) {
                    if (lowerCase.contains("css")) {
                        j(jSONObject2, jSONObject, "css");
                        return;
                    } else {
                        if (lowerCase.contains("html")) {
                            j(jSONObject2, jSONObject, "html");
                            return;
                        }
                        return;
                    }
                }
                j(jSONObject2, jSONObject, "js");
                return;
            }
            j(jSONObject2, jSONObject, "other");
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    private void j(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                this.m.putOpt(str, jSONArray);
            } else {
                jSONArrayOptJSONArray.put(jSONObject);
                this.m.putOpt(str, jSONArrayOptJSONArray);
            }
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void j() {
        try {
            this.m.putOpt("html", new JSONArray());
            this.m.putOpt("js", new JSONArray());
            this.m.putOpt("css", new JSONArray());
            this.m.putOpt("sub_pic", new JSONArray());
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public boolean j(oq oqVar) {
        try {
            Set<String> setRh = v.xt().rh();
            String str = oqVar.j().trim().toLowerCase() + HXBridgeUtil.SPLIT_MARK + oqVar.xt().trim().toLowerCase();
            Objects.toString(setRh);
            return setRh.contains(str);
        } catch (Exception e) {
            vl.j(e);
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j.j
    public void j(com.bytedance.sdk.openadsdk.jy.xt xtVar, WebResourceResponse webResourceResponse, oq oqVar, j.InterfaceC0379j interfaceC0379j) {
        interfaceC0379j.j(true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(File file, String str, Context context, long j, long j2) {
        try {
            com.bytedance.sdk.openadsdk.jy.xt.j.xt(str);
            if (file != null && file.exists()) {
                file.delete();
            }
            AtomicInteger atomicInteger = com.bytedance.sdk.openadsdk.jy.r.j;
            int i = atomicInteger.get();
            if (i > 0) {
                atomicInteger.decrementAndGet();
            }
            if (i == 0) {
                com.bytedance.sdk.openadsdk.jy.xt.j.xt(com.bytedance.sdk.openadsdk.jy.r.xt(context));
            }
            j(this.xt, this.cw, this.g, this.ae, j, j2);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private byte[] j(byte[] bArr, int i) {
        return com.bytedance.sdk.openadsdk.l.xt.j(bArr, i);
    }

    private String j(Context context) {
        String str = this.qv;
        if (str != null) {
            return str;
        }
        try {
            String str2 = com.bytedance.sdk.openadsdk.jy.r.xt(context) + File.separator + this.xt;
            this.qv = str2;
            return str2;
        } catch (Exception e) {
            vl.j(e);
            StringBuilder sb = new StringBuilder();
            String str3 = File.separator;
            sb.append(str3);
            sb.append(".lp_cache");
            sb.append(str3);
            sb.append(this.xt);
            return sb.toString();
        }
    }

    private int j(byte[] bArr, int i, File file) {
        try {
            com.bytedance.sdk.component.xt.j.vl vlVarM = com.bytedance.sdk.openadsdk.core.v.up.j().xt().m();
            az azVarJ = az.j(oq.j(Headers.VALUE_APPLICATION_FORM), bArr, "file", file.getName());
            String strE = v.xt().e();
            String str = "?aid=" + com.bytedance.sdk.openadsdk.core.oq.i().f() + "&device_platform=android&device_type=android&source_type=union";
            av avVarJ = vlVarM.j(new ws.j().j(strE + str).j(azVarJ).xt()).j();
            if (avVarJ.cw() == 200) {
                JSONObject jSONObject = new JSONObject(avVarJ.m().xt());
                int iOptInt = jSONObject.optInt("code");
                String strOptString = jSONObject.optString("msg");
                if (iOptInt == 0 && TextUtils.equals(b.JSON_SUCCESS, strOptString)) {
                    return 200;
                }
                return xt(bArr, i, file);
            }
            return xt(bArr, i, file);
        } catch (Throwable th) {
            vl.j(th);
            th.getMessage();
            return xt(bArr, i, file);
        }
    }
}
