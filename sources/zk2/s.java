package zk2;

import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveOneWayHorizontalBounceView;

/* loaded from: classes12.dex */
public final class s extends p55.h {

    /* renamed from: b */
    public final /* synthetic */ FinderLiveOneWayHorizontalBounceView f445773b;

    public s(FinderLiveOneWayHorizontalBounceView finderLiveOneWayHorizontalBounceView) {
        this.f445773b = finderLiveOneWayHorizontalBounceView;
    }

    @Override // p55.h
    public boolean a(p55.l overScroll, View child, int i16) {
        kotlin.jvm.internal.o.g(overScroll, "overScroll");
        kotlin.jvm.internal.o.g(child, "child");
        int supportedDirection = this.f445773b.getSupportedDirection();
        if (supportedDirection != 0) {
            if (supportedDirection == 1 && i16 != 8) {
                return false;
            }
        } else if (i16 != 4) {
            return false;
        }
        return true;
    }
}
