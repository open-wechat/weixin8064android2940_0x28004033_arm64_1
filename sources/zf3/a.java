package zf3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        view(R.id.leu, R.id.leu).desc(R.string.a6x);
        view(R.id.lfg, R.id.lfg).desc(R.string.hpz);
        root(R.layout.bz9).view(R.id.mes).expand(40, 5, 40, 0);
        root(R.layout.bz8).view(R.id.jlx).descFormat(R.string.jpn).valueByView(android.R.id.title).valueByView(R.id.o58).valueByView(android.R.id.summary).disableChildren();
        root(R.layout.c0j).view(android.R.id.title).type(ViewType.Button).descFormat(R.string.amq).valueByKey("title_key");
    }
}
