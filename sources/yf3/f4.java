package yf3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.ContactSocialInfoUI;

/* loaded from: classes7.dex */
public class f4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactSocialInfoUI f435537d;

    public f4(ContactSocialInfoUI contactSocialInfoUI) {
        this.f435537d = contactSocialInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = ContactSocialInfoUI.f144947t;
        this.f435537d.N6();
        nt0.n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_PROFILE_WEIDIANINFO_ALERT_INT, 1);
    }
}
