package yb4;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TimeEditorItemContainer f433662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(TimeEditorItemContainer timeEditorItemContainer) {
        super(0);
        this.f433662d = timeEditorItemContainer;
    }

    @Override // di5.a
    public Object invoke() {
        TimeEditorItemContainer timeEditorItemContainer = this.f433662d;
        KeyEvent.Callback callback = timeEditorItemContainer.f165906w;
        if (callback != null && (callback instanceof jk3.s)) {
            di5.l timeEditClickListener = timeEditorItemContainer.getTimeEditClickListener();
            if (timeEditClickListener != null) {
                timeEditClickListener.invoke(((jk3.s) callback).getEditorData());
            }
            timeEditorItemContainer.removeCallbacks(timeEditorItemContainer.G);
            View view = timeEditorItemContainer.f165906w;
            if (view != null) {
                timeEditorItemContainer.p(view, false);
            }
        }
        return oh5.f0.f319900a;
    }
}
