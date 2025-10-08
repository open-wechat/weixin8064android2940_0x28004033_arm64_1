package yq0;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes6.dex */
public final class n1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final FrameLayout f438577d;

    /* renamed from: e */
    public final MMRoundCornerImageView f438578e;

    /* renamed from: f */
    public final TextView f438579f;

    /* renamed from: g */
    public final ProgressBar f438580g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(q1 q1Var, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.rkc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f438577d = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.rk7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f438578e = (MMRoundCornerImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.rk_);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f438579f = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.rk9);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f438580g = (ProgressBar) viewFindViewById4;
    }
}
