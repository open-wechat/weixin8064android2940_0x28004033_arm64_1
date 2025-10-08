package yj2;

import android.view.View;

/* loaded from: classes3.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x0 f437375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var) {
        super(0);
        this.f437375d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(View.MeasureSpec.makeMeasureSpec((int) ((Number) ((oh5.n) this.f437375d.f437378e).getValue()).doubleValue(), Integer.MIN_VALUE));
    }
}
