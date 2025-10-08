package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c2 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441424d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f441425e;

    /* renamed from: f, reason: collision with root package name */
    public int f441426f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y2 f441427g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a1 f441428h;

    /* renamed from: i, reason: collision with root package name */
    public Object f441429i;

    /* renamed from: m, reason: collision with root package name */
    public int f441430m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(Continuation continuation, y2 y2Var, a1 a1Var) {
        super(3, continuation);
        this.f441427g = y2Var;
        this.f441428h = a1Var;
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        kotlinx.coroutines.flow.k create = (kotlinx.coroutines.flow.k) obj;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(create, "$this$create");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        c2 c2Var = new c2(continuation, this.f441427g, this.f441428h);
        c2Var.f441424d = create;
        c2Var.f441425e = obj2;
        return c2Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.k kVar;
        int iIntValue;
        z2 z2Var;
        Object obj2;
        kotlinx.coroutines.flow.j b2Var;
        a1 a1Var = this.f441428h;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441426f;
        y2 y2Var = this.f441427g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kVar = (kotlinx.coroutines.flow.k) this.f441424d;
                iIntValue = ((Number) this.f441425e).intValue();
                z2Var = y2Var.f441836e;
                kotlinx.coroutines.sync.d dVar = z2Var.f441853a;
                this.f441424d = kVar;
                this.f441425e = z2Var;
                this.f441429i = dVar;
                this.f441430m = iIntValue;
                this.f441426f = 1;
                kotlinx.coroutines.sync.k kVar2 = (kotlinx.coroutines.sync.k) dVar;
                Object objB = kVar2.b(null, this);
                obj2 = kVar2;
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
                iIntValue = this.f441430m;
                Object obj3 = (kotlinx.coroutines.sync.d) this.f441429i;
                z2Var = (z2) this.f441425e;
                kVar = (kotlinx.coroutines.flow.k) this.f441424d;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            }
            c3 c3Var = z2Var.f441854b;
            if (kotlin.jvm.internal.o.b(c3Var.f441441k.b(a1Var), x0.f441806b)) {
                b2Var = new kotlinx.coroutines.flow.p(new t0[0]);
            } else {
                if (!(c3Var.f441441k.b(a1Var) instanceof v0)) {
                    c3Var.f(a1Var, x0.f441807c);
                }
                ((kotlinx.coroutines.sync.k) obj2).d(null);
                b2Var = new b2(kotlinx.coroutines.flow.l.i(y2Var.f441832a, iIntValue == 0 ? 0 : 1), iIntValue);
            }
            this.f441424d = null;
            this.f441425e = null;
            this.f441429i = null;
            this.f441426f = 2;
            if (b2Var.a(kVar, this) == aVar) {
                return aVar;
            }
            return oh5.f0.f319900a;
        } finally {
            ((kotlinx.coroutines.sync.k) obj2).d(null);
        }
    }
}
