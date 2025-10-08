package zf3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class e extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        view(R.layout.c9d, R.id.f43249na2).desc(R.id.f43251na3).checkOn(c.f444605d);
        view(R.layout.c9d, R.id.f43247na0).desc(R.id.f43248na1).checkOn(d.f444606d);
        ViewSetter viewSetterDescFormat = root(R.id.kds).view(R.id.kdu).descFormat(R.string.jpm);
        ViewType viewType = ViewType.Button;
        viewSetterDescFormat.type(viewType).valueByView(R.id.kdv).valueByKey("not_allow_see_sns_permission_cb_key");
        root(R.id.n6q).view(R.id.f42506ke3).descFormat(R.string.jpm).type(viewType).valueByView(R.id.f42507ke4).valueByKey("not_see_sns_permission_tv_key");
        root(R.layout.c9d).view(R.id.f42506ke3).expand(40, 40, 40, 40);
    }
}
