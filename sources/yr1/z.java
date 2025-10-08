package yr1;

import android.view.MenuItem;
import com.tencent.mm.plugin.datareport.sample.ViewLayoutSampleUI;

/* loaded from: classes.dex */
public class z implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewLayoutSampleUI f438940d;

    public z(ViewLayoutSampleUI viewLayoutSampleUI) {
        this.f438940d = viewLayoutSampleUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f438940d.finish();
        return true;
    }
}
