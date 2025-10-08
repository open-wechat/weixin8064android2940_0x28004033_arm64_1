package z95;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class r implements TenpaySecureEditText.IPasswdInputChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f442980a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EditHintPasswdView f442981b;

    public r(EditHintPasswdView editHintPasswdView, Context context) {
        this.f442981b = editHintPasswdView;
        this.f442980a = context;
    }

    @Override // com.tenpay.android.wechat.TenpaySecureEditText.IPasswdInputChangeListener
    public void onInputChanged() {
        m2.j("MicroMsg.EditHintPasswdView", "secureEditText input change callback", null);
        EditHintPasswdView editHintPasswdView = this.f442981b;
        if (editHintPasswdView.f200798s) {
            m2.j("MicroMsg.EditHintPasswdView", "onInputChanged accessibilitySecuritySwitchSvrOpen", null);
            editHintPasswdView.f200797r = editHintPasswdView.f200786d.getInputLength();
        } else {
            editHintPasswdView.setContentDescription(this.f442980a.getString(R.string.l3p, editHintPasswdView.f200786d.getInputLength() + ""));
        }
        t tVar = editHintPasswdView.f200792m;
        if (tVar != null) {
            tVar.onInputValidChange(editHintPasswdView.c());
        }
    }
}
