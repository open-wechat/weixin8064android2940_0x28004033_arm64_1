package zk2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;

/* loaded from: classes3.dex */
public final class y5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingSkuList f445885d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(FinderLiveShoppingSkuList finderLiveShoppingSkuList) {
        super(0);
        this.f445885d = finderLiveShoppingSkuList;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveShoppingSkuList finderLiveShoppingSkuList = this.f445885d;
        View viewInflate = LayoutInflater.from(finderLiveShoppingSkuList.getContext()).inflate(R.layout.ddg, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.pyr)).setLineSpacing(0.0f, 0.8f);
        s65.a1.h(viewInflate, new x5(finderLiveShoppingSkuList));
        return viewInflate;
    }
}
