package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c0 extends vh5.d {

    /* renamed from: d */
    public Object f445434d;

    /* renamed from: e */
    public Object f445435e;

    /* renamed from: f */
    public Object f445436f;

    /* renamed from: g */
    public Object f445437g;

    /* renamed from: h */
    public long f445438h;

    /* renamed from: i */
    public /* synthetic */ Object f445439i;

    /* renamed from: m */
    public final /* synthetic */ FinderLiveShopCountDownAnimView f445440m;

    /* renamed from: n */
    public int f445441n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(FinderLiveShopCountDownAnimView finderLiveShopCountDownAnimView, Continuation continuation) {
        super(continuation);
        this.f445440m = finderLiveShopCountDownAnimView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445439i = obj;
        this.f445441n |= Integer.MIN_VALUE;
        return FinderLiveShopCountDownAnimView.a(this.f445440m, 0L, null, null, this);
    }
}
