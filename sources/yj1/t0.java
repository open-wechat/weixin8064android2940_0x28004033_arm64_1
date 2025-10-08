package yj1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes9.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f437251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(z0 z0Var) {
        super(0);
        this.f437251d = z0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = z0.K;
        z0 z0Var = this.f437251d;
        z0Var.b();
        Context context = z0Var.getContext();
        int i17 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = z0Var.getContext().getText(R.string.n3x);
        b4Var.b(R.raw.check_mark_regular);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
