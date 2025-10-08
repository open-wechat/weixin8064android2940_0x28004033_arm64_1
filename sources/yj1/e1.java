package yj1;

import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes4.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BizFansSettingUI f437195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(BizFansSettingUI bizFansSettingUI) {
        super(0);
        this.f437195d = bizFansSettingUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = this.f437195d.getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("biz_fans_msg_hide_disturb_pref");
        kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.CheckBoxPreference");
        return (CheckBoxPreference) preferenceH;
    }
}
