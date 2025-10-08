package yf3;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class q0 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.a1_);
        ViewSetter viewSetterView = root(R.id.ane).view(R.id.ane);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.a1p);
        configHelperRoot.view(R.id.ane).type(viewType).descFormat(R.string.amq).valueByKey("biz_timeline_profile_menu_selected_msg");
        configHelperRoot.view(R.id.ann).type(viewType).descFormat(R.string.amq).valueByKey("biz_timeline_profile_menu_selected_video");
        root(R.layout.a1o).view(R.id.cc_).descFormat(R.string.anf).valueByView(R.id.an1).valueByView(R.id.an0).valueByView(R.id.an5).disableChildren();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        root(R.id.l9n).view(R.id.l9n).desc(new b32.f1(context));
        root(R.layout.a0w).view(R.id.cbr).desc(d0.f435474d).disableChildren().type(viewType);
        root(R.layout.a0x).view(R.id.cc0).desc(e0.f435502d).disableChildren().type(viewType);
        root(R.layout.a0y).view(R.id.cbz).desc(f0.f435529d).disableChildren().type(viewType);
        root(R.layout.a0m).view(R.id.dyl).desc(g0.f435556d).disableChildren().type(viewType);
        root(R.layout.a0p).view(R.id.dyu).desc(h0.f435598d).disableChildren().type(viewType);
        root(R.layout.a0q).view(R.id.dyu).desc(i0.f435631d).disableChildren().type(viewType);
        root(R.layout.a0n).view(R.id.dyu).desc(j0.f435655d).disableChildren().type(viewType);
        root(R.layout.a0r).view(R.id.dyu).desc(k0.f435686d).disableChildren().type(viewType);
        root(R.layout.a0z).view(R.id.cb9).desc(l0.f435710d).disableChildren();
        view(R.id.fq, R.id.fq).type(viewType).desc(new m0(this));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.cav);
        ViewSetter viewSetterView2 = configHelperRoot2.view(R.id.cct);
        ViewType viewType2 = ViewType.TextView;
        viewSetterView2.type(viewType2).descFormat(R.string.jpl).valueByView(R.id.cct);
        configHelperRoot2.view(R.id.ccr).type(viewType2).descFormat(R.string.jpl).valueByView(R.id.ccr);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.id.bz);
        configHelperRoot3.view(R.id.lu3).type(viewType);
        configHelperRoot3.view(R.id.jp_).type(viewType);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.layout.a2l);
        configHelperRoot4.view(R.id.cfc).type(viewType2).descFormat(R.string.jpl).valueByKey("contact_profile_sex_icon");
        configHelperRoot4.view(R.id.cf7).type(viewType2).descFormat(R.string.jpl).valueByView(R.id.cf7);
        configHelperRoot4.view(R.id.cf0).type(viewType2).descFormat(R.string.jpl).valueByView(R.id.cf0);
        configHelperRoot4.view(R.id.cfd).type(viewType2).descFormat(R.string.jpl).valueByView(R.id.cfd);
        configHelperRoot4.view(R.id.cf2).type(viewType2).descFormat(R.string.jpl).valueByView(R.id.cf2);
        configHelperRoot4.view(R.id.cf6).type(viewType2).descFormat(R.string.jpl).valueByView(R.id.cf6);
        configHelperRoot4.view(R.id.cfe).type(viewType2).descFormat(R.string.jpl).valueByView(R.id.cfe);
        root(R.layout.bz_).view(android.R.id.title).type(viewType2).descFormat(R.string.jpl).valueByView(android.R.id.title);
        root(R.layout.bz_).view(R.id.rt).type(viewType2).descFormat(R.string.jpl).valueByView(R.id.rt);
        root(R.layout.bze).view(R.id.eb3).type(viewType).descFormat(R.string.jpm).valueByView(R.id.obc).valueByView(R.id.rt).disableChildren();
        root(R.layout.byv).view(R.id.m7k).type(viewType).desc(n0.f435761d).checkOn(o0.f435784d, p0.f435815d).disableChildren();
    }
}
