package zj2;

import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes9.dex */
public final class i implements ITPPlayerListener.IOnPreparedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f445243d;

    public i(o oVar) {
        this.f445243d = oVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public final void onPrepared(ITPPlayer iTPPlayer) {
        this.f445243d.R3(iTPPlayer.getVideoWidth() > iTPPlayer.getVideoHeight());
    }
}
