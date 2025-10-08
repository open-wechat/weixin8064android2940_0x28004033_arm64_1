package yf3;

import com.tencent.mm.plugin.profile.ui.ContactInfoUI;

/* loaded from: classes7.dex */
public class i1 implements s35.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435632d;

    public i1(ContactInfoUI contactInfoUI) {
        this.f435632d = contactInfoUI;
    }

    @Override // s35.k
    public void h6(int i16) {
        ContactInfoUI contactInfoUI = this.f435632d;
        if (contactInfoUI.f144923v || contactInfoUI.f144924w) {
            contactInfoUI.K.setPadding(0, i16, 0, 0);
        }
    }
}
