package yr1;

import android.view.MenuItem;
import com.tencent.mm.plugin.datareport.sample.ScrollSampleUI;

/* loaded from: classes.dex */
public class p implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScrollSampleUI f438938d;

    public p(ScrollSampleUI scrollSampleUI) {
        this.f438938d = scrollSampleUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f438938d.finish();
        return true;
    }
}
