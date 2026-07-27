package io.flutter.plugins;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import br.com.keyboard_utils.KeyboardUtilsPlugin;
import cn.gov.zcy.flutter.plugins.face_collection.FaceCollectionPlugin;
import com.baidu.bmfmap.FlutterBmfmapPlugin;
import com.baidu.flutter_bmflocation.FlutterBmflocationPlugin;
import com.baidu.mapapi.base.FlutterBmfbasePlugin;
import com.baidu.mapapi.search.FlutterBmfsearchPlugin;
import com.baseflow.permissionhandler.m;
import com.builttoroam.flutter_device_calendar.FlutterDeviceCalendarPlugin;
import com.example.config.ConfigPlugin;
import com.netease.nimflutter.NimCorePlugin;
import com.netease.yunxin.alog.yunxin_alog.FlutterAlogPlugin;
import com.whelksoft.flutter_native_timezone.FlutterNativeTimezonePlugin;
import com.zcy.mobile.flutter_scan_code.FlutterScanCodePlugin;
import defpackage.ab4;
import defpackage.bi4;
import defpackage.c01;
import defpackage.ci;
import defpackage.d01;
import defpackage.e01;
import defpackage.ei;
import defpackage.ek;
import defpackage.f11;
import defpackage.fu2;
import defpackage.g11;
import defpackage.h01;
import defpackage.ii1;
import defpackage.io3;
import defpackage.j01;
import defpackage.jz1;
import defpackage.kx3;
import defpackage.le;
import defpackage.lx3;
import defpackage.ns;
import defpackage.o01;
import defpackage.o5;
import defpackage.o64;
import defpackage.ob1;
import defpackage.op2;
import defpackage.p44;
import defpackage.pb1;
import defpackage.qr;
import defpackage.r01;
import defpackage.r91;
import defpackage.rb;
import defpackage.sb;
import defpackage.v91;
import defpackage.vi1;
import defpackage.x01;
import defpackage.x74;
import defpackage.y01;
import defpackage.z01;
import dev.flutter.packages.file_selector_android.a;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.shim.ShimPluginRegistry;
import io.flutter.plugins.camera.CameraPlugin;
import io.flutter.plugins.connectivity.ConnectivityPlugin;
import io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin;
import io.flutter.plugins.imagepicker.ImagePickerPlugin;
import io.flutter.plugins.pathprovider.PathProviderPlugin;
import io.flutter.plugins.share.SharePlugin;
import io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin;
import io.flutter.plugins.urllauncher.UrlLauncherPlugin;
import io.flutter.plugins.videoplayer.VideoPlayerPlugin;
import io.flutter.plugins.webviewflutter.WebViewFlutterPlugin;
import io.sentry.flutter.SentryFlutterPlugin;
import xyz.luan.audioplayers.AudioplayersPlugin;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class GeneratedPluginRegistrant {
    private static final String TAG = "GeneratedPluginRegistrant";

    public static void registerWith(@NonNull FlutterEngine flutterEngine) {
        ShimPluginRegistry shimPluginRegistry = new ShimPluginRegistry(flutterEngine);
        try {
            flutterEngine.getPlugins().add(new o5());
        } catch (Exception e) {
            Log.e(TAG, "Error registering plugin advertise, com.zcy.mobile.advertise.AdvertisePlugin", e);
        }
        try {
            flutterEngine.getPlugins().add(new rb());
        } catch (Exception e2) {
            Log.e(TAG, "Error registering plugin app_barcode_scanner_plugin, com.example.app_barcode_scanner_plugin.AppBarcodeScannerPlugin", e2);
        }
        try {
            flutterEngine.getPlugins().add(new sb());
        } catch (Exception e3) {
            Log.e(TAG, "Error registering plugin app_base, com.example.app_base.AppBasePlugin", e3);
        }
        try {
            flutterEngine.getPlugins().add(new h01());
        } catch (Exception e4) {
            Log.e(TAG, "Error registering plugin app_file_picker_plugin, com.zcy.android.lib.filepicker.FlutterFilePickerPlugin", e4);
        }
        try {
            flutterEngine.getPlugins().add(new le());
        } catch (Exception e5) {
            Log.e(TAG, "Error registering plugin app_zc_image_picker_plugin, com.example.app_zc_image_picker_plugin.AppZcImagePickerPlugin", e5);
        }
        try {
            flutterEngine.getPlugins().add(new ci());
        } catch (Exception e6) {
            Log.e(TAG, "Error registering plugin audio_session, com.ryanheise.audio_session.AudioSessionPlugin", e6);
        }
        try {
            flutterEngine.getPlugins().add(new ei());
        } catch (Exception e7) {
            Log.e(TAG, "Error registering plugin audio_waveforms, com.simform.audio_waveforms.AudioWaveformsPlugin", e7);
        }
        try {
            flutterEngine.getPlugins().add(new AudioplayersPlugin());
        } catch (Exception e8) {
            Log.e(TAG, "Error registering plugin audioplayers_android, xyz.luan.audioplayers.AudioplayersPlugin", e8);
        }
        try {
            flutterEngine.getPlugins().add(new ek());
        } catch (Exception e9) {
            Log.e(TAG, "Error registering plugin barcode_scan2, de.mintware.barcode_scan.BarcodeScanPlugin", e9);
        }
        try {
            flutterEngine.getPlugins().add(new qr());
        } catch (Exception e10) {
            Log.e(TAG, "Error registering plugin ca_core_huixin, com.zcy.mobile_ca.ca_core_huixin.CaCoreHuixinPlugin", e10);
        }
        try {
            flutterEngine.getPlugins().add(new ns());
        } catch (Exception e11) {
            Log.e(TAG, "Error registering plugin cached_video_player, com.lazyarts.vikram.cached_video_player.CachedVideoPlayerPlugin", e11);
        }
        try {
            flutterEngine.getPlugins().add(new CameraPlugin());
        } catch (Exception e12) {
            Log.e(TAG, "Error registering plugin camera_android, io.flutter.plugins.camera.CameraPlugin", e12);
        }
        try {
            flutterEngine.getPlugins().add(new ConfigPlugin());
        } catch (Exception e13) {
            Log.e(TAG, "Error registering plugin config, com.example.config.ConfigPlugin", e13);
        }
        try {
            flutterEngine.getPlugins().add(new ConnectivityPlugin());
        } catch (Exception e14) {
            Log.e(TAG, "Error registering plugin connectivity, io.flutter.plugins.connectivity.ConnectivityPlugin", e14);
        }
        try {
            flutterEngine.getPlugins().add(new FaceCollectionPlugin());
        } catch (Exception e15) {
            Log.e(TAG, "Error registering plugin face_collection, cn.gov.zcy.flutter.plugins.face_collection.FaceCollectionPlugin", e15);
        }
        try {
            flutterEngine.getPlugins().add(new a());
        } catch (Exception e16) {
            Log.e(TAG, "Error registering plugin file_selector_android, dev.flutter.packages.file_selector_android.FileSelectorAndroidPlugin", e16);
        }
        try {
            flutterEngine.getPlugins().add(new c01());
        } catch (Exception e17) {
            Log.e(TAG, "Error registering plugin flutter_app_badger, fr.g123k.flutterappbadger.FlutterAppBadgerPlugin", e17);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterBmfbasePlugin());
        } catch (Exception e18) {
            Log.e(TAG, "Error registering plugin flutter_baidu_mapapi_base, com.baidu.mapapi.base.FlutterBmfbasePlugin", e18);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterBmfmapPlugin());
        } catch (Exception e19) {
            Log.e(TAG, "Error registering plugin flutter_baidu_mapapi_map, com.baidu.bmfmap.FlutterBmfmapPlugin", e19);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterBmfsearchPlugin());
        } catch (Exception e20) {
            Log.e(TAG, "Error registering plugin flutter_baidu_mapapi_search, com.baidu.mapapi.search.FlutterBmfsearchPlugin", e20);
        }
        try {
            flutterEngine.getPlugins().add(new d01());
        } catch (Exception e21) {
            Log.e(TAG, "Error registering plugin flutter_biometric_management, com.zcy.org.flutter_biometric_management.FlutterBiometricManagementPlugin", e21);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterBmflocationPlugin());
        } catch (Exception e22) {
            Log.e(TAG, "Error registering plugin flutter_bmflocation, com.baidu.flutter_bmflocation.FlutterBmflocationPlugin", e22);
        }
        try {
            flutterEngine.getPlugins().add(new e01());
        } catch (Exception e23) {
            Log.e(TAG, "Error registering plugin flutter_cache_path, cn.zcygov.path.flutter_cache_path.FlutterCachePathPlugin", e23);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterDeviceCalendarPlugin());
        } catch (Exception e24) {
            Log.e(TAG, "Error registering plugin flutter_device_calendar, com.builttoroam.flutter_device_calendar.FlutterDeviceCalendarPlugin", e24);
        }
        try {
            flutterEngine.getPlugins().add(new j01());
        } catch (Exception e25) {
            Log.e(TAG, "Error registering plugin flutter_icmp_ping, com.zuvola.flutter_icmp_ping.FlutterIcmpPingPlugin", e25);
        }
        try {
            flutterEngine.getPlugins().add(new ii1());
        } catch (Exception e26) {
            Log.e(TAG, "Error registering plugin flutter_image_compress_common, com.fluttercandies.flutter_image_compress.ImageCompressPlugin", e26);
        }
        try {
            flutterEngine.getPlugins().add(new o01());
        } catch (Exception e27) {
            Log.e(TAG, "Error registering plugin flutter_install_app_plugin, com.zaihui.flutter_install_app_plugin.FlutterInstallAppPlugin", e27);
        }
        try {
            flutterEngine.getPlugins().add(new r01());
        } catch (Exception e28) {
            Log.e(TAG, "Error registering plugin flutter_keyboard_visibility, com.jrai.flutter_keyboard_visibility.FlutterKeyboardVisibilityPlugin", e28);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterNativeTimezonePlugin());
        } catch (Exception e29) {
            Log.e(TAG, "Error registering plugin flutter_native_timezone, com.whelksoft.flutter_native_timezone.FlutterNativeTimezonePlugin", e29);
        }
        try {
            jz1.e(shimPluginRegistry.registrarFor("com.zcy.gov.log.LogPlugin"));
        } catch (Exception e30) {
            Log.e(TAG, "Error registering plugin flutter_new_log, com.zcy.gov.log.LogPlugin", e30);
        }
        try {
            flutterEngine.getPlugins().add(new x01());
        } catch (Exception e31) {
            Log.e(TAG, "Error registering plugin flutter_official_webview, com.example.flutter_official_webview.FlutterOfficialWebviewPlugin", e31);
        }
        try {
            flutterEngine.getPlugins().add(new y01());
        } catch (Exception e32) {
            Log.e(TAG, "Error registering plugin flutter_offline_package, com.example.flutter_offline_package.FlutterOfflinePackagePlugin", e32);
        }
        try {
            z01.f(shimPluginRegistry.registrarFor("pt.tribeiro.flutter_pdf_viewer.FlutterPluginPdfViewerPlugin"));
        } catch (Exception e33) {
            Log.e(TAG, "Error registering plugin flutter_pdf_viewer, pt.tribeiro.flutter_pdf_viewer.FlutterPluginPdfViewerPlugin", e33);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAndroidLifecyclePlugin());
        } catch (Exception e34) {
            Log.e(TAG, "Error registering plugin flutter_plugin_android_lifecycle, io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin", e34);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterScanCodePlugin());
        } catch (Exception e35) {
            Log.e(TAG, "Error registering plugin flutter_scan_code, com.zcy.mobile.flutter_scan_code.FlutterScanCodePlugin", e35);
        }
        try {
            flutterEngine.getPlugins().add(new f11());
        } catch (Exception e36) {
            Log.e(TAG, "Error registering plugin flutter_toast, io.github.ponnamkarthik.toast.flutter_toast.FlutterToastPlugin", e36);
        }
        try {
            flutterEngine.getPlugins().add(new o64());
        } catch (Exception e37) {
            Log.e(TAG, "Error registering plugin flutter_vibrate, flutter.plugins.vibrate.VibratePlugin", e37);
        }
        try {
            flutterEngine.getPlugins().add(new g11());
        } catch (Exception e38) {
            Log.e(TAG, "Error registering plugin flutter_video_info, com.example.flutter_video_info.FlutterVideoInfoPlugin", e38);
        }
        try {
            flutterEngine.getPlugins().add(new r91());
        } catch (Exception e39) {
            Log.e(TAG, "Error registering plugin geocoding, com.baseflow.geocoding.GeocodingPlugin", e39);
        }
        try {
            flutterEngine.getPlugins().add(new v91());
        } catch (Exception e40) {
            Log.e(TAG, "Error registering plugin geolocator_android, com.baseflow.geolocator.GeolocatorPlugin", e40);
        }
        try {
            flutterEngine.getPlugins().add(new ob1());
        } catch (Exception e41) {
            Log.e(TAG, "Error registering plugin google_mlkit_barcode_scanning, com.google_mlkit_barcode_scanning.GoogleMlKitBarcodeScanningPlugin", e41);
        }
        try {
            flutterEngine.getPlugins().add(new pb1());
        } catch (Exception e42) {
            Log.e(TAG, "Error registering plugin google_mlkit_commons, com.google_mlkit_commons.GoogleMlKitCommonsPlugin", e42);
        }
        try {
            flutterEngine.getPlugins().add(new vi1());
        } catch (Exception e43) {
            Log.e(TAG, "Error registering plugin image_gallery_saver, com.example.imagegallerysaver.ImageGallerySaverPlugin", e43);
        }
        try {
            flutterEngine.getPlugins().add(new ImagePickerPlugin());
        } catch (Exception e44) {
            Log.e(TAG, "Error registering plugin image_picker_android, io.flutter.plugins.imagepicker.ImagePickerPlugin", e44);
        }
        try {
            flutterEngine.getPlugins().add(new KeyboardUtilsPlugin());
        } catch (Exception e45) {
            Log.e(TAG, "Error registering plugin keyboard_utils, br.com.keyboard_utils.KeyboardUtilsPlugin", e45);
        }
        try {
            flutterEngine.getPlugins().add(new NimCorePlugin());
        } catch (Exception e46) {
            Log.e(TAG, "Error registering plugin nim_core, com.netease.nimflutter.NimCorePlugin", e46);
        }
        try {
            flutterEngine.getPlugins().add(new op2());
        } catch (Exception e47) {
            Log.e(TAG, "Error registering plugin package_info_plus, dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin", e47);
        }
        try {
            flutterEngine.getPlugins().add(new PathProviderPlugin());
        } catch (Exception e48) {
            Log.e(TAG, "Error registering plugin path_provider_android, io.flutter.plugins.pathprovider.PathProviderPlugin", e48);
        }
        try {
            flutterEngine.getPlugins().add(new m());
        } catch (Exception e49) {
            Log.e(TAG, "Error registering plugin permission_handler, com.baseflow.permissionhandler.PermissionHandlerPlugin", e49);
        }
        try {
            flutterEngine.getPlugins().add(new fu2());
        } catch (Exception e50) {
            Log.e(TAG, "Error registering plugin photo_manager, com.fluttercandies.photo_manager.PhotoManagerPlugin", e50);
        }
        try {
            flutterEngine.getPlugins().add(new SentryFlutterPlugin());
        } catch (Exception e51) {
            Log.e(TAG, "Error registering plugin sentry_flutter, io.sentry.flutter.SentryFlutterPlugin", e51);
        }
        try {
            flutterEngine.getPlugins().add(new SharePlugin());
        } catch (Exception e52) {
            Log.e(TAG, "Error registering plugin share, io.flutter.plugins.share.SharePlugin", e52);
        }
        try {
            flutterEngine.getPlugins().add(new SharedPreferencesPlugin());
        } catch (Exception e53) {
            Log.e(TAG, "Error registering plugin shared_preferences_android, io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", e53);
        }
        try {
            flutterEngine.getPlugins().add(new io3());
        } catch (Exception e54) {
            Log.e(TAG, "Error registering plugin sqflite, com.tekartik.sqflite.SqflitePlugin", e54);
        }
        try {
            flutterEngine.getPlugins().add(new kx3());
        } catch (Exception e55) {
            Log.e(TAG, "Error registering plugin tide_device_data, com.zcy.mobile.tide_device_data.TideDeviceDataPlugin", e55);
        }
        try {
            flutterEngine.getPlugins().add(new lx3());
        } catch (Exception e56) {
            Log.e(TAG, "Error registering plugin tide_fps_data, com.zcy.mobile.tide_fps_data.tide_fps_data.TideFpsDataPlugin", e56);
        }
        try {
            flutterEngine.getPlugins().add(new p44());
        } catch (Exception e57) {
            Log.e(TAG, "Error registering plugin uri_to_file, in.lazymanstudios.uri_to_file.UriToFilePlugin", e57);
        }
        try {
            flutterEngine.getPlugins().add(new UrlLauncherPlugin());
        } catch (Exception e58) {
            Log.e(TAG, "Error registering plugin url_launcher, io.flutter.plugins.urllauncher.UrlLauncherPlugin", e58);
        }
        try {
            flutterEngine.getPlugins().add(new VideoPlayerPlugin());
        } catch (Exception e59) {
            Log.e(TAG, "Error registering plugin video_player_android, io.flutter.plugins.videoplayer.VideoPlayerPlugin", e59);
        }
        try {
            flutterEngine.getPlugins().add(new x74());
        } catch (Exception e60) {
            Log.e(TAG, "Error registering plugin video_thumbnail, xyz.justsoft.video_thumbnail.VideoThumbnailPlugin", e60);
        }
        try {
            flutterEngine.getPlugins().add(new ab4());
        } catch (Exception e61) {
            Log.e(TAG, "Error registering plugin wakelock, creativemaybeno.wakelock.WakelockPlugin", e61);
        }
        try {
            flutterEngine.getPlugins().add(new WebViewFlutterPlugin());
        } catch (Exception e62) {
            Log.e(TAG, "Error registering plugin webview_flutter_android, io.flutter.plugins.webviewflutter.WebViewFlutterPlugin", e62);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterAlogPlugin());
        } catch (Exception e63) {
            Log.e(TAG, "Error registering plugin yunxin_alog, com.netease.yunxin.alog.yunxin_alog.FlutterAlogPlugin", e63);
        }
        try {
            flutterEngine.getPlugins().add(new bi4());
        } catch (Exception e64) {
            Log.e(TAG, "Error registering plugin zcy_common, com.example.zcy_common.ZcyCommonPlugin", e64);
        }
    }
}
