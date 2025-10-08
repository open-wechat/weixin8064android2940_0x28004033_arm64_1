package ye2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f435166d;

    /* renamed from: e, reason: collision with root package name */
    public int f435167e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f435168f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f435169g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(kotlin.jvm.internal.c0 c0Var, p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f435168f = c0Var;
        this.f435169g = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f435168f, this.f435169g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.c0 c0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f435167e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.c0 c0Var2 = this.f435168f;
            this.f435166d = c0Var2;
            this.f435167e = 1;
            Object objC = p0.c(this.f435169g, this);
            if (objC == aVar) {
                return aVar;
            }
            c0Var = c0Var2;
            obj = objC;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = (kotlin.jvm.internal.c0) this.f435166d;
            ResultKt.throwOnFailure(obj);
        }
        c0Var.f292771d = ((Boolean) obj).booleanValue();
        return oh5.f0.f319900a;
    }
}
