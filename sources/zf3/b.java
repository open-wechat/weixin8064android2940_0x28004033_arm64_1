package zf3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterView = root(R.layout.cba).view(R.id.g6k);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).descFormat(R.string.amq).valueByKey("title_num_1");
        root(R.layout.cba).view(R.id.mfv).type(viewType).descFormat(R.string.amq).valueByKey("title_num_2");
        root(R.layout.cba).view(R.id.o5y).type(viewType).descFormat(R.string.amq).valueByKey("title_num_3");
        root(R.layout.cba).view(R.id.gd6).type(viewType).descFormat(R.string.amq).valueByKey("title_num_4");
    }
}
