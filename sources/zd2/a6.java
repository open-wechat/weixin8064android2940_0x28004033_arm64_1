package zd2;

import dz0.qa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f443577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f443578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f443579f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f443578e = str;
        this.f443579f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a6(this.f443578e, this.f443579f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443577d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            this.f443577d = 1;
            obj = ((f12.a1) qaVar).Ba(this.f443578e, this.f443579f, this);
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
