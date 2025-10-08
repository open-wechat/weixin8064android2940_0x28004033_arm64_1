package yj1;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.wechat.mm.biz.y2;
import java.lang.ref.WeakReference;
import wq4.dq5;

/* loaded from: classes4.dex */
public final class i1 implements h3 {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f437211d;

    /* renamed from: e */
    public final /* synthetic */ BizFansSettingUI f437212e;

    /* renamed from: f */
    public final /* synthetic */ WeakReference f437213f;

    /* renamed from: g */
    public final /* synthetic */ String f437214g;

    public i1(kotlin.jvm.internal.c0 c0Var, BizFansSettingUI bizFansSettingUI, WeakReference weakReference, String str) {
        this.f437211d = c0Var;
        this.f437212e = bizFansSettingUI;
        this.f437213f = weakReference;
        this.f437214g = str;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o rr5, com.tencent.mm.modelbase.n1 n1Var) {
        r3 r3Var;
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g(n1Var, "<anonymous parameter 4>");
        m2.j("BizFans.BizFansSettingUI", "setTimelineSetting callback " + i16 + ", " + i17 + ", " + str, null);
        kotlin.jvm.internal.c0 c0Var = this.f437211d;
        if (c0Var.f292771d) {
            return 0;
        }
        BizFansSettingUI bizFansSettingUI = this.f437212e;
        bizFansSettingUI.f88536o = false;
        WeakReference weakReference = this.f437213f;
        BizFansSettingUI bizFansSettingUI2 = (BizFansSettingUI) weakReference.get();
        if (bizFansSettingUI2 != null && (r3Var = bizFansSettingUI2.f88537p) != null) {
            r3Var.dismiss();
            bizFansSettingUI2.f88537p = null;
        }
        boolean z16 = true;
        c0Var.f292771d = true;
        if (!(rr5.f66621b.f66604a instanceof dq5)) {
            m2.s("BizFans.BizFansSettingUI", "not my resp", null);
            return 0;
        }
        if (i16 == 0 && i17 == 0) {
            com.tencent.wechat.iam.biz.y.f203019b.c(y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_NOTIFY, bizFansSettingUI.Q6());
            if (bizFansSettingUI.f88530f != bizFansSettingUI.Q6()) {
                bizFansSettingUI.f88531g = true;
            }
            return 0;
        }
        BizFansSettingUI bizFansSettingUI3 = (BizFansSettingUI) weakReference.get();
        if (bizFansSettingUI3 != null) {
            String str2 = this.f437214g;
            if (wk5.i0.l("biz_fans_msg_hide_disturb_pref", str2, false)) {
                ((CheckBoxPreference) ((oh5.n) bizFansSettingUI3.f88532h).getValue()).Z(!bizFansSettingUI3.P6());
            } else if (wk5.i0.l("biz_fans_remind_pref", str2, false)) {
                ((CheckBoxPreference) ((oh5.n) bizFansSettingUI3.f88533i).getValue()).Z(!bizFansSettingUI3.Q6());
            }
            if (str != null && !wk5.n0.K(str)) {
                z16 = false;
            }
            String string = z16 ? bizFansSettingUI3.getString(R.string.an5) : str;
            kotlin.jvm.internal.o.d(string);
            tw4.e1.z(bizFansSettingUI3, "", string, bizFansSettingUI3.getString(R.string.y3), bizFansSettingUI3.getString(R.string.sg), new o1(bizFansSettingUI3, str2), new p1(bizFansSettingUI3));
        }
        return 0;
    }
}
