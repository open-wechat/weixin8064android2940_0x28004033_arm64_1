package zz1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f448423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f448424e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f448425f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 a0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f448424e = a0Var;
        this.f448425f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f448424e, this.f448425f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f448423d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f448423d = 1;
            if (this.f448424e.Q3(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f448425f.invoke();
        return f0.f319900a;
    }
}
