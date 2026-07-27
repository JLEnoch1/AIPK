package androidx.media2.session;

import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.util.ObjectsCompat;
import androidx.media2.common.ClassVerificationHelper;
import androidx.media2.common.MediaItem;
import androidx.media2.common.MediaMetadata;
import androidx.media2.common.Rating;
import androidx.media2.common.SessionPlayer;
import androidx.media2.common.VideoSize;
import androidx.media2.session.MediaController;
import androidx.media2.session.MediaSession;
import defpackage.gv1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class MediaControllerImplLegacy implements MediaController.MediaControllerImpl {
    private static final int ITEM_NONE = -1;
    private static final long POSITION_DIFF_TOLERANCE = 100;
    static final String SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED = "android.media.session.command.ON_CAPTIONING_ENALBED_CHANGED";
    static final String SESSION_COMMAND_ON_EXTRAS_CHANGED = "android.media.session.command.ON_EXTRAS_CHANGED";

    @GuardedBy("mLock")
    SessionCommandGroup mAllowedCommands;

    @GuardedBy("mLock")
    MediaBrowserCompat mBrowserCompat;

    @GuardedBy("mLock")
    long mBufferedPosition;

    @GuardedBy("mLock")
    int mBufferingState;

    @GuardedBy("mLock")
    boolean mClosed;

    @GuardedBy("mLock")
    boolean mConnected;
    final Context mContext;

    @GuardedBy("mLock")
    MediaControllerCompat mControllerCompat;

    @GuardedBy("mLock")
    ControllerCompatCallback mControllerCompatCallback;

    @GuardedBy("mLock")
    MediaItem mCurrentMediaItem;
    int mCurrentMediaItemIndex;

    @GuardedBy("mLock")
    List<MediaSession.CommandButton> mCustomLayout;
    final Handler mHandler;
    final HandlerThread mHandlerThread;
    MediaController mInstance;
    final Object mLock;

    @GuardedBy("mLock")
    MediaMetadataCompat mMediaMetadataCompat;

    @GuardedBy("mLock")
    private SetMediaUriRequest mPendingSetMediaUriRequest;

    @GuardedBy("mLock")
    MediaController.PlaybackInfo mPlaybackInfo;

    @GuardedBy("mLock")
    PlaybackStateCompat mPlaybackStateCompat;

    @GuardedBy("mLock")
    int mPlayerState;

    @GuardedBy("mLock")
    List<MediaItem> mPlaylist;

    @GuardedBy("mLock")
    MediaMetadata mPlaylistMetadata;
    List<MediaSessionCompat.QueueItem> mQueue;

    @GuardedBy("mLock")
    int mRepeatMode;

    @GuardedBy("mLock")
    int mShuffleMode;

    @GuardedBy("mLock")
    int mSkipToPlaylistIndex;
    final SessionToken mToken;
    private static final String TAG = "MC2ImplLegacy";
    static final boolean DEBUG = Log.isLoggable(TAG, 3);

    private class ConnectionCallback extends MediaBrowserCompat.ConnectionCallback {
        ConnectionCallback() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnected() {
            MediaBrowserCompat browserCompat = MediaControllerImplLegacy.this.getBrowserCompat();
            if (browserCompat != null) {
                MediaControllerImplLegacy.this.connectToSession(browserCompat.getSessionToken());
            } else if (MediaControllerImplLegacy.DEBUG) {
                Log.d(MediaControllerImplLegacy.TAG, "Controller is closed prematually", new IllegalStateException());
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionFailed() {
            MediaControllerImplLegacy.this.close();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionSuspended() {
            MediaControllerImplLegacy.this.close();
        }
    }

    private final class ControllerCompatCallback extends MediaControllerCompat.Callback {
        ControllerCompatCallback() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onAudioInfoChanged(MediaControllerCompat.PlaybackInfo playbackInfo) {
            final MediaController.PlaybackInfo playbackInfo2 = MediaUtils.toPlaybackInfo2(playbackInfo);
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    mediaControllerImplLegacy.mPlaybackInfo = playbackInfo2;
                    mediaControllerImplLegacy.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.14
                        @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                        public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                            controllerCallback.onPlaybackInfoChanged(MediaControllerImplLegacy.this.mInstance, playbackInfo2);
                        }
                    });
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onCaptioningEnabledChanged(final boolean z) {
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    mediaControllerImplLegacy.mInstance.notifyPrimaryControllerCallback(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.15
                        @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                        public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("androidx.media2.argument.CAPTIONING_ENABLED", z);
                            controllerCallback.onCustomCommand(MediaControllerImplLegacy.this.mInstance, new SessionCommand(MediaControllerImplLegacy.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED, null), bundle);
                        }
                    });
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onExtrasChanged(final Bundle bundle) {
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    mediaControllerImplLegacy.mInstance.notifyPrimaryControllerCallback(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.13
                        @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                        public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                            controllerCallback.onCustomCommand(MediaControllerImplLegacy.this.mInstance, new SessionCommand(MediaControllerImplLegacy.SESSION_COMMAND_ON_EXTRAS_CHANGED, null), bundle);
                        }
                    });
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    MediaItem mediaItem = mediaControllerImplLegacy.mCurrentMediaItem;
                    mediaControllerImplLegacy.setCurrentMediaItemLocked(mediaMetadataCompat);
                    MediaControllerImplLegacy mediaControllerImplLegacy2 = MediaControllerImplLegacy.this;
                    final MediaItem mediaItem2 = mediaControllerImplLegacy2.mCurrentMediaItem;
                    if (mediaItem != mediaItem2) {
                        mediaControllerImplLegacy2.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.10
                            @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                            public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                                controllerCallback.onCurrentMediaItemChanged(MediaControllerImplLegacy.this.mInstance, mediaItem2);
                            }
                        });
                    }
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onPlaybackStateChanged(final PlaybackStateCompat playbackStateCompat) {
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    MediaItem mediaItem = mediaControllerImplLegacy.mCurrentMediaItem;
                    PlaybackStateCompat playbackStateCompat2 = mediaControllerImplLegacy.mPlaybackStateCompat;
                    mediaControllerImplLegacy.mPlaybackStateCompat = playbackStateCompat;
                    mediaControllerImplLegacy.mPlayerState = MediaUtils.convertToPlayerState(playbackStateCompat);
                    MediaControllerImplLegacy.this.mBufferedPosition = playbackStateCompat == null ? Long.MIN_VALUE : playbackStateCompat.getBufferedPosition();
                    if (MediaControllerImplLegacy.this.mQueue != null && playbackStateCompat != null) {
                        for (int i = 0; i < MediaControllerImplLegacy.this.mQueue.size(); i++) {
                            if (MediaControllerImplLegacy.this.mQueue.get(i).getQueueId() == playbackStateCompat.getActiveQueueItemId()) {
                                MediaControllerImplLegacy mediaControllerImplLegacy2 = MediaControllerImplLegacy.this;
                                mediaControllerImplLegacy2.mCurrentMediaItemIndex = i;
                                mediaControllerImplLegacy2.mCurrentMediaItem = mediaControllerImplLegacy2.mPlaylist.get(i);
                            }
                        }
                    }
                    MediaControllerImplLegacy mediaControllerImplLegacy3 = MediaControllerImplLegacy.this;
                    final MediaItem mediaItem2 = mediaControllerImplLegacy3.mCurrentMediaItem;
                    List<MediaSession.CommandButton> list = mediaControllerImplLegacy3.mCustomLayout;
                    mediaControllerImplLegacy3.mCustomLayout = MediaUtils.convertToCustomLayout(playbackStateCompat);
                    MediaControllerImplLegacy mediaControllerImplLegacy4 = MediaControllerImplLegacy.this;
                    final List<MediaSession.CommandButton> list2 = mediaControllerImplLegacy4.mCustomLayout;
                    SessionCommandGroup sessionCommandGroup = mediaControllerImplLegacy4.mAllowedCommands;
                    mediaControllerImplLegacy4.mAllowedCommands = MediaUtils.convertToSessionCommandGroup(mediaControllerImplLegacy4.mControllerCompat.getFlags(), MediaControllerImplLegacy.this.mPlaybackStateCompat);
                    MediaControllerImplLegacy mediaControllerImplLegacy5 = MediaControllerImplLegacy.this;
                    final SessionCommandGroup sessionCommandGroup2 = mediaControllerImplLegacy5.mAllowedCommands;
                    if (mediaItem != mediaItem2) {
                        mediaControllerImplLegacy5.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.2
                            @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                            public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                                controllerCallback.onCurrentMediaItemChanged(MediaControllerImplLegacy.this.mInstance, mediaItem2);
                            }
                        });
                    }
                    if (playbackStateCompat == null) {
                        if (playbackStateCompat2 != null) {
                            MediaControllerImplLegacy.this.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.3
                                @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                                public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                                    controllerCallback.onPlayerStateChanged(MediaControllerImplLegacy.this.mInstance, 0);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (playbackStateCompat2 == null || playbackStateCompat2.getState() != playbackStateCompat.getState()) {
                        MediaControllerImplLegacy.this.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.4
                            @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                            public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                                controllerCallback.onPlayerStateChanged(MediaControllerImplLegacy.this.mInstance, MediaUtils.convertToPlayerState(playbackStateCompat));
                            }
                        });
                    }
                    if (playbackStateCompat2 == null || playbackStateCompat2.getPlaybackSpeed() != playbackStateCompat.getPlaybackSpeed()) {
                        MediaControllerImplLegacy.this.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.5
                            @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                            public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                                controllerCallback.onPlaybackSpeedChanged(MediaControllerImplLegacy.this.mInstance, playbackStateCompat.getPlaybackSpeed());
                            }
                        });
                    }
                    if (playbackStateCompat2 != null) {
                        final long currentPosition = playbackStateCompat.getCurrentPosition(MediaControllerImplLegacy.this.mInstance.mTimeDiff);
                        if (Math.abs(currentPosition - playbackStateCompat2.getCurrentPosition(MediaControllerImplLegacy.this.mInstance.mTimeDiff)) > 100) {
                            MediaControllerImplLegacy.this.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.6
                                @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                                public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                                    controllerCallback.onSeekCompleted(MediaControllerImplLegacy.this.mInstance, currentPosition);
                                }
                            });
                        }
                    }
                    if (!sessionCommandGroup.equals(sessionCommandGroup2)) {
                        MediaControllerImplLegacy.this.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.7
                            @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                            public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                                controllerCallback.onAllowedCommandsChanged(MediaControllerImplLegacy.this.mInstance, sessionCommandGroup2);
                            }
                        });
                    }
                    boolean z = true;
                    if (list.size() == list2.size()) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= list2.size()) {
                                z = false;
                                break;
                            } else if (!ObjectsCompat.equals(list.get(i2).getCommand(), list2.get(i2).getCommand())) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (z) {
                        MediaControllerImplLegacy.this.mInstance.notifyPrimaryControllerCallback(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.8
                            @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                            public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                                controllerCallback.onSetCustomLayout(MediaControllerImplLegacy.this.mInstance, list2);
                            }
                        });
                    }
                    if (mediaItem2 == null) {
                        return;
                    }
                    final int bufferingState = MediaUtils.toBufferingState(playbackStateCompat.getState());
                    if (bufferingState != (playbackStateCompat2 != null ? MediaUtils.toBufferingState(playbackStateCompat2.getState()) : 0)) {
                        MediaControllerImplLegacy.this.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.9
                            @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                            public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                                controllerCallback.onBufferingStateChanged(MediaControllerImplLegacy.this.mInstance, mediaItem2, bufferingState);
                            }
                        });
                    }
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onQueueChanged(List<MediaSessionCompat.QueueItem> list) {
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    mediaControllerImplLegacy.mQueue = MediaUtils.removeNullElements(list);
                    List<MediaSessionCompat.QueueItem> list2 = MediaControllerImplLegacy.this.mQueue;
                    if (list2 == null || list2.size() == 0) {
                        MediaControllerImplLegacy mediaControllerImplLegacy2 = MediaControllerImplLegacy.this;
                        mediaControllerImplLegacy2.mQueue = null;
                        mediaControllerImplLegacy2.mPlaylist = null;
                    } else {
                        MediaControllerImplLegacy mediaControllerImplLegacy3 = MediaControllerImplLegacy.this;
                        mediaControllerImplLegacy3.mPlaylist = MediaUtils.convertQueueItemListToMediaItemList(mediaControllerImplLegacy3.mQueue);
                    }
                    MediaControllerImplLegacy mediaControllerImplLegacy4 = MediaControllerImplLegacy.this;
                    final List<MediaItem> list3 = mediaControllerImplLegacy4.mPlaylist;
                    final MediaMetadata mediaMetadata = mediaControllerImplLegacy4.mPlaylistMetadata;
                    mediaControllerImplLegacy4.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.11
                        @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                        public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                            controllerCallback.onPlaylistChanged(MediaControllerImplLegacy.this.mInstance, list3, mediaMetadata);
                        }
                    });
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    mediaControllerImplLegacy.mPlaylistMetadata = MediaUtils.convertToMediaMetadata(charSequence);
                    MediaControllerImplLegacy mediaControllerImplLegacy2 = MediaControllerImplLegacy.this;
                    final MediaMetadata mediaMetadata = mediaControllerImplLegacy2.mPlaylistMetadata;
                    mediaControllerImplLegacy2.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.12
                        @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                        public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                            controllerCallback.onPlaylistMetadataChanged(MediaControllerImplLegacy.this.mInstance, mediaMetadata);
                        }
                    });
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onRepeatModeChanged(final int i) {
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    mediaControllerImplLegacy.mRepeatMode = i;
                    mediaControllerImplLegacy.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.16
                        @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                        public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                            controllerCallback.onRepeatModeChanged(MediaControllerImplLegacy.this.mInstance, i);
                        }
                    });
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onSessionDestroyed() {
            MediaControllerImplLegacy.this.close();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onSessionEvent(final String str, final Bundle bundle) {
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    mediaControllerImplLegacy.mInstance.notifyPrimaryControllerCallback(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.1
                        @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                        public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                            controllerCallback.onCustomCommand(MediaControllerImplLegacy.this.mInstance, new SessionCommand(str, null), bundle);
                        }
                    });
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onSessionReady() {
            MediaControllerImplLegacy mediaControllerImplLegacy;
            boolean z;
            PlaybackStateCompat playbackState;
            int shuffleMode;
            int repeatMode;
            boolean zIsCaptioningEnabled;
            synchronized (MediaControllerImplLegacy.this.mLock) {
                mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                z = mediaControllerImplLegacy.mConnected;
            }
            if (!z) {
                mediaControllerImplLegacy.onConnectedNotLocked();
                return;
            }
            synchronized (mediaControllerImplLegacy.mLock) {
                playbackState = MediaControllerImplLegacy.this.mControllerCompat.getPlaybackState();
                shuffleMode = MediaControllerImplLegacy.this.mControllerCompat.getShuffleMode();
                repeatMode = MediaControllerImplLegacy.this.mControllerCompat.getRepeatMode();
                zIsCaptioningEnabled = MediaControllerImplLegacy.this.mControllerCompat.isCaptioningEnabled();
            }
            onPlaybackStateChanged(playbackState);
            onShuffleModeChanged(shuffleMode);
            onRepeatModeChanged(repeatMode);
            onCaptioningEnabledChanged(zIsCaptioningEnabled);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onShuffleModeChanged(final int i) {
            synchronized (MediaControllerImplLegacy.this.mLock) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                if (!mediaControllerImplLegacy.mClosed && mediaControllerImplLegacy.mConnected) {
                    mediaControllerImplLegacy.mShuffleMode = i;
                    mediaControllerImplLegacy.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.ControllerCompatCallback.17
                        @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                        public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                            controllerCallback.onShuffleModeChanged(MediaControllerImplLegacy.this.mInstance, i);
                        }
                    });
                }
            }
        }
    }

    private static final class SetMediaUriRequest {
        public final Bundle extras;
        public final ResolvableFuture<SessionResult> result;
        public final String type;
        public final String value;

        SetMediaUriRequest(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle, @NonNull ResolvableFuture<SessionResult> resolvableFuture) {
            this.type = str;
            this.value = str2;
            this.extras = bundle;
            this.result = resolvableFuture;
        }
    }

    MediaControllerImplLegacy(@NonNull Context context, @NonNull MediaController mediaController, @NonNull SessionToken sessionToken) {
        Object obj = new Object();
        this.mLock = obj;
        this.mSkipToPlaylistIndex = -1;
        this.mContext = context;
        this.mInstance = mediaController;
        HandlerThread handlerThread = new HandlerThread("MediaController_Thread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper());
        this.mToken = sessionToken;
        if (sessionToken.getType() != 0) {
            connectToService();
            return;
        }
        synchronized (obj) {
            this.mBrowserCompat = null;
        }
        connectToSession((MediaSessionCompat.Token) sessionToken.getBinder());
    }

    private void connectToService() {
        this.mHandler.post(new Runnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.5
            @Override // java.lang.Runnable
            public void run() {
                synchronized (MediaControllerImplLegacy.this.mLock) {
                    MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                    MediaControllerImplLegacy mediaControllerImplLegacy2 = MediaControllerImplLegacy.this;
                    mediaControllerImplLegacy.mBrowserCompat = new MediaBrowserCompat(mediaControllerImplLegacy2.mContext, mediaControllerImplLegacy2.mToken.getComponentName(), MediaControllerImplLegacy.this.new ConnectionCallback(), null);
                    MediaControllerImplLegacy.this.mBrowserCompat.connect();
                }
            }
        });
    }

    private gv1<SessionResult> createFutureWithResult(int i) {
        ResolvableFuture<SessionResult> resolvableFutureCreate = ResolvableFuture.create();
        setFutureResult(resolvableFutureCreate, i);
        return resolvableFutureCreate;
    }

    private void setFutureResult(ResolvableFuture<SessionResult> resolvableFuture, int i) {
        MediaItem mediaItem;
        synchronized (this.mLock) {
            mediaItem = this.mCurrentMediaItem;
        }
        resolvableFuture.set(new SessionResult(i, null, mediaItem));
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> addPlaylistItem(int i, @NonNull String str) {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.addQueueItem(MediaUtils.createMediaDescriptionCompat(str), i);
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> adjustVolume(int i, int i2) {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.adjustVolume(i, i2);
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (DEBUG) {
            Log.d(TAG, "close from " + this.mToken);
        }
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            this.mHandler.removeCallbacksAndMessages(null);
            ClassVerificationHelper.HandlerThread.Api18.quitSafely(this.mHandlerThread);
            this.mClosed = true;
            MediaBrowserCompat mediaBrowserCompat = this.mBrowserCompat;
            if (mediaBrowserCompat != null) {
                mediaBrowserCompat.disconnect();
                this.mBrowserCompat = null;
            }
            MediaControllerCompat mediaControllerCompat = this.mControllerCompat;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.unregisterCallback(this.mControllerCompatCallback);
                this.mControllerCompat = null;
            }
            this.mConnected = false;
            this.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.1
                @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                    controllerCallback.onDisconnected(MediaControllerImplLegacy.this.mInstance);
                }
            });
        }
    }

    void connectToSession(MediaSessionCompat.Token token) {
        boolean zIsSessionReady;
        MediaControllerCompat mediaControllerCompat = new MediaControllerCompat(this.mContext, token);
        synchronized (this.mLock) {
            this.mControllerCompat = mediaControllerCompat;
            this.mControllerCompatCallback = new ControllerCompatCallback();
            zIsSessionReady = this.mControllerCompat.isSessionReady();
            this.mControllerCompat.registerCallback(this.mControllerCompatCallback, this.mHandler);
        }
        if (zIsSessionReady) {
            return;
        }
        onConnectedNotLocked();
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @NonNull
    public gv1<SessionResult> deselectTrack(@NonNull SessionPlayer.TrackInfo trackInfo) {
        Log.w(TAG, "Session doesn't support deselecting track");
        return createFutureWithResult(-6);
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> fastForward() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.getTransportControls().fastForward();
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public SessionCommandGroup getAllowedCommands() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                return this.mAllowedCommands;
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return null;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @Nullable
    public MediaBrowserCompat getBrowserCompat() {
        MediaBrowserCompat mediaBrowserCompat;
        synchronized (this.mLock) {
            mediaBrowserCompat = this.mBrowserCompat;
        }
        return mediaBrowserCompat;
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public long getBufferedPosition() {
        synchronized (this.mLock) {
            long bufferedPosition = Long.MIN_VALUE;
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return Long.MIN_VALUE;
            }
            PlaybackStateCompat playbackStateCompat = this.mPlaybackStateCompat;
            if (playbackStateCompat != null) {
                bufferedPosition = playbackStateCompat.getBufferedPosition();
            }
            return bufferedPosition;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public int getBufferingState() {
        synchronized (this.mLock) {
            int bufferingState = 0;
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return 0;
            }
            PlaybackStateCompat playbackStateCompat = this.mPlaybackStateCompat;
            if (playbackStateCompat != null) {
                bufferingState = MediaUtils.toBufferingState(playbackStateCompat.getState());
            }
            return bufferingState;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @Nullable
    public SessionToken getConnectedToken() {
        SessionToken sessionToken;
        synchronized (this.mLock) {
            sessionToken = this.mConnected ? this.mToken : null;
        }
        return sessionToken;
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @NonNull
    public Context getContext() {
        return this.mContext;
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public MediaItem getCurrentMediaItem() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                return this.mCurrentMediaItem;
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return null;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public int getCurrentMediaItemIndex() {
        return this.mCurrentMediaItemIndex;
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public long getCurrentPosition() {
        synchronized (this.mLock) {
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return Long.MIN_VALUE;
            }
            PlaybackStateCompat playbackStateCompat = this.mPlaybackStateCompat;
            if (playbackStateCompat == null) {
                return Long.MIN_VALUE;
            }
            return playbackStateCompat.getCurrentPosition(this.mInstance.mTimeDiff);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public long getDuration() {
        synchronized (this.mLock) {
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return Long.MIN_VALUE;
            }
            MediaMetadataCompat mediaMetadataCompat = this.mMediaMetadataCompat;
            if (mediaMetadataCompat == null || !mediaMetadataCompat.containsKey("android.media.metadata.DURATION")) {
                return Long.MIN_VALUE;
            }
            return this.mMediaMetadataCompat.getLong("android.media.metadata.DURATION");
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public int getNextMediaItemIndex() {
        return -1;
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @Nullable
    public MediaController.PlaybackInfo getPlaybackInfo() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                return this.mPlaybackInfo;
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return null;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public float getPlaybackSpeed() {
        synchronized (this.mLock) {
            float playbackSpeed = 0.0f;
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return 0.0f;
            }
            PlaybackStateCompat playbackStateCompat = this.mPlaybackStateCompat;
            if (playbackStateCompat != null) {
                playbackSpeed = playbackStateCompat.getPlaybackSpeed();
            }
            return playbackSpeed;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public int getPlayerState() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                return this.mPlayerState;
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return 3;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @Nullable
    public List<MediaItem> getPlaylist() {
        synchronized (this.mLock) {
            ArrayList arrayList = null;
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return null;
            }
            List<MediaItem> list = this.mPlaylist;
            if (list != null && list.size() != 0) {
                arrayList = new ArrayList(this.mPlaylist);
            }
            return arrayList;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @Nullable
    public MediaMetadata getPlaylistMetadata() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                return this.mPlaylistMetadata;
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return null;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public int getPreviousMediaItemIndex() {
        return -1;
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public int getRepeatMode() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                return this.mRepeatMode;
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return 0;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @Nullable
    public SessionPlayer.TrackInfo getSelectedTrack(int i) {
        Log.w(TAG, "Session doesn't support getting selected track");
        return null;
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @Nullable
    public PendingIntent getSessionActivity() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                return this.mControllerCompat.getSessionActivity();
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return null;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public int getShuffleMode() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                return this.mShuffleMode;
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return 0;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @NonNull
    public List<SessionPlayer.TrackInfo> getTracks() {
        Log.w(TAG, "Session doesn't support getting TrackInfo");
        return Collections.emptyList();
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @NonNull
    public VideoSize getVideoSize() {
        Log.w(TAG, "Session doesn't support getting VideoSize");
        return new VideoSize(0, 0);
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public boolean isConnected() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mConnected;
        }
        return z;
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> movePlaylistItem(int i, int i2) {
        return createFutureWithResult(-6);
    }

    void onConnectedNotLocked() {
        if (DEBUG) {
            Log.d(TAG, "onConnectedNotLocked token=" + this.mToken);
        }
        synchronized (this.mLock) {
            if (!this.mClosed && !this.mConnected) {
                this.mPlaybackStateCompat = this.mControllerCompat.getPlaybackState();
                this.mAllowedCommands = MediaUtils.convertToSessionCommandGroup(this.mControllerCompat.getFlags(), this.mPlaybackStateCompat);
                this.mPlayerState = MediaUtils.convertToPlayerState(this.mPlaybackStateCompat);
                PlaybackStateCompat playbackStateCompat = this.mPlaybackStateCompat;
                this.mBufferedPosition = playbackStateCompat == null ? Long.MIN_VALUE : playbackStateCompat.getBufferedPosition();
                final List<MediaSession.CommandButton> listConvertToCustomLayout = MediaUtils.convertToCustomLayout(this.mPlaybackStateCompat);
                this.mCustomLayout = listConvertToCustomLayout;
                final SessionCommandGroup sessionCommandGroup = this.mAllowedCommands;
                this.mPlaybackInfo = MediaUtils.toPlaybackInfo2(this.mControllerCompat.getPlaybackInfo());
                this.mRepeatMode = this.mControllerCompat.getRepeatMode();
                this.mShuffleMode = this.mControllerCompat.getShuffleMode();
                List<MediaSessionCompat.QueueItem> listRemoveNullElements = MediaUtils.removeNullElements(this.mControllerCompat.getQueue());
                this.mQueue = listRemoveNullElements;
                if (listRemoveNullElements == null || listRemoveNullElements.size() == 0) {
                    this.mQueue = null;
                    this.mPlaylist = null;
                } else {
                    this.mPlaylist = MediaUtils.convertQueueItemListToMediaItemList(this.mQueue);
                }
                this.mPlaylistMetadata = MediaUtils.convertToMediaMetadata(this.mControllerCompat.getQueueTitle());
                setCurrentMediaItemLocked(this.mControllerCompat.getMetadata());
                this.mConnected = true;
                this.mInstance.notifyAllControllerCallbacks(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.3
                    @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                    public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                        controllerCallback.onConnected(MediaControllerImplLegacy.this.mInstance, sessionCommandGroup);
                    }
                });
                if (listConvertToCustomLayout.isEmpty()) {
                    return;
                }
                this.mInstance.notifyPrimaryControllerCallback(new MediaController.ControllerCallbackRunnable() { // from class: androidx.media2.session.MediaControllerImplLegacy.4
                    @Override // androidx.media2.session.MediaController.ControllerCallbackRunnable
                    public void run(@NonNull MediaController.ControllerCallback controllerCallback) {
                        controllerCallback.onSetCustomLayout(MediaControllerImplLegacy.this.mInstance, listConvertToCustomLayout);
                    }
                });
            }
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> pause() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.getTransportControls().pause();
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098 A[Catch: all -> 0x00b6, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:9:0x001b, B:11:0x0020, B:40:0x00b0, B:12:0x002b, B:33:0x0069, B:34:0x0070, B:36:0x0072, B:39:0x00a7, B:37:0x0088, B:38:0x0098, B:19:0x0042, B:22:0x004c, B:25:0x0057), top: B:46:0x0003 }] */
    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.gv1<androidx.media2.session.SessionResult> play() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.mLock
            monitor-enter(r0)
            boolean r1 = r7.mConnected     // Catch: java.lang.Throwable -> Lb6
            if (r1 != 0) goto L1b
            java.lang.String r1 = "MC2ImplLegacy"
            java.lang.String r2 = "Session isn't active"
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb6
            r3.<init>()     // Catch: java.lang.Throwable -> Lb6
            android.util.Log.w(r1, r2, r3)     // Catch: java.lang.Throwable -> Lb6
            r1 = -100
            gv1 r1 = r7.createFutureWithResult(r1)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            return r1
        L1b:
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r1 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            r2 = 0
            if (r1 != 0) goto L2b
            android.support.v4.media.session.MediaControllerCompat r1 = r7.mControllerCompat     // Catch: java.lang.Throwable -> Lb6
            android.support.v4.media.session.MediaControllerCompat$TransportControls r1 = r1.getTransportControls()     // Catch: java.lang.Throwable -> Lb6
            r1.play()     // Catch: java.lang.Throwable -> Lb6
            goto Lb0
        L2b:
            java.lang.String r1 = r1.type     // Catch: java.lang.Throwable -> Lb6
            int r3 = r1.hashCode()     // Catch: java.lang.Throwable -> Lb6
            r4 = 3355(0xd1b, float:4.701E-42)
            r5 = 2
            r6 = 1
            if (r3 == r4) goto L57
            r4 = 116076(0x1c56c, float:1.62657E-40)
            if (r3 == r4) goto L4c
            r4 = 107944136(0x66f18c8, float:4.496911E-35)
            if (r3 == r4) goto L42
            goto L61
        L42:
            java.lang.String r3 = "query"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> Lb6
            if (r1 == 0) goto L61
            r1 = 1
            goto L62
        L4c:
            java.lang.String r3 = "uri"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> Lb6
            if (r1 == 0) goto L61
            r1 = 2
            goto L62
        L57:
            java.lang.String r3 = "id"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> Lb6
            if (r1 == 0) goto L61
            r1 = 0
            goto L62
        L61:
            r1 = -1
        L62:
            r3 = 0
            if (r1 == 0) goto L98
            if (r1 == r6) goto L88
            if (r1 == r5) goto L72
            r7.mPendingSetMediaUriRequest = r3     // Catch: java.lang.Throwable -> Lb6
            r1 = -2
            gv1 r1 = r7.createFutureWithResult(r1)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            return r1
        L72:
            android.support.v4.media.session.MediaControllerCompat r1 = r7.mControllerCompat     // Catch: java.lang.Throwable -> Lb6
            android.support.v4.media.session.MediaControllerCompat$TransportControls r1 = r1.getTransportControls()     // Catch: java.lang.Throwable -> Lb6
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r4 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r4 = r4.value     // Catch: java.lang.Throwable -> Lb6
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: java.lang.Throwable -> Lb6
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r5 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            android.os.Bundle r5 = r5.extras     // Catch: java.lang.Throwable -> Lb6
            r1.playFromUri(r4, r5)     // Catch: java.lang.Throwable -> Lb6
            goto La7
        L88:
            android.support.v4.media.session.MediaControllerCompat r1 = r7.mControllerCompat     // Catch: java.lang.Throwable -> Lb6
            android.support.v4.media.session.MediaControllerCompat$TransportControls r1 = r1.getTransportControls()     // Catch: java.lang.Throwable -> Lb6
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r4 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r5 = r4.value     // Catch: java.lang.Throwable -> Lb6
            android.os.Bundle r4 = r4.extras     // Catch: java.lang.Throwable -> Lb6
            r1.playFromSearch(r5, r4)     // Catch: java.lang.Throwable -> Lb6
            goto La7
        L98:
            android.support.v4.media.session.MediaControllerCompat r1 = r7.mControllerCompat     // Catch: java.lang.Throwable -> Lb6
            android.support.v4.media.session.MediaControllerCompat$TransportControls r1 = r1.getTransportControls()     // Catch: java.lang.Throwable -> Lb6
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r4 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r5 = r4.value     // Catch: java.lang.Throwable -> Lb6
            android.os.Bundle r4 = r4.extras     // Catch: java.lang.Throwable -> Lb6
            r1.playFromMediaId(r5, r4)     // Catch: java.lang.Throwable -> Lb6
        La7:
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r1 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            androidx.concurrent.futures.ResolvableFuture<androidx.media2.session.SessionResult> r1 = r1.result     // Catch: java.lang.Throwable -> Lb6
            r7.setFutureResult(r1, r2)     // Catch: java.lang.Throwable -> Lb6
            r7.mPendingSetMediaUriRequest = r3     // Catch: java.lang.Throwable -> Lb6
        Lb0:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            gv1 r0 = r7.createFutureWithResult(r2)
            return r0
        Lb6:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media2.session.MediaControllerImplLegacy.play():gv1");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098 A[Catch: all -> 0x00b6, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:9:0x001b, B:11:0x0020, B:40:0x00b0, B:12:0x002b, B:33:0x0069, B:34:0x0070, B:36:0x0072, B:39:0x00a7, B:37:0x0088, B:38:0x0098, B:19:0x0042, B:22:0x004c, B:25:0x0057), top: B:46:0x0003 }] */
    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.gv1<androidx.media2.session.SessionResult> prepare() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.mLock
            monitor-enter(r0)
            boolean r1 = r7.mConnected     // Catch: java.lang.Throwable -> Lb6
            if (r1 != 0) goto L1b
            java.lang.String r1 = "MC2ImplLegacy"
            java.lang.String r2 = "Session isn't active"
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb6
            r3.<init>()     // Catch: java.lang.Throwable -> Lb6
            android.util.Log.w(r1, r2, r3)     // Catch: java.lang.Throwable -> Lb6
            r1 = -100
            gv1 r1 = r7.createFutureWithResult(r1)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            return r1
        L1b:
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r1 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            r2 = 0
            if (r1 != 0) goto L2b
            android.support.v4.media.session.MediaControllerCompat r1 = r7.mControllerCompat     // Catch: java.lang.Throwable -> Lb6
            android.support.v4.media.session.MediaControllerCompat$TransportControls r1 = r1.getTransportControls()     // Catch: java.lang.Throwable -> Lb6
            r1.prepare()     // Catch: java.lang.Throwable -> Lb6
            goto Lb0
        L2b:
            java.lang.String r1 = r1.type     // Catch: java.lang.Throwable -> Lb6
            int r3 = r1.hashCode()     // Catch: java.lang.Throwable -> Lb6
            r4 = 3355(0xd1b, float:4.701E-42)
            r5 = 2
            r6 = 1
            if (r3 == r4) goto L57
            r4 = 116076(0x1c56c, float:1.62657E-40)
            if (r3 == r4) goto L4c
            r4 = 107944136(0x66f18c8, float:4.496911E-35)
            if (r3 == r4) goto L42
            goto L61
        L42:
            java.lang.String r3 = "query"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> Lb6
            if (r1 == 0) goto L61
            r1 = 1
            goto L62
        L4c:
            java.lang.String r3 = "uri"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> Lb6
            if (r1 == 0) goto L61
            r1 = 2
            goto L62
        L57:
            java.lang.String r3 = "id"
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> Lb6
            if (r1 == 0) goto L61
            r1 = 0
            goto L62
        L61:
            r1 = -1
        L62:
            r3 = 0
            if (r1 == 0) goto L98
            if (r1 == r6) goto L88
            if (r1 == r5) goto L72
            r7.mPendingSetMediaUriRequest = r3     // Catch: java.lang.Throwable -> Lb6
            r1 = -2
            gv1 r1 = r7.createFutureWithResult(r1)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            return r1
        L72:
            android.support.v4.media.session.MediaControllerCompat r1 = r7.mControllerCompat     // Catch: java.lang.Throwable -> Lb6
            android.support.v4.media.session.MediaControllerCompat$TransportControls r1 = r1.getTransportControls()     // Catch: java.lang.Throwable -> Lb6
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r4 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r4 = r4.value     // Catch: java.lang.Throwable -> Lb6
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: java.lang.Throwable -> Lb6
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r5 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            android.os.Bundle r5 = r5.extras     // Catch: java.lang.Throwable -> Lb6
            r1.prepareFromUri(r4, r5)     // Catch: java.lang.Throwable -> Lb6
            goto La7
        L88:
            android.support.v4.media.session.MediaControllerCompat r1 = r7.mControllerCompat     // Catch: java.lang.Throwable -> Lb6
            android.support.v4.media.session.MediaControllerCompat$TransportControls r1 = r1.getTransportControls()     // Catch: java.lang.Throwable -> Lb6
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r4 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r5 = r4.value     // Catch: java.lang.Throwable -> Lb6
            android.os.Bundle r4 = r4.extras     // Catch: java.lang.Throwable -> Lb6
            r1.prepareFromSearch(r5, r4)     // Catch: java.lang.Throwable -> Lb6
            goto La7
        L98:
            android.support.v4.media.session.MediaControllerCompat r1 = r7.mControllerCompat     // Catch: java.lang.Throwable -> Lb6
            android.support.v4.media.session.MediaControllerCompat$TransportControls r1 = r1.getTransportControls()     // Catch: java.lang.Throwable -> Lb6
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r4 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r5 = r4.value     // Catch: java.lang.Throwable -> Lb6
            android.os.Bundle r4 = r4.extras     // Catch: java.lang.Throwable -> Lb6
            r1.prepareFromMediaId(r5, r4)     // Catch: java.lang.Throwable -> Lb6
        La7:
            androidx.media2.session.MediaControllerImplLegacy$SetMediaUriRequest r1 = r7.mPendingSetMediaUriRequest     // Catch: java.lang.Throwable -> Lb6
            androidx.concurrent.futures.ResolvableFuture<androidx.media2.session.SessionResult> r1 = r1.result     // Catch: java.lang.Throwable -> Lb6
            r7.setFutureResult(r1, r2)     // Catch: java.lang.Throwable -> Lb6
            r7.mPendingSetMediaUriRequest = r3     // Catch: java.lang.Throwable -> Lb6
        Lb0:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            gv1 r0 = r7.createFutureWithResult(r2)
            return r0
        Lb6:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media2.session.MediaControllerImplLegacy.prepare():gv1");
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> removePlaylistItem(int i) {
        synchronized (this.mLock) {
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return createFutureWithResult(-100);
            }
            List<MediaSessionCompat.QueueItem> list = this.mQueue;
            if (list != null && i >= 0 && i < list.size()) {
                this.mControllerCompat.removeQueueItem(this.mQueue.get(i).getDescription());
                return createFutureWithResult(0);
            }
            return createFutureWithResult(-3);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> replacePlaylistItem(int i, @NonNull String str) {
        synchronized (this.mLock) {
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return createFutureWithResult(-100);
            }
            List<MediaSessionCompat.QueueItem> list = this.mQueue;
            if (list != null && i >= 0 && i < list.size()) {
                this.mControllerCompat.removeQueueItem(this.mQueue.get(i).getDescription());
                this.mControllerCompat.addQueueItem(MediaUtils.createMediaDescriptionCompat(str), i);
                return createFutureWithResult(0);
            }
            return createFutureWithResult(-3);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> rewind() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.getTransportControls().rewind();
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> seekTo(long j) {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.getTransportControls().seekTo(j);
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    @NonNull
    public gv1<SessionResult> selectTrack(@NonNull SessionPlayer.TrackInfo trackInfo) {
        Log.w(TAG, "Session doesn't support selecting track");
        return createFutureWithResult(-6);
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> sendCustomCommand(@NonNull SessionCommand sessionCommand, @Nullable Bundle bundle) {
        synchronized (this.mLock) {
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return createFutureWithResult(-100);
            }
            if (this.mAllowedCommands.hasCommand(sessionCommand)) {
                this.mControllerCompat.getTransportControls().sendCustomAction(sessionCommand.getCustomAction(), bundle);
                return createFutureWithResult(0);
            }
            final ResolvableFuture resolvableFutureCreate = ResolvableFuture.create();
            this.mControllerCompat.sendCommand(sessionCommand.getCustomAction(), bundle, new ResultReceiver(this.mHandler) { // from class: androidx.media2.session.MediaControllerImplLegacy.2
                @Override // android.os.ResultReceiver
                protected void onReceiveResult(int i, Bundle bundle2) {
                    resolvableFutureCreate.set(new SessionResult(i, bundle2));
                }
            });
            return resolvableFutureCreate;
        }
    }

    void setCurrentMediaItemLocked(MediaMetadataCompat mediaMetadataCompat) {
        this.mMediaMetadataCompat = mediaMetadataCompat;
        int ratingType = this.mControllerCompat.getRatingType();
        if (mediaMetadataCompat == null) {
            this.mCurrentMediaItemIndex = -1;
            this.mCurrentMediaItem = null;
            return;
        }
        if (this.mQueue == null) {
            this.mCurrentMediaItemIndex = -1;
            this.mCurrentMediaItem = MediaUtils.convertToMediaItem(mediaMetadataCompat, ratingType);
            return;
        }
        PlaybackStateCompat playbackStateCompat = this.mPlaybackStateCompat;
        if (playbackStateCompat != null) {
            long activeQueueItemId = playbackStateCompat.getActiveQueueItemId();
            for (int i = 0; i < this.mQueue.size(); i++) {
                if (this.mQueue.get(i).getQueueId() == activeQueueItemId) {
                    this.mCurrentMediaItem = MediaUtils.convertToMediaItem(mediaMetadataCompat, ratingType);
                    this.mCurrentMediaItemIndex = i;
                    return;
                }
            }
        }
        String string = mediaMetadataCompat.getString("android.media.metadata.MEDIA_ID");
        if (string == null) {
            this.mCurrentMediaItemIndex = -1;
            this.mCurrentMediaItem = MediaUtils.convertToMediaItem(mediaMetadataCompat, ratingType);
            return;
        }
        int i2 = this.mSkipToPlaylistIndex;
        if (i2 >= 0 && i2 < this.mQueue.size() && TextUtils.equals(string, this.mQueue.get(this.mSkipToPlaylistIndex).getDescription().getMediaId())) {
            this.mCurrentMediaItem = MediaUtils.convertToMediaItem(mediaMetadataCompat, ratingType);
            this.mCurrentMediaItemIndex = this.mSkipToPlaylistIndex;
            this.mSkipToPlaylistIndex = -1;
            return;
        }
        for (int i3 = 0; i3 < this.mQueue.size(); i3++) {
            if (TextUtils.equals(string, this.mQueue.get(i3).getDescription().getMediaId())) {
                this.mCurrentMediaItemIndex = i3;
                this.mCurrentMediaItem = MediaUtils.convertToMediaItem(mediaMetadataCompat, ratingType);
                return;
            }
        }
        this.mCurrentMediaItemIndex = -1;
        this.mCurrentMediaItem = MediaUtils.convertToMediaItem(this.mMediaMetadataCompat, ratingType);
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> setMediaItem(@NonNull String str) {
        return createFutureWithResult(-6);
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> setMediaUri(@NonNull Uri uri, @Nullable Bundle bundle) {
        synchronized (this.mLock) {
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return createFutureWithResult(-100);
            }
            if (this.mPendingSetMediaUriRequest != null) {
                Log.w(TAG, "SetMediaUri() is called multiple times without prepare() nor play(). Previous call will be skipped.");
                setFutureResult(this.mPendingSetMediaUriRequest.result, 1);
                this.mPendingSetMediaUriRequest = null;
            }
            ResolvableFuture resolvableFutureCreate = ResolvableFuture.create();
            if (uri.toString().startsWith(MediaConstants.MEDIA_URI_SET_MEDIA_URI_PREFIX) && uri.getQueryParameterNames().size() == 1) {
                String next = uri.getQueryParameterNames().iterator().next();
                if (TextUtils.equals(next, "id") || TextUtils.equals(next, "query") || TextUtils.equals(next, "uri")) {
                    this.mPendingSetMediaUriRequest = new SetMediaUriRequest(next, uri.getQueryParameter(next), bundle, resolvableFutureCreate);
                }
            }
            if (this.mPendingSetMediaUriRequest == null) {
                this.mPendingSetMediaUriRequest = new SetMediaUriRequest("uri", uri.toString(), bundle, resolvableFutureCreate);
            }
            return resolvableFutureCreate;
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> setPlaybackSpeed(float f) {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.getTransportControls().setPlaybackSpeed(f);
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> setPlaylist(@NonNull List<String> list, @Nullable MediaMetadata mediaMetadata) {
        return createFutureWithResult(-6);
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> setRating(@NonNull String str, @NonNull Rating rating) {
        synchronized (this.mLock) {
            if (!this.mConnected) {
                Log.w(TAG, "Session isn't active", new IllegalStateException());
                return createFutureWithResult(-100);
            }
            MediaItem mediaItem = this.mCurrentMediaItem;
            if (mediaItem != null && str.equals(mediaItem.getMediaId())) {
                this.mControllerCompat.getTransportControls().setRating(MediaUtils.convertToRatingCompat(rating));
            }
            return createFutureWithResult(0);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> setRepeatMode(int i) {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.getTransportControls().setRepeatMode(i);
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> setShuffleMode(int i) {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.getTransportControls().setShuffleMode(i);
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> setSurface(@Nullable Surface surface) {
        Log.w(TAG, "Session doesn't support setting Surface");
        return createFutureWithResult(-6);
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> setVolumeTo(int i, int i2) {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.setVolumeTo(i, i2);
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> skipBackward() {
        return createFutureWithResult(-6);
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> skipForward() {
        return createFutureWithResult(-6);
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> skipToNextItem() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.getTransportControls().skipToNext();
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> skipToPlaylistItem(int i) {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mSkipToPlaylistIndex = i;
                this.mControllerCompat.getTransportControls().skipToQueueItem(this.mQueue.get(i).getQueueId());
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> skipToPreviousItem() {
        synchronized (this.mLock) {
            if (this.mConnected) {
                this.mControllerCompat.getTransportControls().skipToPrevious();
                return createFutureWithResult(0);
            }
            Log.w(TAG, "Session isn't active", new IllegalStateException());
            return createFutureWithResult(-100);
        }
    }

    @Override // androidx.media2.session.MediaController.MediaControllerImpl
    public gv1<SessionResult> updatePlaylistMetadata(@Nullable MediaMetadata mediaMetadata) {
        return createFutureWithResult(-6);
    }
}
