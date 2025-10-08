package yq0;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes6.dex */
public final class x2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final FrameLayout f438662d;

    /* renamed from: e */
    public final MMRoundCornerImageView f438663e;

    /* renamed from: f */
    public final TextView f438664f;

    /* renamed from: g */
    public final ProgressBar f438665g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(a3 a3Var, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.rwe);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f438662d = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.rw9);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f438663e = (MMRoundCornerImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.rwb);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f438664f = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.rwa);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f438665g = (ProgressBar) viewFindViewById4;
    }
}
