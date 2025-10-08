package yb4;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TimeEditorItemContainer f433623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(TimeEditorItemContainer timeEditorItemContainer) {
        super(0);
        this.f433623d = timeEditorItemContainer;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f433623d.findViewById(R.id.d83);
    }
}
