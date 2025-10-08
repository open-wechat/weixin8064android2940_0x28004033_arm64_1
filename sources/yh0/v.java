package yh0;

import android.opengl.EGLContext;
import com.tencent.rtmp.TXLivePlayer;
import oh5.f0;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f436933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EGLContext f436934e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, EGLContext eGLContext) {
        super(0);
        this.f436933d = xVar;
        this.f436934e = eGLContext;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f436933d;
        o oVar = xVar.f436889b;
        kotlin.jvm.internal.o.e(oVar, "null cannot be cast to non-null type com.tencent.rtmp.TXLivePlayer.ITXLivePlayVideoRenderListener");
        xVar.setVideoRenderListener((TXLivePlayer.ITXLivePlayVideoRenderListener) oVar, this.f436934e);
        return f0.f319900a;
    }
}
