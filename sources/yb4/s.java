package yb4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeEditorItemContainer f433665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(TimeEditorItemContainer timeEditorItemContainer) {
        super(0);
        this.f433665d = timeEditorItemContainer;
    }

    @Override // di5.a
    public Object invoke() {
        TimeEditorItemContainer timeEditorItemContainer = this.f433665d;
        timeEditorItemContainer.getDeleteViewGroup().setVisibility(8);
        timeEditorItemContainer.removeCallbacks(timeEditorItemContainer.G);
        timeEditorItemContainer.getTimeEditIcon().setVisibility(4);
        di5.l showCaptionDialogListener = timeEditorItemContainer.getShowCaptionDialogListener();
        if (showCaptionDialogListener != null) {
            View view = timeEditorItemContainer.f165906w;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.CaptionItemView");
            showCaptionDialogListener.invoke((hj3.h) view);
        }
        return oh5.f0.f319900a;
    }
}
