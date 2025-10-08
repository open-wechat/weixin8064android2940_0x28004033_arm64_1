package yf3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;

/* loaded from: classes7.dex */
public class x7 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f436072d;

    /* renamed from: e */
    public final /* synthetic */ NormalProfileHeaderPreference f436073e;

    public x7(NormalProfileHeaderPreference normalProfileHeaderPreference, String str) {
        this.f436073e = normalProfileHeaderPreference;
        this.f436072d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.b0.e(this.f436072d);
            Context context = this.f436073e.P;
            tw4.e1.V(context, context.getString(R.string.st));
        }
    }
}
