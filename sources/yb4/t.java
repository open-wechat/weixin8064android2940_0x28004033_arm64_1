package yb4;

import android.view.KeyEvent;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeEditorItemContainer f433666d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(TimeEditorItemContainer timeEditorItemContainer) {
        super(0);
        this.f433666d = timeEditorItemContainer;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l readTextListener;
        TimeEditorItemContainer timeEditorItemContainer = this.f433666d;
        timeEditorItemContainer.getDeleteViewGroup().setVisibility(8);
        timeEditorItemContainer.removeCallbacks(timeEditorItemContainer.G);
        timeEditorItemContainer.getTimeEditIcon().setVisibility(4);
        KeyEvent.Callback callback = timeEditorItemContainer.f165906w;
        jk3.s sVar = callback instanceof jk3.s ? (jk3.s) callback : null;
        if (sVar != null && (readTextListener = timeEditorItemContainer.getReadTextListener()) != null) {
            readTextListener.invoke(sVar.getEditorData());
        }
        return oh5.f0.f319900a;
    }
}
