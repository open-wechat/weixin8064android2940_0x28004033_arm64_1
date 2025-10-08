package yf5;

import android.view.View;
import com.tencent.xweb.n1;

/* loaded from: classes14.dex */
public class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436272d;

    public w0(a1 a1Var) {
        this.f436272d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        n1 n1Var = gg5.t0.f247072c;
        if (n1Var != null) {
            n1Var.b(1749L, 10L, 1L);
        }
        this.f436272d.A(0.75d);
    }
}
