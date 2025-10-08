package z15;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f441091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q43.f f441092e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q43.i f441093f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q43.h f441094g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z16, q43.f fVar, q43.i iVar, q43.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f441091d = z16;
        this.f441092e = fVar;
        this.f441093f = iVar;
        this.f441094g = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f441091d, this.f441092e, this.f441093f, this.f441094g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q43.f fVar = this.f441092e;
        fVar.c();
        this.f441093f.a(fVar, this.f441094g);
        return f0.f319900a;
    }
}
