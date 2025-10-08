package zk2;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveProductPairingTagView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveProductPairingView;
import java.util.LinkedList;
import wq4.vs4;
import wq4.ws4;
import wq4.xs4;

/* loaded from: classes2.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveProductPairingView f445802d;

    /* renamed from: e */
    public final /* synthetic */ vs4 f445803e;

    /* renamed from: f */
    public final /* synthetic */ ws4 f445804f;

    public u(FinderLiveProductPairingView finderLiveProductPairingView, vs4 vs4Var, ws4 ws4Var) {
        this.f445802d = finderLiveProductPairingView;
        this.f445803e = vs4Var;
        this.f445804f = ws4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveProductPairingView finderLiveProductPairingView = this.f445802d;
        ViewGroup viewGroup = finderLiveProductPairingView.f118851e;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        vs4 vs4Var = this.f445803e;
        layoutParams.height = (int) ((vs4Var.getInteger(1) / vs4Var.getInteger(2)) * finderLiveProductPairingView.getWidth());
        layoutParams.width = (int) ((vs4Var.getInteger(2) / vs4Var.getInteger(1)) * finderLiveProductPairingView.getHeight());
        viewGroup.setLayoutParams(layoutParams);
        LinkedList<xs4> list = vs4Var.getList(3);
        kotlin.jvm.internal.o.f(list, "getLabel_list(...)");
        for (xs4 xs4Var : list) {
            Context context = finderLiveProductPairingView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FinderLiveProductPairingTagView finderLiveProductPairingTagView = new FinderLiveProductPairingTagView(context);
            kotlin.jvm.internal.o.d(xs4Var);
            finderLiveProductPairingTagView.f118849d.setText(xs4Var.getString(3));
            finderLiveProductPairingTagView.setOnClickListener(new t(xs4Var, finderLiveProductPairingTagView, this.f445804f));
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            float f16 = 0.0f;
            float f17 = xs4Var.getLong(0) > 0 ? xs4Var.getLong(0) / 100.0f : 0.0f;
            if (xs4Var.getLong(1) > 0) {
                f16 = xs4Var.getLong(1) / 100.0f;
            }
            layoutParams2.setMarginStart((int) (f17 * finderLiveProductPairingView.getWidth()));
            layoutParams2.topMargin = (int) (f16 * finderLiveProductPairingView.getHeight());
            finderLiveProductPairingTagView.setLayoutParams(layoutParams2);
            finderLiveProductPairingView.f118851e.addView(finderLiveProductPairingTagView);
        }
    }
}
