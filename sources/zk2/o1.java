package zk2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer, Continuation continuation) {
        super(2, continuation);
        this.f445707d = finderLiveShopPromoteContainer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o1(this.f445707d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o1 o1Var = (o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderLiveShopPromoteContainer finderLiveShopPromoteContainer = this.f445707d;
        u7.g(finderLiveShopPromoteContainer.getContext(), finderLiveShopPromoteContainer.getContext().getString(R.string.mom));
        return oh5.f0.f319900a;
    }
}
