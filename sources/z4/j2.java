package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f441588d;

    /* renamed from: e */
    public final /* synthetic */ p2 f441589e;

    /* renamed from: f */
    public final /* synthetic */ m4 f441590f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(p2 p2Var, m4 m4Var, Continuation continuation) {
        super(2, continuation);
        this.f441589e = p2Var;
        this.f441590f = m4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new j2(this.f441589e, this.f441590f, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j2) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441588d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarF = kotlinx.coroutines.flow.l.f(this.f441589e.f441691h.f441835d);
            i2 i2Var = new i2(this);
            this.f441588d = 1;
            if (((kotlinx.coroutines.flow.e) jVarF).a(i2Var, this) == aVar) {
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
