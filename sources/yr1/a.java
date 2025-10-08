package yr1;

import android.view.MenuItem;
import com.tencent.mm.plugin.datareport.sample.CgiReportDebugUI;

/* loaded from: classes.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CgiReportDebugUI f438932d;

    public a(CgiReportDebugUI cgiReportDebugUI) {
        this.f438932d = cgiReportDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f438932d.finish();
        return true;
    }
}
