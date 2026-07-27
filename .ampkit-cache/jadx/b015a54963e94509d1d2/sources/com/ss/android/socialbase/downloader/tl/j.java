package com.ss.android.socialbase.downloader.tl;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.adapter.internal.CommonCode;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.ss.android.socialbase.downloader.ae.r;
import com.ss.android.socialbase.downloader.downloader.w;
import com.ss.android.socialbase.downloader.g.ae;
import com.ss.android.socialbase.downloader.g.g;
import com.ss.android.socialbase.downloader.g.up;
import com.ss.android.socialbase.downloader.r.az;
import com.ss.android.socialbase.downloader.r.l;
import com.ss.android.socialbase.downloader.up.tl;
import com.ss.android.socialbase.downloader.xt.m;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class j {
    public static void j(r rVar, com.ss.android.socialbase.downloader.up.j jVar, int i) {
        if (rVar == null) {
            return;
        }
        try {
            com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVar.j();
            if (cwVarJ == null) {
                return;
            }
            l lVarUp = rVar.up();
            boolean zCw = m.cw(i);
            if (!zCw && !(zCw = j(cwVarJ.st(), i)) && lVarUp != null && (lVarUp instanceof com.ss.android.socialbase.downloader.r.r)) {
                zCw = j(((com.ss.android.socialbase.downloader.r.r) lVarUp).j(), i);
            }
            if (zCw) {
                try {
                    az azVarR = rVar.r();
                    if (azVarR != null) {
                        azVarR.j(cwVarJ, jVar, i);
                    }
                } catch (Throwable th) {
                    vl.j(th);
                }
                j(lVarUp, cwVarJ, jVar, i);
                j(com.ss.android.socialbase.downloader.downloader.cw.m(), cwVarJ, jVar, i);
            }
        } catch (Throwable th2) {
            vl.j(th2);
        }
    }

    private static boolean j(int[] iArr, int i) {
        if (iArr != null && iArr.length > 0) {
            for (int i2 : iArr) {
                if (i == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void j(l lVar, com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar, int i) {
        if (lVar == null) {
            return;
        }
        try {
            String strXt = lVar.xt();
            if (TextUtils.isEmpty(strXt)) {
                strXt = "default";
            }
            JSONObject jSONObjectJ = j(strXt, cwVar, jVar, i);
            if (jSONObjectJ == null) {
                jSONObjectJ = new JSONObject();
            }
            lVar.j(jSONObjectJ);
        } catch (Throwable unused) {
        }
    }

    public static void j(xt xtVar, com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar, int i) {
        if (xtVar == null || !cwVar.aq() || TextUtils.isEmpty(cwVar.rr())) {
            return;
        }
        try {
            JSONObject jSONObjectJ = j(cwVar.rr(), cwVar, jVar, i);
            if (jSONObjectJ == null) {
                jSONObjectJ = new JSONObject();
            }
            if (i == -1) {
                jSONObjectJ.put("status", jVar.j());
            } else {
                j(i, jSONObjectJ, cwVar);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    private static void j(int i, JSONObject jSONObject, com.ss.android.socialbase.downloader.ae.cw cwVar) throws JSONException {
        String str;
        if (i == -5) {
            str = "download_uncomplete";
        } else if (i == -4) {
            str = "download_cancel";
        } else if (i != -3) {
            str = i != -2 ? i != 0 ? i != 2 ? i != 6 ? "" : "download_first_start" : "download_start" : "download_create" : "download_pause";
        } else {
            double dGs = cwVar.gs();
            if (dGs >= 0.0d) {
                jSONObject.put("download_speed", dGs);
            }
            str = "download_success";
        }
        jSONObject.put("status", str);
    }

    public static String j(String str) {
        try {
            return TextUtils.isDigitsOnly(str) ? String.valueOf(Long.valueOf(str).longValue() % 100) : "";
        } catch (Exception e) {
            vl.j(e);
            return "";
        }
    }

    private static JSONObject j(String str, com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar, int i) {
        String strXt;
        String strJ;
        String strJ2;
        int iCw;
        String lastPathSegment;
        String host;
        String path;
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                w wVarOq = com.ss.android.socialbase.downloader.downloader.cw.oq();
                if (wVarOq != null) {
                    strXt = wVarOq.xt();
                    strJ = j(strXt);
                    strJ2 = wVarOq.j();
                    iCw = wVarOq.cw();
                } else {
                    strXt = "";
                    strJ = strXt;
                    strJ2 = strJ;
                    iCw = 0;
                }
                String strR = (jVar == null || !(jVar instanceof tl)) ? "" : ((tl) jVar).r();
                jSONObject2.put("event_page", str);
                jSONObject2.put("app_id", strJ2);
                jSONObject2.put("device_id", strXt);
                jSONObject2.put("device_id_postfix", strJ);
                jSONObject2.put(CommonCode.MapKey.UPDATE_VERSION, iCw);
                jSONObject2.put("download_status", i);
                if (cwVar != null) {
                    jSONObject2.put("setting_tag", com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).cw("setting_tag"));
                    jSONObject2.put("download_id", cwVar.ae());
                    jSONObject2.put("name", cwVar.tl());
                    jSONObject2.put("url", cwVar.oq());
                    jSONObject2.put("save_path", cwVar.qv());
                    jSONObject2.put("download_time", cwVar.hu());
                    jSONObject2.put("cur_bytes", cwVar.uq());
                    jSONObject2.put("total_bytes", cwVar.ka());
                    jSONObject2.put("network_quality", cwVar.wo());
                    int i2 = 1;
                    jSONObject2.put("only_wifi", cwVar.x() ? 1 : 0);
                    jSONObject2.put("need_https_degrade", cwVar.d() ? 1 : 0);
                    jSONObject2.put("https_degrade_retry_used", cwVar.kt() ? 1 : 0);
                    jSONObject2.put(FileAttachment.KEY_MD5, cwVar.rn() == null ? "" : cwVar.rn());
                    jSONObject2.put("chunk_count", cwVar.kj());
                    jSONObject2.put("is_force", cwVar.ri() ? 1 : 0);
                    jSONObject2.put("retry_count", cwVar.c());
                    jSONObject2.put("cur_retry_time", cwVar.fx());
                    jSONObject2.put("need_retry_delay", cwVar.wi() ? 1 : 0);
                    jSONObject2.put("need_reuse_first_connection", cwVar.ln() ? 1 : 0);
                    jSONObject2.put("default_http_service_backup", cwVar.az() ? 1 : 0);
                    jSONObject2.put("retry_delay_status", cwVar.rs().ordinal());
                    jSONObject2.put("backup_url_used", cwVar.hh() ? 1 : 0);
                    jSONObject2.put("download_byte_error_retry_status", cwVar.ik().ordinal());
                    jSONObject2.put("forbidden_handler_status", cwVar.jl().ordinal());
                    jSONObject2.put("need_independent_process", cwVar.xp() ? 1 : 0);
                    jSONObject2.put("head_connection_error_msg", cwVar.cw() != null ? cwVar.cw() : "");
                    jSONObject2.put("extra", cwVar.h() != null ? cwVar.h() : "");
                    if (!cwVar.uc()) {
                        i2 = 0;
                    }
                    jSONObject2.put("add_listener_to_same_task", i2);
                    jSONObject2.put("backup_url_count", cwVar.ja() != null ? cwVar.ja().size() : 0);
                    jSONObject2.put("cur_backup_url_index", cwVar.ja() != null ? cwVar.mi() : -1);
                    jSONObject2.put("forbidden_urls", cwVar.rh() != null ? cwVar.rh().toString() : "");
                    jSONObject2.put("task_id", TextUtils.isEmpty(cwVar.nu()) ? "" : cwVar.nu());
                    try {
                        String strOq = cwVar.oq();
                        if (TextUtils.isEmpty(strOq)) {
                            lastPathSegment = "";
                            host = lastPathSegment;
                            path = host;
                        } else {
                            Uri uri = Uri.parse(strOq);
                            host = uri.getHost();
                            path = uri.getPath();
                            lastPathSegment = uri.getLastPathSegment();
                            if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(lastPathSegment)) {
                                try {
                                    path = path.substring(0, path.length() - lastPathSegment.length());
                                } catch (Throwable th) {
                                    vl.j(th);
                                }
                            }
                        }
                        jSONObject2.put("url_host", host);
                        jSONObject2.put("url_path", path);
                        jSONObject2.put("url_last_path_segment", lastPathSegment);
                    } catch (Throwable th2) {
                        vl.j(th2);
                    }
                }
                jSONObject2.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, jVar != null ? jVar.j() : 0);
                jSONObject2.put("error_msg", jVar != null ? jVar.xt() : "");
                jSONObject2.put("request_log", strR);
                return jSONObject2;
            } catch (JSONException e) {
                e = e;
                jSONObject = jSONObject2;
                vl.j(e);
                return jSONObject;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[PHI: r8
      0x003c: PHI (r8v8 int) = (r8v0 int), (r8v2 int) binds: [B:12:0x0023, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(@Nullable ae aeVar, String str, String str2, long j, String str3, int i, IOException iOException, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        com.ss.android.socialbase.downloader.jy.j jVarJ;
        int iJ;
        String strUp;
        int iLl;
        if (cwVar == null || (iJ = (jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae())).j("monitor_download_connect", 0)) <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        String strXt = null;
        int iXt = -1;
        try {
            if (aeVar != null) {
                try {
                    iXt = aeVar.xt();
                } catch (Throwable th) {
                    vl.j(th);
                }
                strUp = aeVar instanceof com.ss.android.socialbase.downloader.g.j ? ((com.ss.android.socialbase.downloader.g.j) aeVar).up() : null;
            }
            String strR = "";
            if (iXt < 200 || iXt >= 400) {
                if (cwVar.fx() != 0 && ((iLl = cwVar.ll()) < 200 || iLl >= 400)) {
                    return;
                }
                if (iOException != null) {
                    if (com.ss.android.socialbase.downloader.az.m.cw(com.ss.android.socialbase.downloader.downloader.cw.nd())) {
                        try {
                            com.ss.android.socialbase.downloader.az.m.j((Throwable) iOException, "");
                        } catch (com.ss.android.socialbase.downloader.up.j e) {
                            iXt = e.j();
                            strXt = e.xt();
                            if (e instanceof tl) {
                                strR = ((tl) e).r();
                            }
                        }
                    } else {
                        iXt = 1049;
                    }
                }
            }
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            String path = uri.getPath();
            String lastPathSegment = uri.getLastPathSegment();
            if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(lastPathSegment)) {
                try {
                    path = path.substring(0, path.length() - lastPathSegment.length());
                } catch (Throwable unused) {
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("setting_tag", jVarJ.cw("setting_tag"));
                jSONObject.put("url_host", host);
                jSONObject.putOpt("host_ip", str2);
                jSONObject.putOpt("host_real_ip", strUp);
                jSONObject.put("url_path", path);
                jSONObject.put("url_last_path_segment", lastPathSegment);
                jSONObject.put("net_lib", i);
                jSONObject.put("connect_type", str3);
                jSONObject.put("status_code", iXt);
                jSONObject.put("request_log", strR);
                if (strXt != null) {
                    jSONObject.put("error_msg", com.ss.android.socialbase.downloader.az.m.j(strXt, jVarJ.j("exception_msg_length", 500)));
                }
                jSONObject.put("connect_time", j);
                jSONObject.put("pkg_name", cwVar.la());
                jSONObject.put("name", cwVar.g());
            } catch (JSONException e2) {
                vl.j(e2);
            }
            if (iJ == 1 || iJ == 3) {
                com.ss.android.socialbase.downloader.downloader.cw.m();
            }
            if (iJ == 2 || iJ == 3) {
                com.ss.android.socialbase.downloader.downloader.cw.ol().j(cwVar.ae(), "download_connect", jSONObject);
            }
        } catch (Throwable th2) {
            vl.j(th2);
        }
    }

    public static void j(com.ss.android.socialbase.downloader.jy.j jVar, com.ss.android.socialbase.downloader.ae.cw cwVar, String str, g gVar, boolean z, boolean z2, com.ss.android.socialbase.downloader.up.j jVar2, long j, long j2, boolean z3, long j3, long j4, long j5, JSONObject jSONObject) {
        j("download_io", jVar.xt("monitor_download_io"), jVar, cwVar, str, null, null, gVar, z, z2, jVar2, j, j2, z3, j3, j4, j5, null);
    }

    public static void j(com.ss.android.socialbase.downloader.jy.j jVar, com.ss.android.socialbase.downloader.ae.cw cwVar, String str, String str2, String str3, boolean z, g gVar, com.ss.android.socialbase.downloader.up.j jVar2, long j, long j2) {
        j("segment_io", jVar.xt("monitor_segment_io"), jVar, cwVar, str, str2, str3, gVar, z, false, jVar2, j, j2, false, -1L, -1L, -1L, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.socialbase.downloader.tl.cw] */
    /* JADX WARN: Type inference failed for: r14v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    private static void j(String str, int i, com.ss.android.socialbase.downloader.jy.j jVar, com.ss.android.socialbase.downloader.ae.cw cwVar, String str2, String str3, String str4, g gVar, boolean z, boolean z2, com.ss.android.socialbase.downloader.up.j jVar2, long j, long j2, boolean z3, long j3, long j4, long j5, JSONObject jSONObject) {
        String strXt;
        int iJ;
        String strM;
        int i2;
        ?? r2;
        int i3;
        if (i <= 0 || j2 <= 0) {
            return;
        }
        try {
            Uri uri = Uri.parse(str2);
            String host = uri.getHost();
            String path = uri.getPath();
            String lastPathSegment = uri.getLastPathSegment();
            if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(lastPathSegment)) {
                try {
                    path = path.substring(0, path.length() - lastPathSegment.length());
                } catch (Throwable unused) {
                }
            }
            if (z) {
                strXt = null;
                iJ = 1;
            } else if (z2) {
                strXt = null;
                iJ = 2;
            } else if (jVar2 != null) {
                iJ = !com.ss.android.socialbase.downloader.az.m.cw(com.ss.android.socialbase.downloader.downloader.cw.nd()) ? 1049 : jVar2.j();
                strXt = jVar2.xt();
            } else {
                strXt = null;
                iJ = 0;
            }
            ?? jSONObject2 = new JSONObject();
            strM = "";
            if (gVar != null) {
                i3 = gVar instanceof up ? 0 : 1;
                String strJ = gVar.j("X-Cache");
                ?? Contains = TextUtils.isEmpty(strJ) ? -1 : strJ.toLowerCase().contains("hit");
                jVar.j("monitor_sla", 1);
                strM = gVar instanceof com.ss.android.socialbase.downloader.g.j ? ((com.ss.android.socialbase.downloader.g.j) gVar).m() : "";
                i2 = iJ;
                r2 = Contains;
            } else {
                i2 = iJ;
                r2 = -1;
                i3 = -1;
            }
            double d = j / 1048576.0d;
            double d2 = j2;
            double nanos = d2 / TimeUnit.SECONDS.toNanos(1L);
            jSONObject2.put("setting_tag", jVar.cw("setting_tag"));
            jSONObject2.put("url_host", host);
            jSONObject2.putOpt("host_ip", str3);
            jSONObject2.putOpt("host_real_ip", str4);
            jSONObject2.put("url_path", path);
            jSONObject2.put("url_last_path_segment", lastPathSegment);
            jSONObject2.put("net_lib", i3);
            jSONObject2.put("hit_cdn_cache", r2);
            jSONObject2.put("status_code", i2);
            jSONObject2.put("request_log", strM);
            if (strXt != null) {
                jSONObject2.put("error_msg", com.ss.android.socialbase.downloader.az.m.j(strXt, jVar.j("exception_msg_length", 500)));
            }
            jSONObject2.put("download_sec", nanos);
            jSONObject2.put("download_mb", d);
            if (nanos > 0.0d) {
                jSONObject2.put("download_speed", d / nanos);
            }
            if (z3) {
                jSONObject2.put("rw_read_time", j3 / d2);
                jSONObject2.put("rw_write_time", j4 / d2);
                jSONObject2.put("rw_sync_time", j5 / d2);
            }
            jSONObject2.put("pkg_name", cwVar.la());
            jSONObject2.put("name", cwVar.g());
            if (i == 1 || i == 3) {
                com.ss.android.socialbase.downloader.downloader.cw.m();
            }
            if (i == 2 || i == 3) {
                com.ss.android.socialbase.downloader.downloader.cw.ol().j(cwVar.ae(), str, jSONObject2);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static void j(com.ss.android.socialbase.downloader.ae.cw cwVar, List<com.ss.android.socialbase.downloader.qv.g> list) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("segments", com.ss.android.socialbase.downloader.qv.g.j(list));
            jSONObject.put("cur_bytes", cwVar.uq());
            jSONObject.put("total_bytes", cwVar.ka());
            cw cwVarOl = com.ss.android.socialbase.downloader.downloader.cw.ol();
            if (cwVarOl != null) {
                cwVarOl.j(cwVar.ae(), "segments_error", jSONObject);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }
}
