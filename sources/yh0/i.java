package yh0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: classes13.dex */
public abstract class i extends TXLivePlayer {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f436888a;

    /* renamed from: b, reason: collision with root package name */
    public final o f436889b;

    public i(Context context, boolean z16, int i16) {
        super(context);
        this.f436888a = false;
        this.f436889b = null;
        this.f436888a = z16;
        if (z16) {
            o oVarA = a(context);
            this.f436889b = oVarA;
            oVarA.P3(i16);
            oVarA.s0(true);
        }
    }

    public abstract o a(Context context);

    public void b(TXCloudVideoView tXCloudVideoView, c0 c0Var) {
        o oVar;
        m2.j("CustomRender.CustomTXLivePlayer", "setPlayerView with function", null);
        if (!this.f436888a || (oVar = this.f436889b) == null) {
            super.setPlayerView(tXCloudVideoView);
        } else {
            oVar.C(tXCloudVideoView, c0Var);
        }
    }

    public int c(boolean z16, boolean z17) {
        o oVar;
        StringBuilder sb6 = new StringBuilder("stopPlay: clearLastFrame=");
        sb6.append(z16 ? "true" : "false");
        sb6.append(", onlyPause=");
        sb6.append(z17 ? "true" : "false");
        m2.j("CustomRender.CustomTXLivePlayer", sb6.toString(), null);
        if (this.f436888a && (oVar = this.f436889b) != null) {
            if (z17) {
                oVar.f(z16);
            } else {
                oVar.stopPlay(z16);
            }
        }
        return super.stopPlay(z16);
    }

    @Override // com.tencent.rtmp.TXLivePlayer
    public void pause() {
        m2.j("CustomRender.CustomTXLivePlayer", "pause", null);
        super.pause();
        if (!this.f436888a || this.f436889b == null) {
            return;
        }
        super.setVideoRenderListener(null, null);
        super.setAudioRawDataListener(null);
    }

    @Override // com.tencent.rtmp.TXLivePlayer
    public void resume() {
        o oVar;
        m2.j("CustomRender.CustomTXLivePlayer", "resume", null);
        super.resume();
        if (!this.f436888a || (oVar = this.f436889b) == null) {
            return;
        }
        super.setVideoRenderListener((TXLivePlayer.ITXLivePlayVideoRenderListener) oVar, null);
        super.setAudioRawDataListener((TXLivePlayer.ITXAudioRawDataListener) oVar);
    }

    @Override // com.tencent.rtmp.TXLivePlayer
    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        o oVar;
        if (this.f436888a && (oVar = this.f436889b) != null) {
            oVar.setPlayListener(iTXLivePlayListener);
        }
        super.setPlayListener(iTXLivePlayListener);
    }

    @Override // com.tencent.rtmp.TXLivePlayer
    public void setPlayerView(TXCloudVideoView tXCloudVideoView) {
        o oVar;
        m2.j("CustomRender.CustomTXLivePlayer", "setPlayerView", null);
        if (!this.f436888a || (oVar = this.f436889b) == null) {
            super.setPlayerView(tXCloudVideoView);
        } else {
            oVar.C(tXCloudVideoView, null);
        }
    }

    @Override // com.tencent.rtmp.TXLivePlayer
    public void setRenderMode(int i16) {
        o oVar;
        if (this.f436888a && (oVar = this.f436889b) != null) {
            oVar.setRenderMode(i16);
        }
        super.setRenderMode(i16);
    }

    @Override // com.tencent.rtmp.TXLivePlayer
    public void setRenderRotation(int i16) {
        o oVar;
        if (this.f436888a && (oVar = this.f436889b) != null) {
            oVar.setRenderRotation(i16);
        }
        super.setRenderRotation(i16);
    }

    @Override // com.tencent.rtmp.TXLivePlayer
    public int startLivePlay(String str, int i16) {
        m2.j("CustomRender.CustomTXLivePlayer", "startLivePlay: url=%s, playType=%d", str, Integer.valueOf(i16));
        return super.startLivePlay(str, i16);
    }

    @Override // com.tencent.rtmp.TXLivePlayer
    public int stopPlay(boolean z16) {
        m2.j("CustomRender.CustomTXLivePlayer", "stopPlay", null);
        return c(z16, false);
    }
}
