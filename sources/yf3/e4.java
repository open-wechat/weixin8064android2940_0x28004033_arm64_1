package yf3;

import android.graphics.Bitmap;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactSocialInfoUI;

/* loaded from: classes7.dex */
public class e4 implements rt.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelavatar.l0 f435507a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f435508b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f435509c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactSocialInfoUI f435510d;

    public e4(ContactSocialInfoUI contactSocialInfoUI, com.tencent.mm.modelavatar.l0 l0Var, String str, String str2) {
        this.f435510d = contactSocialInfoUI;
        this.f435507a = l0Var;
        this.f435508b = str;
        this.f435509c = str2;
    }

    @Override // rt.g0
    public int a(int i16, int i17) {
        this.f435507a.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSocialInfoUI", "onSceneEnd: errType=%d, errCode=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        ContactSocialInfoUI contactSocialInfoUI = this.f435510d;
        if (i16 == 0 && i17 == 0) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            Bitmap bitmapJ = com.tencent.mm.modelavatar.b1.da().j(this.f435508b);
            int i18 = ContactSocialInfoUI.f144947t;
            if (contactSocialInfoUI.O6(this.f435509c, bitmapJ)) {
                a.makeText(contactSocialInfoUI.getContext(), contactSocialInfoUI.getContext().getString(R.string.bgt), 0).show();
                return 0;
            }
        }
        a.makeText(contactSocialInfoUI.getContext(), contactSocialInfoUI.getContext().getString(R.string.bgr), 0).show();
        return 0;
    }
}
