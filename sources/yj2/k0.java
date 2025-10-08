package yj2;

import android.view.View;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l0 f437327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var) {
        super(0);
        this.f437327d = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(View.MeasureSpec.makeMeasureSpec((int) ((Number) ((oh5.n) this.f437327d.f437331e).getValue()).doubleValue(), Integer.MIN_VALUE));
    }
}
