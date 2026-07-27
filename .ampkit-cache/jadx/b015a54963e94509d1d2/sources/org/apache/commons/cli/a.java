package org.apache.commons.cli;

import com.baidu.mapapi.http.HttpClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class a extends e {
    @Override // org.apache.commons.cli.e
    protected String[] c(Options options, String[] strArr, boolean z) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z2 = false;
        while (i < strArr.length) {
            String str = strArr[i];
            if (HttpClient.ENDFLAG.equals(str)) {
                arrayList.add(HttpClient.ENDFLAG);
                z2 = true;
            } else if (Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(str)) {
                arrayList.add(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            } else if (str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                String strB = f.b(str);
                if (options.hasOption(strB)) {
                    arrayList.add(str);
                } else if (strB.indexOf(61) != -1 && options.hasOption(strB.substring(0, strB.indexOf(61)))) {
                    arrayList.add(str.substring(0, str.indexOf(61)));
                    arrayList.add(str.substring(str.indexOf(61) + 1));
                } else if (options.hasOption(str.substring(0, 2))) {
                    arrayList.add(str.substring(0, 2));
                    arrayList.add(str.substring(2));
                } else {
                    arrayList.add(str);
                    z2 = z;
                }
            } else {
                arrayList.add(str);
            }
            if (z2) {
                while (true) {
                    i++;
                    if (i < strArr.length) {
                        arrayList.add(strArr[i]);
                    }
                }
            }
            i++;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
