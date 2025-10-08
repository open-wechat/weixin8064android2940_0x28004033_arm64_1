package yf3;

import android.view.MenuItem;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class oc implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435807d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f435808e;

    public oc(ud udVar, TextView textView) {
        this.f435807d = udVar;
        this.f435808e = textView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            ud udVar = this.f435807d;
            ud.C3(udVar, 3, 0);
            udVar.M3("", "");
            this.f435808e.setVisibility(8);
        }
    }
}
