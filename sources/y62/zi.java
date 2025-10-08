package y62;

import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zi extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f432350d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi(MMPAGView mMPAGView, Continuation continuation) {
        super(2, continuation);
        this.f432350d = mMPAGView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zi(this.f432350d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zi ziVar = (zi) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ziVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f432350d.g();
        return oh5.f0.f319900a;
    }
}
