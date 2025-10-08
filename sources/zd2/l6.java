package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f443935d;

    public l6(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l6(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        new l6((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443935d;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new oh5.d();
        }
        ResultKt.throwOnFailure(obj);
        this.f443935d = 1;
        kotlinx.coroutines.j1.a(this);
        return aVar;
    }
}
