package yb4;

import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes10.dex */
public final class y implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeEditorItemContainer f433673d;

    public y(TimeEditorItemContainer timeEditorItemContainer) {
        this.f433673d = timeEditorItemContainer;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        TimeEditorItemContainer timeEditorItemContainer = this.f433673d;
        timeEditorItemContainer.post(timeEditorItemContainer.G);
        timeEditorItemContainer.getClass();
    }
}
