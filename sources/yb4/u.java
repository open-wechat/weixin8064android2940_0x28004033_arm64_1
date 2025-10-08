package yb4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TimeEditorItemContainer f433667d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(TimeEditorItemContainer timeEditorItemContainer) {
        super(1);
        this.f433667d = timeEditorItemContainer;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        di5.l itemChangeListener = this.f433667d.getItemChangeListener();
        if (itemChangeListener != null) {
            itemChangeListener.invoke(it);
        }
        return oh5.f0.f319900a;
    }
}
