package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class h4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441560d;

    /* renamed from: e, reason: collision with root package name */
    public int f441561e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i4 f441562f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(i4 i4Var, Continuation continuation) {
        super(2, continuation);
        this.f441562f = i4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        h4 h4Var = new h4(this.f441562f, completion);
        h4Var.f441560d = obj;
        return h4Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h4) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441561e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f441560d;
            i4 i4Var = this.f441562f;
            n4 n4Var = new n4(x0Var, i4Var.f441579f);
            di5.p pVar = i4Var.f441578e.f441596g.f441611f;
            this.f441561e = 1;
            if (pVar.invoke(n4Var, this) == aVar) {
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
