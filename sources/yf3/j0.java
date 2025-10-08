package yf3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f435655d = new j0();

    public j0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.dyw);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) it.findViewById(R.id.dyv);
        StringBuilder sb6 = new StringBuilder();
        yi1.e eVar = yi1.e.f437041a;
        kotlin.jvm.internal.o.d(mMNeat7extView);
        sb6.append(mMNeat7extView.getVisibility() == 0 ? mMNeat7extView.a().toString() : "");
        sb6.append(", ");
        kotlin.jvm.internal.o.d(textView);
        sb6.append(eVar.f(textView));
        return sb6.toString();
    }
}
