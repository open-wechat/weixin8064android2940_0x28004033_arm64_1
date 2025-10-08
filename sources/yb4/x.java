package yb4;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;
import tw4.t4;

/* loaded from: classes10.dex */
public final class x implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeEditorItemContainer f433672d;

    public x(TimeEditorItemContainer timeEditorItemContainer) {
        this.f433672d = timeEditorItemContainer;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kj3.r rVar;
        kotlin.jvm.internal.o.g(menuItem, "<anonymous parameter 0>");
        TimeEditorItemContainer timeEditorItemContainer = this.f433672d;
        timeEditorItemContainer.getItemLayout().removeView(timeEditorItemContainer.f165906w);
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
            itemChangeListener.invoke(timeEditorItemContainer.f165906w);
        }
        timeEditorItemContainer.post(timeEditorItemContainer.G);
    }
}
