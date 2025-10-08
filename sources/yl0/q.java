package yl0;

import androidx.camera.core.SurfaceRequest;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f437588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f437589e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f437590f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ql0.x f437591g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ql0.y f437592h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(SurfaceRequest surfaceRequest, z zVar, ql0.x xVar, ql0.y yVar, Continuation continuation) {
        super(2, continuation);
        this.f437589e = surfaceRequest;
        this.f437590f = zVar;
        this.f437591g = xVar;
        this.f437592h = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f437589e, this.f437590f, this.f437591g, this.f437592h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437588d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            p pVar = new p(this.f437589e, this.f437590f, this.f437591g, this.f437592h, null);
            this.f437588d = 1;
            if (kotlinx.coroutines.l.g(f3Var, pVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
