package cn.sharesdk.loopshare.utils;

import cn.sharesdk.loopshare.ActionListener;
import cn.sharesdk.loopshare.beans.SceneData;
import com.mob.tools.RxMob;

/* JADX INFO: loaded from: classes.dex */
class AsyncProtocolInMain$8 extends RxMob.Subscriber<SceneData> {
    final /* synthetic */ ActionListener val$listener;

    AsyncProtocolInMain$8(ActionListener actionListener) {
        this.val$listener = actionListener;
    }

    @Override // com.mob.tools.RxMob.Subscriber
    public void onNext(SceneData sceneData) {
        ActionListener actionListener = this.val$listener;
        if (actionListener != null) {
            actionListener.onResult(sceneData);
        }
    }
}
