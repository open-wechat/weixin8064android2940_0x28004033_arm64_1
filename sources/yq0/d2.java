package yq0;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes6.dex */
public final class d2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final FrameLayout f438493d;

    /* renamed from: e */
    public final MMRoundCornerImageView f438494e;

    /* renamed from: f */
    public final TextView f438495f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(g2 g2Var, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.e4x);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f438493d = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.rkp);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f438494e = (MMRoundCornerImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.rkq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f438495f = (TextView) viewFindViewById3;
    }
}
