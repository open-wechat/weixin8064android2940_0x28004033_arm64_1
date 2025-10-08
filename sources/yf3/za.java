package yf3;

import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;

/* loaded from: classes3.dex */
public final class za extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f436149d;

    /* renamed from: e */
    public final /* synthetic */ RecommendDeleteContactUI f436150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(RecommendDeleteContactUI recommendDeleteContactUI, Continuation continuation) {
        super(2, continuation);
        this.f436150e = recommendDeleteContactUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new za(this.f436150e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((za) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        int i16 = this.f436149d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            RecommendDeleteContactUI recommendDeleteContactUI = this.f436150e;
            kotlinx.coroutines.flow.e3 e3Var = recommendDeleteContactUI.A.f391607e;
            ya yaVar = new ya(recommendDeleteContactUI);
            this.f436149d = 1;
            if (((kotlinx.coroutines.flow.k2) e3Var).a(yaVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
