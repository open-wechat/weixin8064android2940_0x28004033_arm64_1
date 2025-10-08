package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441761d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f441762e;

    /* renamed from: f, reason: collision with root package name */
    public int f441763f;

    public t(Continuation continuation) {
        super(3, continuation);
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        d1 prev = (d1) obj;
        d1 next = (d1) obj2;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(prev, "prev");
        kotlin.jvm.internal.o.g(next, "next");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        t tVar = new t(continuation);
        tVar.f441761d = prev;
        tVar.f441762e = next;
        return tVar.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441763f;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d1 d1Var = (d1) this.f441761d;
            ResultKt.throwOnFailure(obj);
            return d1Var;
        }
        ResultKt.throwOnFailure(obj);
        d1 d1Var2 = (d1) this.f441761d;
        d1 d1Var3 = (d1) this.f441762e;
        this.f441761d = d1Var3;
        this.f441763f = 1;
        Object objB = ((a5.r) d1Var2.f441453a.f441614c.f1099a.getValue()).f1073a.b(this);
        Object obj2 = oh5.f0.f319900a;
        if (objB != aVar) {
            objB = obj2;
        }
        if (objB != aVar) {
            objB = obj2;
        }
        if (objB != aVar) {
            objB = obj2;
        }
        if (objB == aVar) {
            obj2 = objB;
        }
        return obj2 == aVar ? aVar : d1Var3;
    }
}
