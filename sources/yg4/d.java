package yg4;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e f436633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(1);
        this.f436633d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        View it = (View) obj;
        o.g(it, "it");
        e eVar = this.f436633d;
        String str = eVar.f436634d;
        boolean z17 = it instanceof TextView;
        TextView textView = z17 ? (TextView) it : null;
        if (o.b(str, String.valueOf(textView != null ? textView.getText() : null))) {
            z16 = false;
        } else {
            TextView textView2 = z17 ? (TextView) it : null;
            eVar.f436634d = String.valueOf(textView2 != null ? textView2.getText() : null);
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
