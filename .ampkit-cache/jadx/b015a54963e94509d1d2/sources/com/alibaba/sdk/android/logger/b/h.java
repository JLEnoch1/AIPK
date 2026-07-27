package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public class h implements com.alibaba.sdk.android.logger.interceptor.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f3349a = {"null"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f3350b = {StringUtil.EMPTY_LIST_STRING};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.alibaba.sdk.android.logger.a.a f3351c;

    public h(com.alibaba.sdk.android.logger.a.a aVar) {
        this.f3351c = aVar;
    }

    private String[] a(Object[] objArr) {
        if (objArr == null) {
            return f3349a;
        }
        if (objArr.length == 0) {
            return f3350b;
        }
        String[] strArr = new String[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            strArr[i] = this.f3351c.a(objArr[i]);
        }
        return strArr;
    }

    private String[] a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : strArr) {
            if (str == null) {
                str = "";
            }
            if (z) {
                z = false;
            } else {
                sb.append(" ");
            }
            if (str.contains("\n")) {
                String[] strArrSplit = str.split("\n");
                for (int i = 0; i < strArrSplit.length; i++) {
                    sb.append(strArrSplit[i]);
                    if (i < strArrSplit.length - 1) {
                        arrayList.add(sb.toString());
                        sb = new StringBuilder();
                    } else if (i == strArrSplit.length - 1 && str.endsWith("\n")) {
                        arrayList.add(sb.toString());
                        sb = new StringBuilder();
                        z = true;
                    }
                }
            } else {
                sb.append(str);
            }
        }
        arrayList.add(sb.toString());
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // com.alibaba.sdk.android.logger.interceptor.d
    public void a(LogLevel logLevel, String str, Object[] objArr, ILogger iLogger) {
        for (String str2 : a(a(objArr))) {
            iLogger.print(logLevel, str, str2);
        }
    }
}
