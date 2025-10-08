package z4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f441681d;

    /* renamed from: e */
    public Object f441682e;

    /* renamed from: f */
    public int f441683f;

    /* renamed from: g */
    public final /* synthetic */ kotlinx.coroutines.flow.j f441684g;

    /* renamed from: h */
    public final /* synthetic */ Object f441685h;

    /* renamed from: i */
    public final /* synthetic */ di5.q f441686i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(kotlinx.coroutines.flow.j jVar, Object obj, di5.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f441684g = jVar;
        this.f441685h = obj;
        this.f441686i = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        p0 p0Var = new p0(this.f441684g, this.f441685h, this.f441686i, completion);
        p0Var.f441681d = obj;
        return p0Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((p0) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        kotlinx.coroutines.flow.k kVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441683f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar2 = (kotlinx.coroutines.flow.k) this.f441681d;
            h0Var = new kotlin.jvm.internal.h0();
            Object obj2 = this.f441685h;
            h0Var.f292782d = obj2;
            this.f441681d = kVar2;
            this.f441682e = h0Var;
            this.f441683f = 1;
            if (kVar2.emit(obj2, this) == aVar) {
                return aVar;
            }
            kVar = kVar2;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            h0Var = (kotlin.jvm.internal.h0) this.f441682e;
            kVar = (kotlinx.coroutines.flow.k) this.f441681d;
            ResultKt.throwOnFailure(obj);
        }
        o0 o0Var = new o0(this, kVar, h0Var);
        this.f441681d = null;
        this.f441682e = null;
        this.f441683f = 2;
        if (this.f441684g.a(o0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
