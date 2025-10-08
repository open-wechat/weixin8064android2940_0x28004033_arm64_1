package yj2;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l0 f437323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(l0 l0Var) {
        super(0);
        this.f437323d = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(View.MeasureSpec.makeMeasureSpec(this.f437323d.f437330d.getContext().getResources().getDimensionPixelOffset(R.dimen.db), 1073741824));
    }
}
