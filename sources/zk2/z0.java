package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f445887d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f445888e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445889f;

    /* renamed from: g, reason: collision with root package name */
    public int f445890g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(FinderLiveShopHotSellView finderLiveShopHotSellView, Continuation continuation) {
        super(continuation);
        this.f445889f = finderLiveShopHotSellView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445888e = obj;
        this.f445890g |= Integer.MIN_VALUE;
        return FinderLiveShopHotSellView.k(this.f445889f, null, this);
    }
}
