package com.bytedance.sdk.openadsdk.g;

import com.bytedance.sdk.component.m.g;
import com.bytedance.sdk.component.m.kt;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements kt {
    private static int j;
    private long cw;
    private boolean r;
    private String up;
    private long xt = 0;

    public cw() {
        j++;
        this.up = "image_request_" + j;
    }

    private String cw(String str, g gVar) {
        com.bytedance.sdk.component.m.cw.j jVarMi;
        if (str == null) {
            return str;
        }
        switch (str) {
            case "success":
                return "成功";
            case "raw_cache":
                return "查询RAW内存缓存";
            case "image_type":
                return "判断图片类型：";
            case "disk_cache":
                return "查询文件缓存";
            case "decode":
                return "解码";
            case "failed":
                if (!(gVar instanceof com.bytedance.sdk.component.m.cw.cw) || (jVarMi = ((com.bytedance.sdk.component.m.cw.cw) gVar).mi()) == null) {
                    return "失败";
                }
                Throwable thCw = jVarMi.cw();
                StringBuilder sb = new StringBuilder("失败：code:");
                sb.append(jVarMi.j());
                sb.append(", msg:");
                sb.append(jVarMi.xt());
                sb.append(", exception:");
                sb.append(thCw != null ? thCw.getMessage() : "null \r\n");
                return sb.toString();
            case "check_duplicate":
                return "检查重复请求";
            case "memory_cache":
                return "查询Bitmap内存缓存";
            case "net_request":
                return "请求网络";
            case "generate_key":
                return "生成KEY:" + gVar.ae();
            case "cache_policy":
                return "查询缓存策略";
            default:
                return str;
        }
    }

    @Override // com.bytedance.sdk.component.m.kt
    @ATSMethod(1)
    public void j(String str, g gVar) {
        if (!this.r) {
            gVar.xt();
            gVar.cw();
            gVar.r();
            this.r = true;
        }
        this.xt = System.currentTimeMillis();
        cw(str, gVar);
    }

    @Override // com.bytedance.sdk.component.m.kt
    @ATSMethod(2)
    public void xt(String str, g gVar) {
        this.cw += System.currentTimeMillis() - this.xt;
        cw(str, gVar);
    }
}
