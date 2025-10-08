package zk2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o0 f445554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(o0 o0Var) {
        super(0);
        this.f445554d = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f445554d.d().findViewById(R.id.d0c);
        textView.setTextSize(2, 12.0f);
        return textView;
    }
}
