package zk2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m6 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f445678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p6 f445679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f445680f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(p6 p6Var, String str, Continuation continuation) {
        super(1, continuation);
        this.f445679e = p6Var;
        this.f445680f = str;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new m6(this.f445679e, this.f445680f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((m6) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f445678d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f445678d = 1;
            obj = p6.e(this.f445679e, this.f445680f, false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
