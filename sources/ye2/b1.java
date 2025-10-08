package ye2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.ui.widget.MMProcessBar;

/* loaded from: classes2.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f435115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(f1 f1Var) {
        super(0);
        this.f435115d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        MMProcessBar mMProcessBar;
        View view2;
        MMProcessBar mMProcessBar2;
        f1 f1Var = this.f435115d;
        FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) f1Var.h().findViewById(R.id.qqj);
        finderRefreshLayout.setOnSimpleAction(new a1(f1Var));
        i75.d refreshHeader = finderRefreshLayout.getRefreshHeader();
        if (refreshHeader != null && (view2 = refreshHeader.getView()) != null && (mMProcessBar2 = (MMProcessBar) view2.findViewById(R.id.lr5)) != null) {
            mMProcessBar2.setBackgroundResource(R.drawable.akq);
        }
        i75.c loadMoreFooter = finderRefreshLayout.getLoadMoreFooter();
        if (loadMoreFooter != null && (view = loadMoreFooter.getView()) != null && (mMProcessBar = (MMProcessBar) view.findViewById(R.id.ilh)) != null) {
            mMProcessBar.setBackgroundResource(R.drawable.akq);
        }
        return finderRefreshLayout;
    }
}
