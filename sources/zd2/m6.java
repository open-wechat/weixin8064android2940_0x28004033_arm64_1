package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f443944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g6 f443945e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(g6 g6Var, Continuation continuation) {
        super(2, continuation);
        this.f443945e = g6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m6(this.f443945e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443944d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f443944d = 1;
            if (kotlinx.coroutines.j1.b(30000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        StringBuilder sb6 = new StringBuilder("job cancel timeout await, state = ");
        g6 g6Var = this.f443945e;
        sb6.append(g6Var.f443805a);
        com.tencent.mm.sdk.platformtools.m2.j("LiveToastManagerSlice", sb6.toString(), null);
        kotlinx.coroutines.e1 e1Var = g6Var.f443808d;
        if (e1Var != null) {
            kotlinx.coroutines.o2.a(e1Var, null, 1, null);
        }
        g6Var.f443807c.invoke();
        return oh5.f0.f319900a;
    }
}
