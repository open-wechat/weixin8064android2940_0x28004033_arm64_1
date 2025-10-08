package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f444297d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f444298e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a5 f444299f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(a5 a5Var, Continuation continuation) {
        super(2, continuation);
        this.f444299f = a5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w4 w4Var = new w4(this.f444299f, continuation);
        w4Var.f444298e = obj;
        return w4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        kotlinx.coroutines.x0 x0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f444297d;
        a5 a5Var = this.f444299f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var3 = (kotlinx.coroutines.x0) this.f444298e;
            kotlinx.coroutines.q2 q2Var = a5Var.f443576n;
            if (q2Var == null) {
                x0Var = x0Var3;
                a5Var.f443576n = kotlinx.coroutines.l.d(x0Var, null, null, new v4(a5Var, null), 3, null);
                return oh5.f0.f319900a;
            }
            this.f444298e = x0Var3;
            this.f444297d = 1;
            if (kotlinx.coroutines.u2.d(q2Var, this) == aVar) {
                return aVar;
            }
            x0Var2 = x0Var3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var2 = (kotlinx.coroutines.x0) this.f444298e;
            ResultKt.throwOnFailure(obj);
        }
        x0Var = x0Var2;
        a5Var.f443576n = kotlinx.coroutines.l.d(x0Var, null, null, new v4(a5Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
