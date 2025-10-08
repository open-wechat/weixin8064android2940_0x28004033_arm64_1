package zp0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f446586d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gp0.n f446587e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(v0 v0Var, gp0.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f446586d = v0Var;
        this.f446587e = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f446586d, this.f446587e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i0 i0Var = (i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        g gVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v0 v0Var = this.f446586d;
        oq0.g gVar2 = v0Var.L;
        if (gVar2 == null) {
            kotlin.jvm.internal.o.o("coverThumbnailProvider");
            throw null;
        }
        gp0.n nVar = this.f446587e;
        gVar2.f(nVar.f255126a);
        oq0.g gVar3 = v0Var.L;
        if (gVar3 == null) {
            kotlin.jvm.internal.o.o("coverThumbnailProvider");
            throw null;
        }
        gVar3.b(nVar.f255126a);
        oq0.g gVar4 = v0Var.L;
        if (gVar4 == null) {
            kotlin.jvm.internal.o.o("coverThumbnailProvider");
            throw null;
        }
        oq0.p pVarD = gVar4.d(nVar.f255126a);
        if (pVarD != null && (gVar = (g) v0Var.f65158w) != null) {
            gVar.E(nVar.f255126a, pVarD);
        }
        return oh5.f0.f319900a;
    }
}
