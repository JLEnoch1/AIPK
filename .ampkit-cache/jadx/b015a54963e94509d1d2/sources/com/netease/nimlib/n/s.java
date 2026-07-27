package com.netease.nimlib.n;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.SecondTimeoutConfig;
import com.netease.nimlib.sdk.ServerAddresses;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.netease.nimlib.sdk.msg.model.CaptureDeviceInfoConfig;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f15645a = com.netease.nimlib.c.b.a.c().a("event_thread");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.n.e.e f15646b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final s f15647a = new s();
    }

    public static s a() {
        return a.f15647a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        try {
            com.netease.nimlib.n.e.e eVar = new com.netease.nimlib.n.e.e();
            eVar.a(com.netease.nimlib.c.n());
            eVar.b(com.netease.nimlib.n.f.a.a());
            eVar.a(str);
            eVar.c("manual_login");
            eVar.d(w.b());
            eVar.a(c(eVar));
            this.f15646b = eVar;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UILoginEventManager", "startTrackLoginEvent Exception", th);
        }
    }

    private long c(@NonNull com.netease.nimlib.n.e.e eVar) {
        return com.netease.nimlib.n.f.a.a(eVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.netease.nimlib.n.e.e eVar) {
        try {
            if (eVar.t()) {
                b(eVar);
                com.netease.nimlib.apm.a.a("login", (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) eVar);
            } else {
                com.netease.nimlib.apm.a.a(this.f15646b, eVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UILoginEventManager", "receivePushLoginEvent Exception", th);
        }
    }

    public void a(final String str) {
        this.f15645a.post(new Runnable() { // from class: kg5
            @Override // java.lang.Runnable
            public final void run() {
                this.f23358a.b(str);
            }
        });
    }

    public void a(final String str, final String str2) {
        this.f15645a.post(new Runnable() { // from class: lg5
            @Override // java.lang.Runnable
            public final void run() {
                this.f23912a.b(str, str2);
            }
        });
    }

    public void a(final com.netease.nimlib.n.c.i iVar) {
        if (iVar == null) {
            return;
        }
        this.f15645a.post(new Runnable() { // from class: jg5
            @Override // java.lang.Runnable
            public final void run() {
                this.f23079a.b(iVar);
            }
        });
    }

    public void a(final com.netease.nimlib.n.e.e eVar) {
        if (eVar == null) {
            return;
        }
        this.f15645a.post(new Runnable() { // from class: hg5
            @Override // java.lang.Runnable
            public final void run() {
                this.f21863a.d(eVar);
            }
        });
    }

    private void a(com.netease.nimlib.n.e.e eVar, int i) {
        if (eVar == null) {
            return;
        }
        try {
            com.netease.nimlib.n.c.i iVarG = com.netease.nimlib.n.c.i.g();
            iVarG.a(i == 200);
            iVarG.a(i);
            if (com.netease.nimlib.c.n()) {
                iVarG.c("26_2");
            } else {
                iVarG.c("2_2");
            }
            if (i != 200) {
                Context contextB = com.netease.nimlib.c.b();
                if (contextB != null) {
                    iVarG.d(String.format("UI Process login response error, isNetAvailable: %s isNetworkConnected: %s", Boolean.valueOf(com.netease.nimlib.o.p.b(contextB)), Boolean.valueOf(com.netease.nimlib.network.f.a(contextB))));
                } else {
                    iVarG.d("UI Process login response error, context is null");
                }
            }
            iVarG.b("protocol");
            iVarG.a(eVar.c());
            iVarG.b(c(eVar));
            List<com.netease.nimlib.n.c.i> listM = eVar.m();
            if (com.netease.nimlib.o.f.d((Collection) listM)) {
                for (com.netease.nimlib.n.c.i iVar : listM) {
                    if (TextUtils.equals(iVar.e(), "protocol")) {
                        com.netease.nimlib.log.c.b.a.e("UILoginEventManager", String.format("loginResponse skip as exist old %s new %s", iVar, iVarG));
                        return;
                    }
                }
            }
            com.netease.nimlib.apm.a.a(eVar, iVarG);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UILoginEventManager", "loginResponseFailed Exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, String str2) {
        try {
            if (Objects.equals(str, str2)) {
                return;
            }
            com.netease.nimlib.apm.a.a(this.f15646b, com.netease.nimlib.n.c.i.a(0, "switch_key", str, "currentAppKey = " + str2 + ",oldAppKey = " + str, 0L, true));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UILoginEventManager", "updateSwitchKey Exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.netease.nimlib.n.c.i iVar) {
        try {
            com.netease.nimlib.apm.a.a(this.f15646b, iVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UILoginEventManager", "receivePushEventExtension Exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i) {
        com.netease.nimlib.n.e.e eVar = this.f15646b;
        this.f15646b = null;
        boolean z = i == 200;
        if (eVar == null) {
            return;
        }
        try {
            eVar.c(z);
            eVar.b(c(eVar));
            a(eVar, i);
            b(eVar);
            com.netease.nimlib.apm.a.a("login", (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) eVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UILoginEventManager", "stopTrackLoginEvent Exception", th);
        }
    }

    private void b(com.netease.nimlib.n.e.e eVar) {
        if (eVar == null) {
            return;
        }
        if (com.netease.nimlib.c.l()) {
            com.netease.nimlib.apm.a.a(eVar, com.netease.nimlib.n.c.i.a(0, "lazy_init", null, "lazy init", 0L, true));
        }
        com.netease.nimlib.apm.a.a(eVar, com.netease.nimlib.n.c.i.a(0, "conf_init", null, b(), 0L, true));
    }

    public void a(final int i) {
        this.f15645a.post(new Runnable() { // from class: ig5
            @Override // java.lang.Runnable
            public final void run() {
                this.f22223a.b(i);
            }
        });
    }

    private String b() {
        SDKOptions sDKOptionsF = com.netease.nimlib.c.f();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("app_key", sDKOptionsF.appKey);
            jSONObject.putOpt("use_asset_server_address_config", Boolean.valueOf(sDKOptionsF.useAssetServerAddressConfig));
            jSONObject.putOpt("sdk_storage_root_path", sDKOptionsF.sdkStorageRootPath);
            jSONObject.putOpt("database_encrypt_key", com.netease.nimlib.log.b.a.a(sDKOptionsF.databaseEncryptKey));
            jSONObject.putOpt("preload_attach", Boolean.valueOf(sDKOptionsF.preloadAttach));
            jSONObject.putOpt("thumbnail_size", Integer.valueOf(sDKOptionsF.thumbnailSize));
            jSONObject.putOpt("session_read_ack", Boolean.valueOf(sDKOptionsF.sessionReadAck));
            jSONObject.putOpt("improve_sdk_process_priority", Boolean.valueOf(sDKOptionsF.improveSDKProcessPriority));
            ServerAddresses serverAddresses = sDKOptionsF.serverConfig;
            JSONObject json = null;
            jSONObject.putOpt("server_config", serverAddresses == null ? null : serverAddresses.toJson());
            jSONObject.putOpt("pre_load_servers", Boolean.valueOf(sDKOptionsF.preLoadServers));
            jSONObject.putOpt("team_notification_message_mark_unread", Boolean.valueOf(sDKOptionsF.teamNotificationMessageMarkUnread));
            jSONObject.putOpt("use_x_log", Boolean.valueOf(sDKOptionsF.useXLog));
            jSONObject.putOpt("animated_image_thumbnail_enabled", Boolean.valueOf(sDKOptionsF.animatedImageThumbnailEnabled));
            jSONObject.putOpt("async_init_sdk", Boolean.valueOf(sDKOptionsF.asyncInitSDK));
            jSONObject.putOpt("reduced_im", Boolean.valueOf(sDKOptionsF.reducedIM));
            jSONObject.putOpt("check_manifest_config", Boolean.valueOf(sDKOptionsF.checkManifestConfig));
            MixPushConfig mixPushConfig = sDKOptionsF.mixPushConfig;
            jSONObject.putOpt("mix_push_config", mixPushConfig == null ? null : mixPushConfig.toJson());
            jSONObject.putOpt("enable_back_off_reconnect_strategy", Boolean.valueOf(sDKOptionsF.enableBackOffReconnectStrategy));
            jSONObject.putOpt("enable_lbs_optimize", Boolean.valueOf(sDKOptionsF.enableLBSOptimize));
            jSONObject.putOpt("enable_team_msg_ack", Boolean.valueOf(sDKOptionsF.enableTeamMsgAck));
            jSONObject.putOpt("should_consider_revoked_message_unread_count", Boolean.valueOf(sDKOptionsF.shouldConsiderRevokedMessageUnreadCount));
            jSONObject.putOpt("use_nt_server", Boolean.valueOf(sDKOptionsF.useNtServer));
            jSONObject.putOpt("login_custom_tag", sDKOptionsF.loginCustomTag);
            jSONObject.putOpt("disable_awake", Boolean.valueOf(sDKOptionsF.disableAwake));
            jSONObject.putOpt("fetch_server_time_interval", Long.valueOf(sDKOptionsF.fetchServerTimeInterval));
            jSONObject.putOpt("report_im_log", Boolean.valueOf(sDKOptionsF.reportImLog));
            jSONObject.putOpt("custom_push_content_type", sDKOptionsF.customPushContentType);
            jSONObject.putOpt("notify_stick_top_session", Boolean.valueOf(sDKOptionsF.notifyStickTopSession));
            jSONObject.putOpt("enable_foreground_service", Boolean.valueOf(sDKOptionsF.enableForegroundService));
            jSONObject.putOpt("cdn_request_data_interval", Integer.valueOf(sDKOptionsF.cdnRequestDataInterval));
            jSONObject.putOpt("rollback_sql_cipher", Boolean.valueOf(sDKOptionsF.rollbackSQLCipher));
            jSONObject.putOpt("core_process_start_timeout", Integer.valueOf(sDKOptionsF.coreProcessStartTimeout));
            jSONObject.putOpt("clear_time_tag_at_beginning", Boolean.valueOf(sDKOptionsF.clearTimeTagAtBeginning));
            jSONObject.putOpt("enable_database_backup", Boolean.valueOf(sDKOptionsF.enableDatabaseBackup));
            CaptureDeviceInfoConfig captureDeviceInfoConfig = sDKOptionsF.captureDeviceInfoConfig;
            jSONObject.putOpt("capture_device_info_config", captureDeviceInfoConfig == null ? null : captureDeviceInfoConfig.toJson());
            SecondTimeoutConfig secondTimeoutConfig = sDKOptionsF.secondTimeoutForSendMessage;
            if (secondTimeoutConfig != null) {
                json = secondTimeoutConfig.toJson();
            }
            jSONObject.putOpt("second_timeout_for_send_message", json);
            jSONObject.putOpt("flutter_sdk_version", sDKOptionsF.flutterSdkVersion);
            jSONObject.putOpt("enable_lose_connection", Boolean.valueOf(sDKOptionsF.enableLoseConnection));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UILoginEventManager", "getSDKOptionsJson Exception", th);
        }
        return jSONObject.toString();
    }
}
