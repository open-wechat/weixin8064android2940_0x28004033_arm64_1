package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o3 extends vh5.l implements di5.l {

    /* renamed from: d */
    public int f441674d;

    /* renamed from: e */
    public final /* synthetic */ q3 f441675e;

    /* renamed from: f */
    public final /* synthetic */ j3 f441676f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(q3 q3Var, j3 j3Var, Continuation continuation) {
        super(1, continuation);
        this.f441675e = q3Var;
        this.f441676f = j3Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new o3(this.f441675e, this.f441676f, completion);
    }

    @Override // di5.l
    public final Object invoke(Object obj) {
        return ((o3) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441674d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j3 j3Var = this.f441676f;
            this.f441675e.f441714b = j3Var.f441592b;
            kotlinx.coroutines.flow.j jVar = j3Var.f441591a;
            n3 n3Var = new n3(this);
            this.f441674d = 1;
            if (jVar.a(n3Var, this) == aVar) {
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
