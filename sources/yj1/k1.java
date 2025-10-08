package yj1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;

/* loaded from: classes4.dex */
public final class k1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizFansSettingUI f437221d;

    public k1(BizFansSettingUI bizFansSettingUI) {
        this.f437221d = bizFansSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        int i17 = BizFansSettingUI.f88528q;
        this.f437221d.N6();
    }
}
