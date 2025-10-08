package zk2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;

/* loaded from: classes3.dex */
public final class a6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingSkuList f445402d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(FinderLiveShoppingSkuList finderLiveShoppingSkuList) {
        super(0);
        this.f445402d = finderLiveShoppingSkuList;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveShoppingSkuList finderLiveShoppingSkuList = this.f445402d;
        View viewInflate = LayoutInflater.from(finderLiveShoppingSkuList.getContext()).inflate(R.layout.ddh, (ViewGroup) null);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMarginEnd(is4.a.a(viewInflate.getContext(), 12.0f));
        viewInflate.setLayoutParams(marginLayoutParams);
        s65.a1.h(viewInflate, new z5(finderLiveShoppingSkuList));
        return viewInflate;
    }
}
