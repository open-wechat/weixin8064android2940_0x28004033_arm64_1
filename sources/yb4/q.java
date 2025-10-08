package yb4;

import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes10.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeEditorItemContainer f433663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(TimeEditorItemContainer timeEditorItemContainer) {
        super(0);
        this.f433663d = timeEditorItemContainer;
    }

    @Override // di5.a
    public Object invoke() {
        TimeEditorItemContainer timeEditorItemContainer = this.f433663d;
        timeEditorItemContainer.removeCallbacks(timeEditorItemContainer.G);
        ((i1) ((z) timeEditorItemContainer.H).invoke(timeEditorItemContainer.getDialogTitle(), timeEditorItemContainer.getDialogMenu())).u();
        timeEditorItemContainer.f165905v = null;
        return oh5.f0.f319900a;
    }
}
