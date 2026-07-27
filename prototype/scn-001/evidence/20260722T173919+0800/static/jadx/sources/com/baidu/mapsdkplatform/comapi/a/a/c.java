package com.baidu.mapsdkplatform.comapi.a.a;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class c implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        try {
            return ((File) obj2).getName().split(HXBridgeUtil.UNDERLINE_STR)[2].compareTo(((File) obj).getName().split(HXBridgeUtil.UNDERLINE_STR)[2]);
        } catch (Exception unused) {
            return 0;
        }
    }
}
