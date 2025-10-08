package zk2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o0 f445649d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(o0 o0Var) {
        super(0);
        this.f445649d = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f445649d.d().findViewById(R.id.d0k);
        textView.setTextSize(2, 12.0f);
        return textView;
    }
}
