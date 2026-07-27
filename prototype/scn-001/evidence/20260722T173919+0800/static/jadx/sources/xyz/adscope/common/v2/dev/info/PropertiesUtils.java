package xyz.adscope.common.v2.dev.info;

import android.content.Context;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import xyz.adscope.common.v2.tool.io.IOUtils;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
public class PropertiesUtils {
    private static final String DEBUG_MODEL = "debugModel";
    private static final String LOG_LEVEL = "logLevel";
    private Properties properties;

    private static class InstanceHolder {
        private static PropertiesUtils instance = new PropertiesUtils();

        private InstanceHolder() {
        }
    }

    public static PropertiesUtils getInstance() {
        return InstanceHolder.instance;
    }

    public int getLogLevel() {
        Properties properties = this.properties;
        if (properties == null || !properties.containsKey(LOG_LEVEL)) {
            return 0;
        }
        return StringUtil.parseInt(this.properties.getProperty(LOG_LEVEL, "0"));
    }

    public boolean isDebugModel() {
        Properties properties = this.properties;
        if (properties == null || !properties.contains(DEBUG_MODEL)) {
            return false;
        }
        return RequestConstant.TRUE.equals(this.properties.getProperty(DEBUG_MODEL, RequestConstant.FALSE));
    }

    public void loadPropertiesFormAssets(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            Properties properties = new Properties();
            this.properties = properties;
            properties.load(inputStreamOpen);
            if (inputStreamOpen == null) {
                return;
            }
        } catch (IOException unused) {
            if (inputStreamOpen == null) {
                return;
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                IOUtils.closeQuietly(inputStreamOpen);
            }
            throw th;
        }
        IOUtils.closeQuietly(inputStreamOpen);
    }

    private PropertiesUtils() {
        if (InstanceHolder.instance != null) {
            throw new RuntimeException("Singleton ...");
        }
    }
}
