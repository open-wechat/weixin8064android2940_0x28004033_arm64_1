package zp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f446557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f446558e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f446559f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e1 f446560g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(v0 v0Var, MJTime mJTime, e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f446558e = v0Var;
        this.f446559f = mJTime;
        this.f446560g = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f446558e, this.f446559f, this.f446560g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f446557d;
        v0 v0Var = this.f446558e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = v0Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            MJTime seekTime = this.f446559f;
            kotlin.jvm.internal.o.f(seekTime, "$seekTime");
            this.f446557d = 1;
            if (y8.T3(y8VarG3, null, seekTime, true, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        pb pbVarL3 = v0Var.L3();
        String string = v0Var.getContext().getString(R.string.lmj);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, this.f446560g.f446564a);
        return oh5.f0.f319900a;
    }
}
