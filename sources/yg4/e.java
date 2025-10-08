package yg4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class e extends MMBaseAccessibilityConfig {

    /* renamed from: d, reason: collision with root package name */
    public String f436634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f436634d = "";
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.bl8);
        configHelperRoot.focusFirst(R.id.onj);
        configHelperRoot.view(R.id.hds).disable();
        configHelperRoot.view(R.id.kq5).desc(R.string.kob);
        configHelperRoot.view(R.id.onj).talkOn(new d(this));
    }
}
