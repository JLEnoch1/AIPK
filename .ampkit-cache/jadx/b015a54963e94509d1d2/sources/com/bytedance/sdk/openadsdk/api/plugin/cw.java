package com.bytedance.sdk.openadsdk.api.plugin;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.api.plugin.g;
import com.bytedance.sdk.openadsdk.api.plugin.tl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.xy4;
import java.io.File;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
class cw {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile cw cw;
    private static final String j;
    private static final String xt;
    private volatile boolean ae;
    private tl.j m;
    private final Context r;
    private final Function<SparseArray<Object>, Object> up = new g.cw();

    static {
        StringBuilder sb = new StringBuilder();
        String str = File.separator;
        sb.append(str);
        sb.append("next");
        j = sb.toString();
        xt = str + "tmp";
    }

    private cw(Context context) {
        this.r = context;
    }

    private File cw() {
        return new File(j(), j);
    }

    private File xt() {
        return new File(j(), xt);
    }

    public static cw j(Context context) {
        if (cw == null) {
            synchronized (cw.class) {
                if (cw == null) {
                    cw = new cw(context);
                }
            }
        }
        return cw;
    }

    public void j(List<tl.j> list) {
        if (list != null && !list.isEmpty()) {
            tl.j jVar = list.get(0);
            this.m = jVar;
            if (TextUtils.isEmpty(jVar.cw)) {
                return;
            }
            String str = this.m.j + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.m.xt + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.m.m + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.m.ae + ".apk";
            File fileCw = cw();
            File file = new File(fileCw, str);
            if (file.exists()) {
                up.j("plugin_download", "plugin file already exists");
                com.bytedance.sdk.openadsdk.api.m.xt("FileDownloadTask", "Plugin file already exists.");
                this.m.g = file.getAbsolutePath();
                tl.j jVar2 = this.m;
                jVar2.oq = jVar2.xt < 7012;
                j(true, jVar2.j, jVar2.toString());
                return;
            }
            File fileXt = xt();
            if (!fileCw.exists()) {
                fileCw.mkdirs();
            }
            if (!fileXt.exists()) {
                fileXt.mkdirs();
            }
            j(this.m.cw, fileCw.getAbsolutePath(), fileXt.getAbsolutePath(), str);
            return;
        }
        up.j("plugin_download", "plugin is empty");
    }

    private void j(String str, String str2, String str3, String str4) {
        if (this.ae) {
            com.bytedance.sdk.openadsdk.api.m.xt("FileDownloadTask", "Downloading...");
            return;
        }
        this.ae = true;
        try {
            File file = new File(str2 + HXBridgeUtil.SPLIT_MARK + str4);
            if (file.exists()) {
                file.delete();
            }
            com.bytedance.sdk.openadsdk.api.plugin.xt.cw.j().j(str, str2, str4, new EventListener() { // from class: com.bytedance.sdk.openadsdk.api.plugin.cw.1
                @Override // com.bykv.vk.openvk.api.proto.EventListener
                public ValueSet onEvent(int i, Result result) {
                    cw.this.ae = false;
                    if (i != 0) {
                        String strMessage = result.message();
                        up.j("plugin_download", "download failed: ".concat(String.valueOf(strMessage)));
                        com.bytedance.sdk.openadsdk.api.m.up("FileDownloadTask", "Download failed. ".concat(String.valueOf(strMessage)));
                        cw cwVar = cw.this;
                        cwVar.j(false, cwVar.m.j, cw.this.m.toString());
                        return null;
                    }
                    up.j("plugin_download", "download success");
                    cw.this.m.g = result.message();
                    com.bytedance.sdk.openadsdk.api.m.xt("FileDownloadTask", "Download end." + cw.this.m.g);
                    cw.this.m.oq = cw.this.m.xt < 7012;
                    cw cwVar2 = cw.this;
                    cwVar2.j(true, cwVar2.m.j, cw.this.m.toString());
                    return null;
                }
            });
            up.j("plugin_download", "start download");
            com.bytedance.sdk.openadsdk.api.m.xt("FileDownloadTask", "Download start.");
        } catch (Throwable th) {
            up.j("plugin_download", "download error: ".concat(String.valueOf(th)));
            com.bytedance.sdk.openadsdk.api.m.up("FileDownloadTask", "Download file error: ".concat(String.valueOf(th)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(boolean z, String str, String str2) {
        ValueSet valueSetK = xy4.a().e(-999900, z ? 0 : 1004).i(-999903, z).g(-999902, xy4.a().h(2, str2).h(3, str).k().sparseArray()).k();
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 1);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(-99999979, valueSetK.sparseArray());
        this.up.apply(sparseArray);
    }

    private File j() {
        return xt.j(this.r, "tt_pangle_bykv_file", 0);
    }
}
