package zk2;

import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class z5 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingSkuList f445903a;

    public z5(FinderLiveShoppingSkuList finderLiveShoppingSkuList) {
        this.f445903a = finderLiveShoppingSkuList;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            FinderLiveShoppingSkuList.b(this.f445903a);
        }
    }
}
