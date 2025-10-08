package yb4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeEditorItemContainer f433630d;

    public e0(TimeEditorItemContainer timeEditorItemContainer) {
        this.f433630d = timeEditorItemContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kj3.r rVar;
        TimeEditorItemContainer timeEditorItemContainer = this.f433630d;
        timeEditorItemContainer.getItemLayout().removeView(timeEditorItemContainer.f165905v);
        View view = timeEditorItemContainer.f165906w;
        kj3.x xVar = view instanceof kj3.x ? (kj3.x) view : null;
        if (xVar != null) {
            kj3.y yVar = xVar.f290689m;
            if (yVar != null && (rVar = yVar.f290702q) != null) {
                rVar.b();
            }
            xVar.f290690n = false;
        }
        di5.l itemChangeListener = timeEditorItemContainer.getItemChangeListener();
        if (itemChangeListener != null) {
            itemChangeListener.invoke(timeEditorItemContainer.f165905v);
        }
        timeEditorItemContainer.f165905v = null;
        timeEditorItemContainer.f165906w = null;
    }
}
