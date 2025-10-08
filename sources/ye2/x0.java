package ye2;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMProcessBar;

/* loaded from: classes2.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f435223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(f1 f1Var) {
        super(0);
        this.f435223d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMProcessBar) this.f435223d.h().findViewById(R.id.imm);
    }
}
