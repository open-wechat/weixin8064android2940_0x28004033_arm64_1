package yb4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeEditorItemContainer f433664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(TimeEditorItemContainer timeEditorItemContainer) {
        super(0);
        this.f433664d = timeEditorItemContainer;
    }

    @Override // di5.a
    public Object invoke() {
        TimeEditorItemContainer timeEditorItemContainer = this.f433664d;
        View.OnClickListener clickListener = timeEditorItemContainer.getClickListener();
        if (clickListener != null) {
            clickListener.onClick(timeEditorItemContainer.f165906w);
        }
        timeEditorItemContainer.removeCallbacks(timeEditorItemContainer.G);
        View view = timeEditorItemContainer.f165906w;
        if (view != null) {
            view.setActivated(false);
        }
        timeEditorItemContainer.f165906w = null;
        timeEditorItemContainer.getTimeEditIcon().setVisibility(4);
        return oh5.f0.f319900a;
    }
}
