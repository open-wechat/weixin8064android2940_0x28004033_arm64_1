package yh0;

import android.content.Context;
import com.tencent.rtmp.TXLivePlayer;
import f82.j0;
import y00.n0;

/* loaded from: classes13.dex */
public final class n extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, boolean z16, int i16) {
        super(context, z16, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // yh0.i
    public o a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((j0) ((n0) bv4.n0.c(n0.class))).q9() ? new s(context) : new h(context);
    }

    @Override // yh0.i, com.tencent.rtmp.TXLivePlayer
    public int startLivePlay(String str, int i16) {
        o oVar;
        if (this.f436888a && (oVar = this.f436889b) != null) {
            kotlin.jvm.internal.o.e(oVar, "null cannot be cast to non-null type com.tencent.rtmp.TXLivePlayer.ITXLivePlayVideoRenderListener");
            super.setVideoRenderListener((TXLivePlayer.ITXLivePlayVideoRenderListener) oVar, null);
            kotlin.jvm.internal.o.e(oVar, "null cannot be cast to non-null type com.tencent.rtmp.TXLivePlayer.ITXAudioRawDataListener");
            super.setAudioRawDataListener((TXLivePlayer.ITXAudioRawDataListener) oVar);
            oVar.startPlay();
        }
        return super.startLivePlay(str, i16);
    }
}
