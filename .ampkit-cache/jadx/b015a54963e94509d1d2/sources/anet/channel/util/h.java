package anet.channel.util;

import anet.channel.request.Request;
import anet.channel.thread.ThreadPoolExecutorFactory;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Integer> f1762a;

    static {
        HashMap map = new HashMap();
        f1762a = map;
        map.put("tpatch", 3);
        f1762a.put("so", 3);
        f1762a.put(BodyData.TYPE_JSON, 3);
        f1762a.put("html", 4);
        f1762a.put("htm", 4);
        f1762a.put("css", 5);
        f1762a.put("js", 5);
        f1762a.put("webp", 6);
        f1762a.put("png", 6);
        f1762a.put("jpg", 6);
        f1762a.put("do", 6);
        f1762a.put("zip", Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
        f1762a.put("bin", Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
        f1762a.put("apk", Integer.valueOf(ThreadPoolExecutorFactory.Priority.LOW));
    }

    public static int a(Request request) {
        Integer num;
        if (request == null) {
            throw new NullPointerException("url is null!");
        }
        if (request.getHeaders().containsKey(HttpConstant.X_PV)) {
            return 1;
        }
        String strTrySolveFileExtFromUrlPath = HttpHelper.trySolveFileExtFromUrlPath(request.getHttpUrl().path());
        if (strTrySolveFileExtFromUrlPath == null || (num = f1762a.get(strTrySolveFileExtFromUrlPath)) == null) {
            return 6;
        }
        return num.intValue();
    }
}
