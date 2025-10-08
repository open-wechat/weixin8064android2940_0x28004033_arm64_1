package zd2;

import dz0.qa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f444386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f444387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f444388f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f444387e = str;
        this.f444388f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z5(this.f444387e, this.f444388f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f444386d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            this.f444386d = 1;
            obj = ((f12.a1) qaVar).Ba(this.f444387e, this.f444388f, this);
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
