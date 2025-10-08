package yf3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f435529d = new f0();

    public f0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MMNeat7extView mMNeat7extView = (MMNeat7extView) it.findViewById(R.id.aro);
        TextView textView = (TextView) it.findViewById(R.id.arp);
        TextView textView2 = (TextView) it.findViewById(R.id.cbk);
        StringBuilder sb6 = new StringBuilder();
        yi1.e eVar = yi1.e.f437041a;
        kotlin.jvm.internal.o.d(mMNeat7extView);
        sb6.append(mMNeat7extView.getVisibility() == 0 ? mMNeat7extView.a().toString() : "");
        sb6.append(", ");
        kotlin.jvm.internal.o.d(textView);
        sb6.append(eVar.f(textView));
        sb6.append(", ");
        kotlin.jvm.internal.o.d(textView2);
        sb6.append(eVar.f(textView2));
        return sb6.toString();
    }
}
