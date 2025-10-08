package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveProductListOptionView;

/* loaded from: classes3.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f445558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(b5 b5Var) {
        super(0);
        this.f445558d = b5Var;
    }

    @Override // di5.a
    public Object invoke() {
        b5 b5Var = this.f445558d;
        FinderLiveProductListOptionView finderLiveProductListOptionView = b5Var.A;
        if (finderLiveProductListOptionView == null) {
            kotlin.jvm.internal.o.o("descendingOptionBtn");
            throw null;
        }
        finderLiveProductListOptionView.a(true);
        FinderLiveProductListOptionView finderLiveProductListOptionView2 = b5Var.f445431z;
        if (finderLiveProductListOptionView2 != null) {
            finderLiveProductListOptionView2.a(false);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("ascendingOptionBtn");
        throw null;
    }
}
