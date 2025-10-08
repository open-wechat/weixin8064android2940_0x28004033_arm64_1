package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f441798d;

    /* renamed from: e, reason: collision with root package name */
    public Object f441799e;

    /* renamed from: f, reason: collision with root package name */
    public Object f441800f;

    /* renamed from: g, reason: collision with root package name */
    public int f441801g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y2 f441802h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(y2 y2Var, Continuation continuation) {
        super(2, continuation);
        this.f441802h = y2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new w2(this.f441802h, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((w2) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        y2 y2Var;
        z2 z2Var;
        Object obj2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441801g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                y2Var = this.f441802h;
                z2Var = y2Var.f441836e;
                kotlinx.coroutines.sync.d dVar = z2Var.f441853a;
                this.f441798d = z2Var;
                this.f441799e = dVar;
                this.f441800f = y2Var;
                this.f441801g = 1;
                kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar;
                Object objB = kVar.b(null, this);
                obj2 = kVar;
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return oh5.f0.f319900a;
                }
                y2Var = (y2) this.f441800f;
                Object obj3 = (kotlinx.coroutines.sync.d) this.f441799e;
                z2Var = (z2) this.f441798d;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            }
            c3 c3Var = z2Var.f441854b;
            kotlinx.coroutines.flow.j0 j0Var = new kotlinx.coroutines.flow.j0(new b3(c3Var, null), kotlinx.coroutines.flow.l.f(c3Var.f441438h));
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            a1 a1Var = a1.PREPEND;
            this.f441798d = null;
            this.f441799e = null;
            this.f441800f = null;
            this.f441801g = 2;
            if (y2Var.b(j0Var, a1Var, this) == aVar) {
                return aVar;
            }
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            throw th6;
        }
    }
}
