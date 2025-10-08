package zk4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44809a43);
        ViewSetter viewSetterView = configHelperRoot.view(R.id.nuk);
        ViewType viewType = ViewType.CheckBox;
        viewSetterView.type(viewType).desc(R.id.nuc).checkOn(a.f445926d);
        configHelperRoot.view(R.id.a9j).type(viewType).desc(R.id.a9i).checkOn(b.f445927d);
    }
}
