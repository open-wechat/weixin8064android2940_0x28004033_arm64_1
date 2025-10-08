package yr1;

import android.view.MenuItem;
import com.tencent.mm.plugin.datareport.sample.KotlinSampleUI;

/* loaded from: classes.dex */
public final class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KotlinSampleUI f438935d;

    public c(KotlinSampleUI kotlinSampleUI) {
        this.f438935d = kotlinSampleUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f438935d.finish();
        return true;
    }
}
