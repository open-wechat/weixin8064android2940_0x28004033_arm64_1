package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f445460d;

    /* renamed from: e, reason: collision with root package name */
    public long f445461e;

    /* renamed from: f, reason: collision with root package name */
    public long f445462f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f445463g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445464h;

    /* renamed from: i, reason: collision with root package name */
    public int f445465i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(FinderLiveShopHotSellView finderLiveShopHotSellView, Continuation continuation) {
        super(continuation);
        this.f445464h = finderLiveShopHotSellView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445463g = obj;
        this.f445465i |= Integer.MIN_VALUE;
        return FinderLiveShopHotSellView.m(this.f445464h, 0L, 0L, this);
    }
}
