package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;

/* loaded from: classes.dex */
public class c implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f435437d;

    public c(d dVar) {
        this.f435437d = dVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            AddDescriptionUI.N6(this.f435437d.f435473d, 2);
        }
    }
}
