package z4;

import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f441406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(c3 c3Var, Continuation continuation) {
        super(2, continuation);
        this.f441406d = c3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new a3(this.f441406d, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        a3 a3Var = (a3) create(obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c3 c3Var = this.f441406d;
        ((zk5.o) c3Var.f441439i).offer(new Integer(c3Var.f441437g));
        return oh5.f0.f319900a;
    }
}
