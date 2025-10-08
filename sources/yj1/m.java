package yj1;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansBlackListUI;

/* loaded from: classes3.dex */
public final class m implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizFansBlackListUI f437225d;

    public m(BizFansBlackListUI bizFansBlackListUI) {
        this.f437225d = bizFansBlackListUI;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1001, 0, this.f437225d.getString(R.string.bfh));
    }
}
