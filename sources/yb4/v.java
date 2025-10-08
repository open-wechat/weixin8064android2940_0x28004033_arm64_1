package yb4;

import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TimeEditorItemContainer f433668d;

    public v(TimeEditorItemContainer timeEditorItemContainer) {
        this.f433668d = timeEditorItemContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TimeEditorItemContainer timeEditorItemContainer = this.f433668d;
        timeEditorItemContainer.p(timeEditorItemContainer.f165906w, false);
        di5.l timeEditMenuChangeListener = timeEditorItemContainer.getTimeEditMenuChangeListener();
        if (timeEditMenuChangeListener != null) {
            timeEditMenuChangeListener.invoke(Boolean.FALSE);
        }
    }
}
