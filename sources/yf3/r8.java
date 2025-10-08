package yf3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;

/* loaded from: classes7.dex */
public class r8 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ t8 f435898d;

    public r8(t8 t8Var) {
        this.f435898d = t8Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        t8 t8Var = this.f435898d;
        if (itemId == 1) {
            a9 a9Var = t8Var.f435966f;
            a9Var.a(a9Var.f435374e.K.h1());
            return;
        }
        if (itemId == 5) {
            NormalUserFooterPreference normalUserFooterPreference = t8Var.f435966f.f435374e;
            Context context = normalUserFooterPreference.f186180d;
            tw4.e1.t(context, context.getString(com.tencent.mm.storage.d3.d4(normalUserFooterPreference.K.h1()) ? R.string.bfe : R.string.bfd), t8Var.f435966f.f435374e.f186180d.getString(R.string.bfc), new q8(this), null);
        } else {
            if (itemId != 8) {
                return;
            }
            a9 a9Var2 = t8Var.f435966f;
            NormalUserFooterPreference normalUserFooterPreference2 = a9Var2.f435374e;
            nt0.b2.C0(normalUserFooterPreference2.K);
            normalUserFooterPreference2.K.r3();
            if (normalUserFooterPreference2.W) {
                normalUserFooterPreference2.f144977z1.setVisibility(8);
                a9Var2.f();
            }
        }
    }
}
