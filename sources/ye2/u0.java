package ye2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMProcessBar;

/* loaded from: classes2.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f435217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(f1 f1Var) {
        super(0);
        this.f435217d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        View view2;
        f1 f1Var = this.f435217d;
        f1Var.e().setVisibility(8);
        f1Var.f435133g = false;
        i75.c loadMoreFooter = f1Var.f().getLoadMoreFooter();
        MMProcessBar mMProcessBar = null;
        MMProcessBar mMProcessBar2 = (loadMoreFooter == null || (view2 = loadMoreFooter.getView()) == null) ? null : (MMProcessBar) view2.findViewById(R.id.ilh);
        if (mMProcessBar2 != null) {
            mMProcessBar2.setVisibility(8);
        }
        i75.c loadMoreFooter2 = f1Var.f().getLoadMoreFooter();
        if (loadMoreFooter2 != null && (view = loadMoreFooter2.getView()) != null) {
            mMProcessBar = (MMProcessBar) view.findViewById(R.id.ilh);
        }
        if (mMProcessBar != null) {
            mMProcessBar.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
