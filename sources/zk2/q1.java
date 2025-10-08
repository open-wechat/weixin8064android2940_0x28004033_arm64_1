package zk2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;

/* loaded from: classes3.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445734d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer) {
        super(0);
        this.f445734d = finderLiveShopPromoteContainer;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f445734d.getProductRecordPlayView().findViewById(R.id.rep);
        textView.setTextSize(2, 12.0f);
        return textView;
    }
}
