package zk2;

import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingSkuList f445816d;

    public u5(FinderLiveShoppingSkuList finderLiveShoppingSkuList) {
        this.f445816d = finderLiveShoppingSkuList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList$attachLoadMoreItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveShoppingSkuList finderLiveShoppingSkuList = this.f445816d;
        di5.a onLoadMoreCallback = finderLiveShoppingSkuList.getOnLoadMoreCallback();
        if (onLoadMoreCallback != null) {
            onLoadMoreCallback.invoke();
        }
        FinderLiveShoppingSkuList.a(finderLiveShoppingSkuList);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList$attachLoadMoreItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
