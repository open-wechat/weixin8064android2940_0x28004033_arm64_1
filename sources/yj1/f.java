package yj1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansBlackListUI;

/* loaded from: classes3.dex */
public final class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizFansBlackListUI f437196d;

    public f(BizFansBlackListUI bizFansBlackListUI) {
        this.f437196d = bizFansBlackListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f437196d.finish();
        return true;
    }
}
