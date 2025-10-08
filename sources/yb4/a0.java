package yb4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes10.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TimeEditorItemContainer f433621d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(TimeEditorItemContainer timeEditorItemContainer) {
        super(0);
        this.f433621d = timeEditorItemContainer;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f433621d.findViewById(R.id.d82);
    }
}
