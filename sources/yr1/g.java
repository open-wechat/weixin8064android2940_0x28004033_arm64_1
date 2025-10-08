package yr1;

import android.view.MenuItem;
import com.tencent.mm.plugin.datareport.sample.SampleUI;

/* loaded from: classes.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SampleUI f438937d;

    public g(SampleUI sampleUI) {
        this.f438937d = sampleUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f438937d.finish();
        return true;
    }
}
