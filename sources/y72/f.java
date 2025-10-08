package y72;

import android.content.Context;
import com.tencent.mm.live.core.view.LiveVideoView;

/* loaded from: classes13.dex */
public final class f implements r {

    /* renamed from: d */
    public final Context f432723d;

    /* renamed from: e */
    public final c82.e f432724e;

    /* renamed from: f */
    public final c82.a f432725f;

    public f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f432723d = context;
        this.f432724e = new c82.e(context);
        this.f432725f = new c82.a(context);
    }

    @Override // a82.a
    public void a(e82.a switchParams) {
        kotlin.jvm.internal.o.g(switchParams, "switchParams");
        this.f432725f.a(switchParams);
    }

    @Override // up2.b
    public void b(di5.a onAnimationEndCallback) {
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        this.f432724e.b(onAnimationEndCallback);
    }

    @Override // a82.a
    public void c() {
    }

    @Override // y72.r
    public n d() {
        return this.f432724e.a();
    }

    @Override // a82.b
    public void e(LiveVideoView renderView, di5.l onFirstFrameRenderCallback, di5.a isDetachInvokeFun) {
        kotlin.jvm.internal.o.g(renderView, "renderView");
        kotlin.jvm.internal.o.g(onFirstFrameRenderCallback, "onFirstFrameRenderCallback");
        kotlin.jvm.internal.o.g(isDetachInvokeFun, "isDetachInvokeFun");
        this.f432724e.e(renderView, onFirstFrameRenderCallback, isDetachInvokeFun);
    }

    @Override // a82.a
    public void f(di5.a onAnimationEndCallback) {
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        c82.a aVar = this.f432725f;
        aVar.getClass();
        aVar.u(onAnimationEndCallback);
    }

    @Override // up2.b
    public void g() {
        this.f432724e.g();
    }

    @Override // a82.b
    public void h(n switchParams) {
        kotlin.jvm.internal.o.g(switchParams, "switchParams");
        this.f432724e.h(switchParams);
        c82.a aVar = this.f432725f;
        aVar.getClass();
        aVar.f13030p = switchParams;
    }

    @Override // a82.b
    public boolean i() {
        return this.f432724e.f13036r;
    }
}
