package yf3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f435710d = new l0();

    public l0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.cb9);
        yi1.e eVar = yi1.e.f437041a;
        kotlin.jvm.internal.o.d(textView);
        return String.valueOf(eVar.f(textView));
    }
}
