package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;

/* loaded from: classes.dex */
public class p implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f435814d;

    public p(q qVar) {
        this.f435814d = qVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            AddDescriptionUI.N6(this.f435814d.f435836d, 0);
        }
    }
}
