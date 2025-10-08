package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FilterView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f438648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FilterView f438649e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(FilterView filterView, Continuation continuation) {
        super(2, continuation);
        this.f438649e = filterView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v2(this.f438649e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438648d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FilterView filterView = this.f438649e;
            i2 i2Var = filterView.f65516g;
            if (i2Var != null) {
                di5.p pVar = filterView.f65517h;
                this.f438648d = 1;
                if (pVar.invoke(i2Var, this) == aVar) {
                    return aVar;
                }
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
