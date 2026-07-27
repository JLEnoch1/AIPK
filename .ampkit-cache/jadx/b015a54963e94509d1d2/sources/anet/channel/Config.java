package anet.channel;

import android.text.TextUtils;
import anet.channel.entity.ENV;
import anet.channel.security.ISecurity;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import com.umeng.analytics.pro.bd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Config {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1475c;
    private ENV d = ENV.ONLINE;
    private ISecurity e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Config> f1473a = new HashMap();
    public static final Config DEFAULT_CONFIG = new Builder().setTag("[default]").setAppkey("[default]").setEnv(ENV.ONLINE).build();

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ENV f1478c = ENV.ONLINE;
        private String d;
        private String e;

        public Config build() {
            if (TextUtils.isEmpty(this.f1477b)) {
                throw new RuntimeException("appkey can not be null or empty!");
            }
            synchronized (Config.f1473a) {
                for (Config config : Config.f1473a.values()) {
                    if (config.d == this.f1478c && config.f1475c.equals(this.f1477b)) {
                        ALog.w("awcn.Config", "duplicated config exist!", null, "appkey", this.f1477b, bd.f18270a, this.f1478c);
                        if (!TextUtils.isEmpty(this.f1476a)) {
                            Config.f1473a.put(this.f1476a, config);
                        }
                        return config;
                    }
                }
                Config config2 = new Config();
                config2.f1475c = this.f1477b;
                config2.d = this.f1478c;
                if (TextUtils.isEmpty(this.f1476a)) {
                    config2.f1474b = StringUtils.concatString(this.f1477b, "$", this.f1478c.toString());
                } else {
                    config2.f1474b = this.f1476a;
                }
                if (TextUtils.isEmpty(this.e)) {
                    config2.e = anet.channel.security.c.a().createSecurity(this.d);
                } else {
                    config2.e = anet.channel.security.c.a().createNonSecurity(this.e);
                }
                synchronized (Config.f1473a) {
                    Config.f1473a.put(config2.f1474b, config2);
                }
                return config2;
            }
        }

        public Builder setAppSecret(String str) {
            this.e = str;
            return this;
        }

        public Builder setAppkey(String str) {
            this.f1477b = str;
            return this;
        }

        public Builder setAuthCode(String str) {
            this.d = str;
            return this;
        }

        public Builder setEnv(ENV env) {
            this.f1478c = env;
            return this;
        }

        public Builder setTag(String str) {
            this.f1476a = str;
            return this;
        }
    }

    protected Config() {
    }

    public static Config getConfig(String str, ENV env) {
        synchronized (f1473a) {
            for (Config config : f1473a.values()) {
                if (config.d == env && config.f1475c.equals(str)) {
                    return config;
                }
            }
            return null;
        }
    }

    public static Config getConfigByTag(String str) {
        Config config;
        synchronized (f1473a) {
            config = f1473a.get(str);
        }
        return config;
    }

    public String getAppkey() {
        return this.f1475c;
    }

    public ENV getEnv() {
        return this.d;
    }

    public ISecurity getSecurity() {
        return this.e;
    }

    public String getTag() {
        return this.f1474b;
    }

    public String toString() {
        return this.f1474b;
    }
}
