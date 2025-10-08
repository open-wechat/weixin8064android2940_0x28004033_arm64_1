package ye2;

import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f435127d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var) {
        super(0);
        this.f435127d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f1 f1Var = this.f435127d;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) f1Var.h().findViewById(R.id.qqk);
        wxRecyclerView.f(new d1(f0Var, f1Var));
        return wxRecyclerView;
    }
}
