package zk2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445683d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer, Continuation continuation) {
        super(2, continuation);
        this.f445683d = finderLiveShopPromoteContainer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f445683d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n1 n1Var = (n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderLiveShopPromoteContainer finderLiveShopPromoteContainer = this.f445683d;
        u7.h(finderLiveShopPromoteContainer.getContext(), finderLiveShopPromoteContainer.getContext().getString(R.string.mon));
        return oh5.f0.f319900a;
    }
}
