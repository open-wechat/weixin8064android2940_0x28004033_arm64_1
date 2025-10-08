package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;

/* loaded from: classes.dex */
public class s implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f435917d;

    public s(t tVar) {
        this.f435917d = tVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            AddDescriptionUI.N6(this.f435917d.f435951d, 1);
        }
    }
}
