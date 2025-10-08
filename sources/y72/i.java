package y72;

import android.content.Context;
import com.tencent.mm.live.core.view.LiveVideoView;
import d82.s;

/* loaded from: classes13.dex */
public final class i implements r {

    /* renamed from: d, reason: collision with root package name */
    public final Context f432734d;

    /* renamed from: e, reason: collision with root package name */
    public final s f432735e;

    /* renamed from: f, reason: collision with root package name */
    public final d82.c f432736f;

    public i(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f432734d = context;
        this.f432735e = new s(context);
        this.f432736f = new d82.c(context);
    }

    @Override // a82.a
    public void a(e82.a switchParams) {
        kotlin.jvm.internal.o.g(switchParams, "switchParams");
        this.f432736f.a(switchParams);
    }

    @Override // up2.b
    public void b(di5.a onAnimationEndCallback) {
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        s sVar = this.f432735e;
        sVar.getClass();
        sVar.u(onAnimationEndCallback);
    }

    @Override // a82.a
    public void c() {
        this.f432736f.getClass();
        m.f432745a.d();
    }

    @Override // a82.b
    public void e(LiveVideoView renderView, di5.l onFirstFrameRenderCallback, di5.a isDetachInvokeFun) {
        kotlin.jvm.internal.o.g(renderView, "renderView");
        kotlin.jvm.internal.o.g(onFirstFrameRenderCallback, "onFirstFrameRenderCallback");
        kotlin.jvm.internal.o.g(isDetachInvokeFun, "isDetachInvokeFun");
        this.f432735e.e(renderView, onFirstFrameRenderCallback, isDetachInvokeFun);
    }

    @Override // a82.a
    public void f(di5.a onAnimationEndCallback) {
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        d82.c cVar = this.f432736f;
        cVar.getClass();
        cVar.u(onAnimationEndCallback);
    }

    @Override // up2.b
    public void g() {
        this.f432735e.g();
    }

    @Override // a82.b
    public void h(n switchParams) {
        kotlin.jvm.internal.o.g(switchParams, "switchParams");
        this.f432735e.h(switchParams);
        d82.c cVar = this.f432736f;
        cVar.getClass();
        cVar.f13030p = switchParams;
    }

    @Override // a82.b
    public boolean i() {
        return this.f432735e.f13036r;
    }

    @Override // y72.r
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public j d() {
        return this.f432735e.b();
    }
}
