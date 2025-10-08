package z4;

import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f441414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(c3 c3Var, Continuation continuation) {
        super(2, continuation);
        this.f441414d = c3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new b3(this.f441414d, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        b3 b3Var = (b3) create(obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c3 c3Var = this.f441414d;
        ((zk5.o) c3Var.f441438h).offer(new Integer(c3Var.f441436f));
        return oh5.f0.f319900a;
    }
}
