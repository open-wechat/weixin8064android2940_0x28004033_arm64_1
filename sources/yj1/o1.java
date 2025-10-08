package yj1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes4.dex */
public final class o1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizFansSettingUI f437234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f437235e;

    public o1(BizFansSettingUI bizFansSettingUI, String str) {
        this.f437234d = bizFansSettingUI;
        this.f437235e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        int i17 = BizFansSettingUI.f88528q;
        BizFansSettingUI bizFansSettingUI = this.f437234d;
        ((CheckBoxPreference) ((oh5.n) bizFansSettingUI.f88532h).getValue()).Z(bizFansSettingUI.P6());
        ((CheckBoxPreference) ((oh5.n) bizFansSettingUI.f88533i).getValue()).Z(bizFansSettingUI.Q6());
        bizFansSettingUI.R6(bizFansSettingUI.O6(), this.f437235e);
        BizFansSettingUI.M6(bizFansSettingUI);
    }
}
