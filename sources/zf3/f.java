package zf3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.m_3);
        configHelperRoot.view(R.id.f43015mc5).disable();
        ViewSetter viewSetterDescFormat = configHelperRoot.view(R.id.jp7).descFormat(R.string.jpl);
        ViewType viewType = ViewType.Button;
        viewSetterDescFormat.type(viewType).valueByView(R.id.jp8).clickAs(R.id.jp8).disableChildren();
        ViewSetter viewSetterValueByView = configHelperRoot.view(R.id.hsf).descFormat(R.string.jpl).valueByView(R.id.hsf);
        ViewType viewType2 = ViewType.TextView;
        viewSetterValueByView.type(viewType2);
        configHelperRoot.view(R.id.nxx).descFormat(R.string.jpl).valueByView(R.id.nxx).type(viewType2);
        configHelperRoot.view(R.id.kdt).descFormat(R.string.jpl).valueByView(R.id.kdt).type(viewType2);
        configHelperRoot.view(R.id.kdv).descFormat(R.string.jpl).valueByView(R.id.kdv).type(viewType2);
        configHelperRoot.view(R.id.f42507ke4).descFormat(R.string.jpl).valueByView(R.id.f42507ke4).type(viewType2);
        configHelperRoot.view(R.id.f42926m00).descFormat(R.string.jpl).valueByView(R.id.f42926m00).type(viewType2);
        configHelperRoot.view(R.id.lu5).descFormat(R.string.jpl).valueByView(R.id.lu5).type(viewType2);
        configHelperRoot.view(R.id.nxw).descFormat(R.string.jpm).type(viewType2).valueByView(R.id.nxx).valueByView(R.id.nxu).clickAs(R.id.nxx).clickAs(R.id.nxu).disableChildren();
        view(R.id.mnm, R.id.mnm).type(viewType);
    }
}
