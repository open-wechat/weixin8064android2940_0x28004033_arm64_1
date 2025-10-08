package yj1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes4.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f437252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(z0 z0Var) {
        super(0);
        this.f437252d = z0Var;
    }

    @Override // di5.a
    public Object invoke() {
        z0 z0Var = this.f437252d;
        Context context = z0Var.getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = z0Var.getContext().getText(R.string.n3w);
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
