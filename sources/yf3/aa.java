package yf3;

import com.tencent.mm.plugin.profile.ui.OpenIMKefuProfileSettingUI;
import di5.a;

/* loaded from: classes4.dex */
public final class aa extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ OpenIMKefuProfileSettingUI f435375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(OpenIMKefuProfileSettingUI openIMKefuProfileSettingUI) {
        super(0);
        this.f435375d = openIMKefuProfileSettingUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f435375d.getIntent().getStringExtra("kefu_username");
    }
}
