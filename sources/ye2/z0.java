package ye2;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f435228d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(f1 f1Var) {
        super(0);
        this.f435228d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f435228d;
        View viewFindViewById = f1Var.h().findViewById(R.id.m2_);
        viewFindViewById.setOnClickListener(new y0(f1Var, viewFindViewById));
        return viewFindViewById;
    }
}
