package yf3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.profile.ui.IconWidgetPreference;

/* loaded from: classes.dex */
public class s4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f435927d;

    /* renamed from: e */
    public final /* synthetic */ b5 f435928e;

    public s4(b5 b5Var, String str) {
        this.f435928e = b5Var;
        this.f435927d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        b5 b5Var = this.f435928e;
        com.tencent.mm.ui.base.preference.r rVar = b5Var.f435396e;
        if (rVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetBizInfo", "LazyGetAvatar screen is null", null);
            return;
        }
        IconWidgetPreference iconWidgetPreference = (IconWidgetPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_info_kf_worker");
        if (iconWidgetPreference == null || b5Var.f435396e == null) {
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(this.f435927d);
        if (bitmapA != null) {
            iconWidgetPreference.M = bitmapA;
            ImageView imageView = iconWidgetPreference.K;
            if (imageView != null) {
                imageView.setImageBitmap(bitmapA);
            }
            ((com.tencent.mm.ui.base.preference.h0) b5Var.f435396e).notifyDataSetChanged();
        }
    }
}
