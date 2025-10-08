package zp0;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes3.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f446624d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(v0 v0Var) {
        super(0);
        this.f446624d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = this.f446624d;
        Activity context = v0Var.getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = v0Var.getContext().getString(R.string.m_8);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
