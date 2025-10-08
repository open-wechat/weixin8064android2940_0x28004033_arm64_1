package yj1;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import kotlinx.coroutines.o2;
import wq4.fe3;
import wq4.sq5;

/* loaded from: classes4.dex */
public final class a1 implements h3 {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f437169d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f437170e;

    public a1(kotlin.jvm.internal.c0 c0Var, WeakReference weakReference) {
        this.f437169d = c0Var;
        this.f437170e = weakReference;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o rr5, com.tencent.mm.modelbase.n1 n1Var) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g(n1Var, "<anonymous parameter 4>");
        m2.j("BizFans.BizFansSettingUI", "cgiGetBizFansSetting callback " + i16 + ", " + i17, null);
        kotlin.jvm.internal.c0 c0Var = this.f437169d;
        if (c0Var.f292771d) {
            return 0;
        }
        boolean z16 = true;
        c0Var.f292771d = true;
        WeakReference weakReference = this.f437170e;
        if (i16 != 0 || i17 != 0) {
            BizFansSettingUI bizFansSettingUI = (BizFansSettingUI) weakReference.get();
            if (bizFansSettingUI != null) {
                int i18 = BizFansSettingUI.f88528q;
                if (str != null && !wk5.n0.K(str)) {
                    z16 = false;
                }
                String string = z16 ? bizFansSettingUI.getString(R.string.amc) : str;
                kotlin.jvm.internal.o.d(string);
                tw4.e1.z(bizFansSettingUI, "", string, bizFansSettingUI.getString(R.string.y3), bizFansSettingUI.getString(R.string.sg), new k1(bizFansSettingUI), new l1(bizFansSettingUI));
            }
            return 0;
        }
        com.tencent.mm.protobuf.f fVar = rr5.f66621b.f66604a;
        if (!(fVar instanceof fe3)) {
            m2.s("BizFans.BizFansSettingUI", "not my resp", null);
            return 0;
        }
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetSettingResp");
        fe3 fe3Var = (fe3) fVar;
        BizFansSettingUI bizFansSettingUI2 = (BizFansSettingUI) weakReference.get();
        if (bizFansSettingUI2 != null) {
            o2.a(bizFansSettingUI2.f88535n, null, 1, null);
            com.tencent.mm.ui.base.preference.r preferenceScreen = bizFansSettingUI2.getPreferenceScreen();
            kotlin.jvm.internal.o.d(preferenceScreen);
            ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).m("biz_fans_msg_loading_pref", true);
            LinkedList<sq5> list = fe3Var.f399006d;
            kotlin.jvm.internal.o.f(list, "list");
            for (sq5 sq5Var : list) {
                if (kotlin.jvm.internal.o.b(sq5Var.f410110d, "filter_spam_fansmsg")) {
                    bizFansSettingUI2.f88529e = kotlin.jvm.internal.o.b(sq5Var.f410111e, "0");
                }
                if (kotlin.jvm.internal.o.b(sq5Var.f410110d, "close_notice_fansmsg")) {
                    bizFansSettingUI2.f88530f = kotlin.jvm.internal.o.b(sq5Var.f410111e, "0");
                }
            }
            ((CheckBoxPreference) ((oh5.n) bizFansSettingUI2.f88532h).getValue()).W(bizFansSettingUI2.f88529e);
            ((CheckBoxPreference) ((oh5.n) bizFansSettingUI2.f88533i).getValue()).W(bizFansSettingUI2.f88530f);
        }
        return 0;
    }
}
