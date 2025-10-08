package yo;

import com.tencent.mm.api.QueryImageData;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f438065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ QueryImageData f438066e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f438067f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(QueryImageData queryImageData, StringBuilder sb6, Continuation continuation) {
        super(2, continuation);
        this.f438066e = queryImageData;
        this.f438067f = sb6;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f438066e, this.f438067f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438065d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r0 r0Var = r0.f438043a;
            String string = this.f438067f.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            this.f438065d = 1;
            if (r0.b(r0Var, this.f438066e, string, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
