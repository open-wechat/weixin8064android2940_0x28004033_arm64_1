package yg4;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f436630d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        TextView textView = it instanceof TextView ? (TextView) it : null;
        return Boolean.valueOf(!(String.valueOf(textView != null ? textView.getText() : null).length() == 0));
    }
}
