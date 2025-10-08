package zk2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f445569d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(o0 o0Var) {
        super(0);
        this.f445569d = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f445569d.d().findViewById(R.id.d0h);
        textView.setTextSize(2, 12.0f);
        return textView;
    }
}
