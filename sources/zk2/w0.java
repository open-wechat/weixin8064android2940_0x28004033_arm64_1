package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f445828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445829e;

    /* renamed from: f, reason: collision with root package name */
    public int f445830f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(FinderLiveShopHotSellView finderLiveShopHotSellView, Continuation continuation) {
        super(continuation);
        this.f445829e = finderLiveShopHotSellView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445828d = obj;
        this.f445830f |= Integer.MIN_VALUE;
        return FinderLiveShopHotSellView.c(this.f445829e, null, this);
    }
}
