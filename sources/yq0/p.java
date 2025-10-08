package yq0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes6.dex */
public final class p extends r0 {

    /* renamed from: d */
    public final Context f438593d;

    /* renamed from: e */
    public final FrameLayout f438594e;

    /* renamed from: f */
    public final MMRoundCornerImageView f438595f;

    /* renamed from: g */
    public final TextView f438596g;

    /* renamed from: h */
    public final View f438597h;

    /* renamed from: i */
    public final ProgressBar f438598i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, View view) {
        super(view, null);
        kotlin.jvm.internal.o.g(view, "view");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f438593d = context;
        View viewFindViewById = view.findViewById(R.id.rdl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f438594e = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.rdb);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f438595f = (MMRoundCornerImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.rdh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f438596g = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.sf9);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f438597h = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.rdg);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f438598i = (ProgressBar) viewFindViewById5;
    }
}
