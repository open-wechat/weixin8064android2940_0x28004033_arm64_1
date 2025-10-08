package yb4;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TimeEditorItemContainer f433626d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(TimeEditorItemContainer timeEditorItemContainer) {
        super(0);
        this.f433626d = timeEditorItemContainer;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f433626d.findViewById(R.id.d84);
    }
}
