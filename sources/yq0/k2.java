package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FilterView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f438550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FilterView f438551e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i2 f438552f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(FilterView filterView, i2 i2Var, Continuation continuation) {
        super(2, continuation);
        this.f438551e = filterView;
        this.f438552f = i2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(this.f438551e, this.f438552f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438550d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.p pVar = this.f438551e.f65517h;
            this.f438550d = 1;
            if (pVar.invoke(this.f438552f, this) == aVar) {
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
