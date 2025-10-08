package yj1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansConversationListUI;

/* loaded from: classes9.dex */
public final class i0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizFansConversationListUI f437210d;

    public i0(BizFansConversationListUI bizFansConversationListUI) {
        this.f437210d = bizFansConversationListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        BizFansConversationListUI bizFansConversationListUI = this.f437210d;
        oq4.l.m(bizFansConversationListUI, "brandservice", ".conversation.ui.BizFansSettingUI", bizFansConversationListUI.f88526e);
        return true;
    }
}
