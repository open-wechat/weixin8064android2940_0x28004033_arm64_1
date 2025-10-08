package zk2;

import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class x5 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingSkuList f445859a;

    public x5(FinderLiveShoppingSkuList finderLiveShoppingSkuList) {
        this.f445859a = finderLiveShoppingSkuList;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            FinderLiveShoppingSkuList.b(this.f445859a);
        }
    }
}
