package zk2;

import android.os.Vibrator;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;

/* loaded from: classes3.dex */
public final class b6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingSkuList f445432d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(FinderLiveShoppingSkuList finderLiveShoppingSkuList) {
        super(1);
        this.f445432d = finderLiveShoppingSkuList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int i16 = FinderLiveShoppingSkuList.f118910p;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShoppingSkuList", "on bounce offset = " + iIntValue, null);
        FinderLiveShoppingSkuList finderLiveShoppingSkuList = this.f445432d;
        if (iIntValue < (-is4.a.b(finderLiveShoppingSkuList.getContext(), 40))) {
            Vibrator vibrator = finderLiveShoppingSkuList.f118915h;
            if (vibrator != null) {
                vibrator.vibrate(10L);
            }
            di5.a onLoadMoreCallback = finderLiveShoppingSkuList.getOnLoadMoreCallback();
            if (onLoadMoreCallback != null) {
                onLoadMoreCallback.invoke();
            }
            FinderLiveShoppingSkuList.a(finderLiveShoppingSkuList);
        }
        return oh5.f0.f319900a;
    }
}
