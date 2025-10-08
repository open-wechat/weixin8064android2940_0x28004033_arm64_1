package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class s1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441748d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f441749e;

    /* renamed from: f, reason: collision with root package name */
    public int f441750f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t1 f441751g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(Continuation continuation, t1 t1Var, f4 f4Var) {
        super(3, continuation);
        this.f441751g = t1Var;
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        kotlinx.coroutines.flow.k create = (kotlinx.coroutines.flow.k) obj;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(create, "$this$create");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        s1 s1Var = new s1(continuation, this.f441751g, null);
        s1Var.f441748d = create;
        s1Var.f441749e = obj2;
        return s1Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441750f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f441748d;
            m1 m1Var = (m1) this.f441749e;
            t1 t1Var = this.f441751g;
            x1 x1Var = t1Var.f441768f;
            y2 y2Var = m1Var.f441632a;
            x1Var.getClass();
            kotlinx.coroutines.flow.j jVar = y2Var.f441838g;
            x1 x1Var2 = t1Var.f441768f;
            j3 j3Var = new j3(jVar, new n1(x1Var2, m1Var.f441632a, x1Var2.f441809b));
            this.f441750f = 1;
            if (kVar.emit(j3Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
