package yj1;

import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;

/* loaded from: classes4.dex */
public final class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BizFansSettingUI f437176d;

    public b1(BizFansSettingUI bizFansSettingUI) {
        this.f437176d = bizFansSettingUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizFansSettingUI bizFansSettingUI = this.f437176d;
        if (!bizFansSettingUI.f88536o || bizFansSettingUI.isFinishing()) {
            return;
        }
        BizFansSettingUI.M6(bizFansSettingUI);
    }
}
