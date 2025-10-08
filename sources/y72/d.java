package y72;

import android.view.TextureView;
import com.tencent.mm.live.core.view.LiveVideoView;
import xh0.t;
import xh0.w;

/* loaded from: classes9.dex */
public final class d implements r {

    /* renamed from: d, reason: collision with root package name */
    public n f432720d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f432721e;

    @Override // a82.a
    public void a(e82.a switchParams) {
        kotlin.jvm.internal.o.g(switchParams, "switchParams");
    }

    @Override // up2.b
    public void b(di5.a onAnimationEndCallback) {
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        onAnimationEndCallback.invoke();
    }

    @Override // a82.a
    public void c() {
        m.f432745a.d();
    }

    @Override // y72.r
    public n d() {
        return this.f432720d;
    }

    @Override // a82.b
    public void e(LiveVideoView renderView, di5.l onFirstFrameRenderCallback, di5.a isDetachInvokeFun) {
        kotlin.jvm.internal.o.g(renderView, "renderView");
        kotlin.jvm.internal.o.g(onFirstFrameRenderCallback, "onFirstFrameRenderCallback");
        kotlin.jvm.internal.o.g(isDetachInvokeFun, "isDetachInvokeFun");
        TextureView textureView = new TextureView(renderView.getContext());
        n nVar = this.f432720d;
        w wVar = nVar != null ? nVar.f432761h : null;
        renderView.addVideoView(textureView);
        textureView.setSurfaceTextureListener(new b(this, wVar, renderView));
        if (wVar != null) {
            ((t) wVar).E(new c(this, onFirstFrameRenderCallback));
        }
    }

    @Override // a82.a
    public void f(di5.a onAnimationEndCallback) {
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
    }

    @Override // up2.b
    public void g() {
    }

    @Override // a82.b
    public void h(n switchParams) {
        kotlin.jvm.internal.o.g(switchParams, "switchParams");
        this.f432720d = switchParams;
    }

    @Override // a82.b
    public boolean i() {
        return false;
    }
}
