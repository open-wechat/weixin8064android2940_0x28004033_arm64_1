package yu;

import android.view.MenuItem;
import com.tencent.mm.feature.brandecs.timeline.ui.EcsTLTestUI;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EcsTLTestUI f439698d;

    public b(EcsTLTestUI ecsTLTestUI) {
        this.f439698d = ecsTLTestUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f439698d.finish();
        return true;
    }
}
