package com.netease.nimlib;

import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.SecondTimeoutConfig;
import com.netease.nimlib.sdk.ServerAddresses;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.netease.nimlib.sdk.msg.model.CaptureDeviceInfoConfig;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class h implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f15076a = new h();
    public SecondTimeoutConfig K;
    public String L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f15077b;
    public String d;
    public String e;
    public ServerAddresses j;
    public MixPushConfig r;
    public boolean v;
    public String x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15078c = false;
    public boolean f = true;
    public int g = 350;
    public boolean h = false;
    public boolean i = true;
    public boolean k = true;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;
    public boolean s = true;
    public boolean t = true;
    public boolean u = false;
    public boolean w = true;
    public boolean y = false;
    public long z = 2000;
    public boolean A = false;
    public String B = "";
    public boolean C = false;
    public boolean D = false;
    public int E = 3000;
    public boolean F = false;
    public int G = -1;
    public boolean H = false;
    public boolean I = false;
    public CaptureDeviceInfoConfig J = new CaptureDeviceInfoConfig(true, true, true);
    public boolean M = false;

    @Nullable
    public static h a(SDKOptions sDKOptions) {
        if (sDKOptions == null) {
            return null;
        }
        h hVar = new h();
        hVar.f15077b = sDKOptions.appKey;
        hVar.f15078c = sDKOptions.useAssetServerAddressConfig;
        hVar.d = sDKOptions.sdkStorageRootPath;
        hVar.f = sDKOptions.preloadAttach;
        hVar.g = sDKOptions.thumbnailSize;
        hVar.h = sDKOptions.sessionReadAck;
        hVar.i = sDKOptions.improveSDKProcessPriority;
        hVar.j = sDKOptions.serverConfig;
        hVar.k = sDKOptions.preLoadServers;
        hVar.l = sDKOptions.teamNotificationMessageMarkUnread;
        hVar.m = sDKOptions.useXLog;
        hVar.n = sDKOptions.animatedImageThumbnailEnabled;
        hVar.o = sDKOptions.asyncInitSDK;
        hVar.p = sDKOptions.reducedIM;
        hVar.q = sDKOptions.checkManifestConfig;
        hVar.r = sDKOptions.mixPushConfig;
        hVar.s = sDKOptions.enableBackOffReconnectStrategy;
        hVar.t = sDKOptions.enableLBSOptimize;
        hVar.u = sDKOptions.enableTeamMsgAck;
        hVar.v = sDKOptions.shouldConsiderRevokedMessageUnreadCount;
        hVar.x = sDKOptions.loginCustomTag;
        hVar.y = sDKOptions.disableAwake;
        hVar.z = sDKOptions.fetchServerTimeInterval;
        hVar.A = sDKOptions.reportImLog;
        hVar.B = sDKOptions.customPushContentType;
        hVar.C = sDKOptions.notifyStickTopSession;
        hVar.D = sDKOptions.enableForegroundService;
        hVar.E = sDKOptions.cdnRequestDataInterval;
        hVar.F = sDKOptions.rollbackSQLCipher;
        hVar.G = sDKOptions.coreProcessStartTimeout;
        hVar.H = sDKOptions.clearTimeTagAtBeginning;
        hVar.I = sDKOptions.enableDatabaseBackup;
        hVar.J = sDKOptions.captureDeviceInfoConfig;
        hVar.K = sDKOptions.secondTimeoutForSendMessage;
        hVar.L = sDKOptions.flutterSdkVersion;
        hVar.M = sDKOptions.enableLoseConnection;
        return hVar;
    }

    @Nullable
    public static SDKOptions a(h hVar) {
        if (hVar == null) {
            return null;
        }
        SDKOptions sDKOptions = new SDKOptions();
        sDKOptions.appKey = hVar.f15077b;
        sDKOptions.useAssetServerAddressConfig = hVar.f15078c;
        sDKOptions.sdkStorageRootPath = hVar.d;
        sDKOptions.preloadAttach = hVar.f;
        sDKOptions.thumbnailSize = hVar.g;
        sDKOptions.sessionReadAck = hVar.h;
        sDKOptions.improveSDKProcessPriority = hVar.i;
        sDKOptions.serverConfig = hVar.j;
        sDKOptions.preLoadServers = hVar.k;
        sDKOptions.teamNotificationMessageMarkUnread = hVar.l;
        sDKOptions.useXLog = hVar.m;
        sDKOptions.animatedImageThumbnailEnabled = hVar.n;
        sDKOptions.asyncInitSDK = hVar.o;
        sDKOptions.reducedIM = hVar.p;
        sDKOptions.checkManifestConfig = hVar.q;
        sDKOptions.mixPushConfig = hVar.r;
        sDKOptions.enableBackOffReconnectStrategy = hVar.s;
        sDKOptions.enableLBSOptimize = hVar.t;
        sDKOptions.enableTeamMsgAck = hVar.u;
        sDKOptions.shouldConsiderRevokedMessageUnreadCount = hVar.v;
        sDKOptions.loginCustomTag = hVar.x;
        sDKOptions.disableAwake = hVar.y;
        sDKOptions.fetchServerTimeInterval = hVar.z;
        sDKOptions.reportImLog = hVar.A;
        sDKOptions.customPushContentType = hVar.B;
        sDKOptions.notifyStickTopSession = hVar.C;
        sDKOptions.enableForegroundService = hVar.D;
        sDKOptions.cdnRequestDataInterval = hVar.E;
        sDKOptions.rollbackSQLCipher = hVar.F;
        sDKOptions.coreProcessStartTimeout = hVar.G;
        sDKOptions.clearTimeTagAtBeginning = hVar.H;
        sDKOptions.enableDatabaseBackup = hVar.I;
        sDKOptions.captureDeviceInfoConfig = hVar.J;
        sDKOptions.secondTimeoutForSendMessage = hVar.K;
        sDKOptions.flutterSdkVersion = hVar.L;
        sDKOptions.enableLoseConnection = hVar.M;
        return sDKOptions;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("app_key", this.f15077b);
            jSONObject.putOpt("use_asset_server_address_config", Boolean.valueOf(this.f15078c));
            jSONObject.putOpt("sdk_storage_root_path", this.d);
            jSONObject.putOpt("database_encrypt_key", this.e);
            jSONObject.putOpt("preload_attach", Boolean.valueOf(this.f));
            jSONObject.putOpt("thumbnail_size", Integer.valueOf(this.g));
            jSONObject.putOpt("session_read_ack", Boolean.valueOf(this.h));
            jSONObject.putOpt("improve_sdk_process_priority", Boolean.valueOf(this.i));
            ServerAddresses serverAddresses = this.j;
            JSONObject json = null;
            jSONObject.putOpt("server_config", serverAddresses == null ? null : serverAddresses.toJson());
            jSONObject.putOpt("pre_load_servers", Boolean.valueOf(this.k));
            jSONObject.putOpt("team_notification_message_mark_unread", Boolean.valueOf(this.l));
            jSONObject.putOpt("use_x_log", Boolean.valueOf(this.m));
            jSONObject.putOpt("animated_image_thumbnail_enabled", Boolean.valueOf(this.n));
            jSONObject.putOpt("async_init_sdk", Boolean.valueOf(this.o));
            jSONObject.putOpt("reduced_im", Boolean.valueOf(this.p));
            jSONObject.putOpt("check_manifest_config", Boolean.valueOf(this.q));
            MixPushConfig mixPushConfig = this.r;
            jSONObject.putOpt("mix_push_config", mixPushConfig == null ? null : mixPushConfig.toJson());
            jSONObject.putOpt("enable_back_off_reconnect_strategy", Boolean.valueOf(this.s));
            jSONObject.putOpt("enable_lbs_optimize", Boolean.valueOf(this.t));
            jSONObject.putOpt("enable_team_msg_ack", Boolean.valueOf(this.u));
            jSONObject.putOpt("should_consider_revoked_message_unread_count", Boolean.valueOf(this.v));
            jSONObject.putOpt("use_nt_server", Boolean.valueOf(this.w));
            jSONObject.putOpt("login_custom_tag", this.x);
            jSONObject.putOpt("disable_awake", Boolean.valueOf(this.y));
            jSONObject.putOpt("fetch_server_time_interval", Long.valueOf(this.z));
            jSONObject.putOpt("report_im_log", Boolean.valueOf(this.A));
            jSONObject.putOpt("custom_push_content_type", this.B);
            jSONObject.putOpt("notify_stick_top_session", Boolean.valueOf(this.C));
            jSONObject.putOpt("enable_foreground_service", Boolean.valueOf(this.D));
            jSONObject.putOpt("cdn_request_data_interval", Integer.valueOf(this.E));
            jSONObject.putOpt("rollback_sql_cipher", Boolean.valueOf(this.F));
            jSONObject.putOpt("core_process_start_timeout", Integer.valueOf(this.G));
            jSONObject.putOpt("clear_time_tag_at_beginning", Boolean.valueOf(this.H));
            jSONObject.putOpt("enable_database_backup", Boolean.valueOf(this.I));
            CaptureDeviceInfoConfig captureDeviceInfoConfig = this.J;
            jSONObject.putOpt("capture_device_info_config", captureDeviceInfoConfig == null ? null : captureDeviceInfoConfig.toJson());
            SecondTimeoutConfig secondTimeoutConfig = this.K;
            if (secondTimeoutConfig != null) {
                json = secondTimeoutConfig.toJson();
            }
            jSONObject.putOpt("second_timeout_for_send_message", json);
            jSONObject.putOpt("flutter_sdk_version", this.L);
            jSONObject.putOpt("enable_lose_connection", Boolean.valueOf(this.M));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Nullable
    public static h a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        h hVar = new h();
        hVar.f15077b = jSONObject.optString("app_key", null);
        hVar.f15078c = jSONObject.optBoolean("use_asset_server_address_config", false);
        hVar.d = jSONObject.optString("sdk_storage_root_path", null);
        hVar.e = jSONObject.optString("database_encrypt_key", null);
        hVar.f = jSONObject.optBoolean("preload_attach", true);
        hVar.g = jSONObject.optInt("thumbnail_size", 350);
        hVar.h = jSONObject.optBoolean("session_read_ack", false);
        hVar.i = jSONObject.optBoolean("improve_sdk_process_priority", true);
        hVar.j = ServerAddresses.fromJson(jSONObject.optJSONObject("server_config"));
        hVar.k = jSONObject.optBoolean("pre_load_servers", true);
        hVar.l = jSONObject.optBoolean("team_notification_message_mark_unread", false);
        hVar.m = jSONObject.optBoolean("use_x_log", false);
        hVar.n = jSONObject.optBoolean("animated_image_thumbnail_enabled", false);
        hVar.o = jSONObject.optBoolean("async_init_sdk", false);
        hVar.p = jSONObject.optBoolean("reduced_im", false);
        hVar.q = jSONObject.optBoolean("check_manifest_config", false);
        hVar.r = MixPushConfig.fromJson(jSONObject.optJSONObject("mix_push_config"));
        hVar.s = jSONObject.optBoolean("enable_back_off_reconnect_strategy", true);
        hVar.t = jSONObject.optBoolean("enable_lbs_optimize", true);
        hVar.u = jSONObject.optBoolean("enable_team_msg_ack", false);
        hVar.v = jSONObject.optBoolean("should_consider_revoked_message_unread_count", false);
        hVar.w = jSONObject.optBoolean("use_nt_server", true);
        hVar.x = jSONObject.optString("login_custom_tag", null);
        hVar.y = jSONObject.optBoolean("disable_awake", false);
        hVar.z = jSONObject.optLong("fetch_server_time_interval", 2000L);
        hVar.A = jSONObject.optBoolean("report_im_log", false);
        hVar.B = jSONObject.optString("custom_push_content_type", "");
        hVar.C = jSONObject.optBoolean("notify_stick_top_session", false);
        hVar.D = jSONObject.optBoolean("enable_foreground_service", false);
        hVar.E = jSONObject.optInt("cdn_request_data_interval", 3000);
        hVar.F = jSONObject.optBoolean("rollback_sql_cipher", false);
        hVar.G = jSONObject.optInt("core_process_start_timeout", -1);
        hVar.H = jSONObject.optBoolean("clear_time_tag_at_beginning", false);
        hVar.I = jSONObject.optBoolean("enable_database_backup", false);
        hVar.J = CaptureDeviceInfoConfig.fromJson(jSONObject.optJSONObject("capture_device_info_config"));
        hVar.K = SecondTimeoutConfig.fromJson(jSONObject.optJSONObject("second_timeout_for_send_message"));
        hVar.L = jSONObject.optString("flutter_sdk_version");
        hVar.M = jSONObject.optBoolean("enable_lose_connection");
        return hVar;
    }
}
