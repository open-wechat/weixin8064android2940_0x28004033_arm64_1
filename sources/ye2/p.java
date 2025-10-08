package ye2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import sf2.j5;
import tw4.t4;

/* loaded from: classes2.dex */
public final class p implements t4 {

    /* renamed from: d */
    public final /* synthetic */ p0 f435178d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f435179e;

    public p(p0 p0Var, BaseFinderFeed baseFinderFeed) {
        this.f435178d = p0Var;
        this.f435179e = baseFinderFeed;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 99) {
            p0 p0Var = this.f435178d;
            List<E> listOfType = p0Var.j().getListOfType(j5.class);
            BaseFinderFeed baseFinderFeed = this.f435179e;
            int iIndexOf = listOfType.indexOf(baseFinderFeed);
            if (iIndexOf >= 0) {
                c52.q.f19659a.d(p0Var.f435180a, baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getObjectNonceId(), baseFinderFeed.getFeedObject().isLiveFeed());
                return;
            }
            m2.j(p0Var.f435182c, "[not interested] pos error=" + iIndexOf + ", feed=" + baseFinderFeed + ", dataList=" + listOfType, null);
        }
    }
}
