package yf3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k0 f435686d = new k0();

    public k0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.dyw);
        TextView textView2 = (TextView) it.findViewById(R.id.dyx);
        StringBuilder sb6 = new StringBuilder();
        yi1.e eVar = yi1.e.f437041a;
        kotlin.jvm.internal.o.d(textView2);
        sb6.append(eVar.f(textView2));
        sb6.append(", ");
        kotlin.jvm.internal.o.d(textView);
        sb6.append(eVar.f(textView));
        return sb6.toString();
    }
}
