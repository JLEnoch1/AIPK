package com.bytedance.sdk.openadsdk.core.rn;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class w {

    private static class j {
        String cw;
        String j;
        String xt;

        j(String str, String str2, String str3) {
            this.j = str;
            this.xt = str2;
            this.cw = str3;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof j)) {
                return super.equals(obj);
            }
            j jVar = (j) obj;
            String str2 = this.j;
            return str2 != null && str2.equals(jVar.j) && (str = this.cw) != null && str.equals(jVar.cw);
        }

        public String toString() {
            try {
                return "<" + this.j + " name=\"" + this.xt + "\" path=\"" + this.cw + "\" />";
            } catch (Throwable unused) {
                return super.toString();
            }
        }
    }

    private static List<j> cw() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new j("external-path", "tt_external_download", "Download"));
        arrayList.add(new j("external-files-path", "tt_external_files_download", "Download"));
        arrayList.add(new j("files-path", "tt_internal_file_download", "Download"));
        arrayList.add(new j("cache-path", "tt_internal_cache_download", "Download"));
        return arrayList;
    }

    public static void j() {
        Context context = com.bytedance.sdk.openadsdk.core.v.getContext();
        if (context != null && com.bytedance.sdk.component.utils.vl.cw()) {
            j(context);
            String packageName = context.getPackageName();
            int i = context.getApplicationInfo().targetSdkVersion;
            PackageManager packageManager = context.getPackageManager();
            boolean z = false;
            boolean z2 = false;
            for (ProviderInfo providerInfo : packageManager.queryContentProviders(context.getApplicationInfo().processName, context.getApplicationInfo().uid, 131072)) {
                if ("com.bytedance.sdk.openadsdk.multipro.TTMultiProvider".equals(providerInfo.name)) {
                    String str = packageName + ".TTMultiProvider";
                    if (TextUtils.isEmpty(str) || !str.equals(providerInfo.authority)) {
                        com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "AndroidManifest.xml中TTMultiProvider配置异常：android:authorities，请参考接入文档");
                        com.bytedance.sdk.openadsdk.tools.xt.cw(3, "0");
                    } else {
                        com.bytedance.sdk.openadsdk.tools.xt.cw(3, "1");
                    }
                    z = true;
                } else {
                    if (providerInfo.authority.equals(packageName + ".TTFileProvider")) {
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 < 24 || i < 24) {
                            com.bytedance.sdk.component.utils.vl.j("TTAdSdk-InitChecker", "TTFileProvider不需要适配：target=" + i + "&phone=" + i2 + ", require=24");
                            com.bytedance.sdk.openadsdk.tools.xt.cw(3, "1");
                        } else {
                            if (providerInfo.exported) {
                                com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置异常：android:exported，请参考接入文档");
                                com.bytedance.sdk.openadsdk.tools.xt.cw(3, "0");
                            }
                            if (!providerInfo.grantUriPermissions) {
                                com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置异常：android:grantUriPermissions，请参考接入文档");
                                com.bytedance.sdk.openadsdk.tools.xt.cw(3, "0");
                            }
                            try {
                                List<j> listJ = j(context, Integer.valueOf(String.valueOf(packageManager.getProviderInfo(new ComponentName(packageName, providerInfo.name), 128).metaData.get("android.support.FILE_PROVIDER_PATHS"))).intValue());
                                if (listJ == null || listJ.isEmpty()) {
                                    com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider中路径配置异常，请参考接入文档");
                                    com.bytedance.sdk.openadsdk.tools.xt.cw(3, "0");
                                } else {
                                    List<j> listCw = cw();
                                    List<j> listR = r();
                                    for (j jVar : listJ) {
                                        if (jVar != null) {
                                            listCw.remove(jVar);
                                            listR.remove(jVar);
                                        }
                                    }
                                    if (listCw.isEmpty() && listR.isEmpty()) {
                                        com.bytedance.sdk.openadsdk.tools.xt.cw(3, "1");
                                    } else {
                                        Iterator<j> it = listCw.iterator();
                                        while (it.hasNext()) {
                                            com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "    TTFileProvider缺少必要路径：" + it.next().toString());
                                        }
                                        Iterator<j> it2 = listR.iterator();
                                        while (it2.hasNext()) {
                                            com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "    TTFileProvider缺少可选路径：" + it2.next().toString());
                                        }
                                        com.bytedance.sdk.openadsdk.tools.xt.cw(3, "0");
                                    }
                                }
                            } catch (Throwable th) {
                                com.bytedance.sdk.component.utils.vl.cw("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置错误，请参考接入文档", th);
                                com.bytedance.sdk.openadsdk.tools.xt.cw(3, "0");
                            }
                        }
                        z2 = true;
                    }
                }
            }
            try {
                String[] strArr = packageManager.getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr == null || strArr.length <= 0) {
                    com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "AndroidManifest.xml中uses-permission配置丢失，请参考接入文档");
                } else {
                    List<String> listXt = xt();
                    for (String str2 : strArr) {
                        if (str2 != null) {
                            listXt.remove(str2);
                        }
                    }
                    if (!listXt.isEmpty()) {
                        Iterator<String> it3 = listXt.iterator();
                        while (it3.hasNext()) {
                            com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "    可能缺少权限：" + it3.next() + "，请参考接入文档");
                        }
                    }
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.vl.cw("TTAdSdk-InitChecker", "AndroidManifest.xml中uses-permission配置错误，请参考接入文档", th2);
            }
            try {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 < 23 || i < 23) {
                    com.bytedance.sdk.component.utils.vl.j("TTAdSdk-InitChecker", "动态权限不需要适配：target=" + i + "&phone=" + i3 + ", require=23");
                } else {
                    boolean zJ = com.bytedance.sdk.openadsdk.core.x.up.j().j(context, "android.permission.READ_PHONE_STATE");
                    boolean zJ2 = com.bytedance.sdk.openadsdk.core.x.up.j().j(context, "android.permission.ACCESS_COARSE_LOCATION");
                    boolean zJ3 = com.bytedance.sdk.openadsdk.core.x.up.j().j(context, "android.permission.ACCESS_FINE_LOCATION");
                    boolean zJ4 = com.bytedance.sdk.openadsdk.core.x.up.j().j(context, "android.permission.WRITE_EXTERNAL_STORAGE");
                    if (!zJ) {
                        com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.READ_PHONE_STATE");
                    }
                    if (!zJ2) {
                        com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.ACCESS_COARSE_LOCATION");
                    }
                    if (!zJ3) {
                        com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.ACCESS_FINE_LOCATION");
                    }
                    if (!zJ4) {
                        com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                }
            } catch (Throwable th3) {
                com.bytedance.sdk.component.utils.vl.cw("TTAdSdk-InitChecker", "动态权限获取异常，请检查并详细阅读接入文档", th3);
            }
            if (!z) {
                com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "××您没有配置TTMultiProvider，请参考接入文档，否则影响转化××");
            }
            if (z2) {
                return;
            }
            com.bytedance.sdk.component.utils.vl.r("TTAdSdk-InitChecker", "××您没有配置TTFileProvider，请参考接入文档，否则影响转化××");
        }
    }

    private static List<j> r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new j("external-path", "tt_external_root", "."));
        return arrayList;
    }

    private static List<String> xt() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.ACCESS_WIFI_STATE");
        arrayList.add("android.permission.READ_PHONE_STATE");
        arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        arrayList.add("android.permission.REQUEST_INSTALL_PACKAGES");
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        return arrayList;
    }

    private static String j(Context context) {
        try {
            return com.bytedance.sdk.component.utils.i.xt(context);
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    private static List<j> j(Context context, int i) {
        XmlResourceParser xml;
        try {
            ArrayList arrayList = new ArrayList();
            xml = context.getResources().getXml(i);
            try {
                for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        int attributeCount = xml.getAttributeCount();
                        String attributeValue = null;
                        String attributeValue2 = null;
                        for (int i2 = 0; i2 < attributeCount; i2++) {
                            String attributeName = xml.getAttributeName(i2);
                            if (attributeName.equals("name")) {
                                attributeValue = xml.getAttributeValue(i2);
                            } else if (attributeName.equals(FileAttachment.KEY_PATH)) {
                                attributeValue2 = xml.getAttributeValue(i2);
                            }
                        }
                        if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(attributeValue) && !TextUtils.isEmpty(attributeValue2)) {
                            arrayList.add(new j(name, attributeValue, attributeValue2));
                        }
                    }
                }
                xml.close();
                return arrayList;
            } catch (Throwable unused) {
                if (xml != null) {
                    xml.close();
                }
                return null;
            }
        } catch (Throwable unused2) {
            xml = null;
        }
    }
}
