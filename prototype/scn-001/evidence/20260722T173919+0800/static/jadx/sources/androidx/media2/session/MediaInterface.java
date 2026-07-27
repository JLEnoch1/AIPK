package androidx.media2.session;

import android.view.Surface;
import androidx.media2.common.MediaItem;
import androidx.media2.common.MediaMetadata;
import androidx.media2.common.SessionPlayer;
import androidx.media2.common.VideoSize;
import defpackage.gv1;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class MediaInterface {

    interface SessionPlaybackControl {
        long getBufferedPosition();

        int getBufferingState();

        long getCurrentPosition();

        long getDuration();

        float getPlaybackSpeed();

        int getPlayerState();

        gv1<SessionPlayer.PlayerResult> pause();

        gv1<SessionPlayer.PlayerResult> play();

        gv1<SessionPlayer.PlayerResult> prepare();

        gv1<SessionPlayer.PlayerResult> seekTo(long j);

        gv1<SessionPlayer.PlayerResult> setPlaybackSpeed(float f);
    }

    interface SessionPlayer extends SessionPlaybackControl, SessionPlaylistControl {
        gv1<SessionPlayer.PlayerResult> deselectTrack(SessionPlayer.TrackInfo trackInfo);

        SessionPlayer.TrackInfo getSelectedTrack(int i);

        List<SessionPlayer.TrackInfo> getTracks();

        VideoSize getVideoSize();

        gv1<SessionPlayer.PlayerResult> selectTrack(SessionPlayer.TrackInfo trackInfo);

        gv1<SessionPlayer.PlayerResult> setSurface(Surface surface);
    }

    interface SessionPlaylistControl {
        gv1<SessionPlayer.PlayerResult> addPlaylistItem(int i, MediaItem mediaItem);

        MediaItem getCurrentMediaItem();

        int getCurrentMediaItemIndex();

        int getNextMediaItemIndex();

        List<MediaItem> getPlaylist();

        MediaMetadata getPlaylistMetadata();

        int getPreviousMediaItemIndex();

        int getRepeatMode();

        int getShuffleMode();

        gv1<SessionPlayer.PlayerResult> movePlaylistItem(int i, int i2);

        gv1<SessionPlayer.PlayerResult> removePlaylistItem(int i);

        gv1<SessionPlayer.PlayerResult> replacePlaylistItem(int i, MediaItem mediaItem);

        gv1<SessionPlayer.PlayerResult> setMediaItem(MediaItem mediaItem);

        gv1<SessionPlayer.PlayerResult> setPlaylist(List<MediaItem> list, MediaMetadata mediaMetadata);

        gv1<SessionPlayer.PlayerResult> setRepeatMode(int i);

        gv1<SessionPlayer.PlayerResult> setShuffleMode(int i);

        gv1<SessionPlayer.PlayerResult> skipToNextItem();

        gv1<SessionPlayer.PlayerResult> skipToPlaylistItem(int i);

        gv1<SessionPlayer.PlayerResult> skipToPreviousItem();

        gv1<SessionPlayer.PlayerResult> updatePlaylistMetadata(MediaMetadata mediaMetadata);
    }

    private MediaInterface() {
    }
}
