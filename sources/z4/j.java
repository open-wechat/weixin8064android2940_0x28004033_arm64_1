package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441580d;

    /* renamed from: e, reason: collision with root package name */
    public int f441581e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f441582f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f441583g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, kotlinx.coroutines.flow.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f441582f = lVar;
        this.f441583g = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        j jVar = new j(this.f441582f, this.f441583g, completion);
        jVar.f441580d = obj;
        return jVar;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441581e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f441580d;
            if (this.f441582f.f441613b.compareAndSet(false, true)) {
                this.f441581e = 1;
                Object objA = this.f441583g.a(new kotlinx.coroutines.flow.b2(kVar, new kotlin.jvm.internal.f0()), this);
                if (objA != uh5.a.f373049d) {
                    objA = f0Var;
                }
                if (objA == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
