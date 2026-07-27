package defpackage;

import com.beizi.ad.internal.view.InterstitialAdViewImpl;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface pt3 extends l {
    public static final List f0 = Collections.unmodifiableList(Arrays.asList(GrsBaseInfo.CountryCodeSource.UNKNOWN, InterstitialAdViewImpl.INTENT_KEY_TIME, "DATE", "DATETIME"));

    int i();

    Date k() throws TemplateModelException;
}
