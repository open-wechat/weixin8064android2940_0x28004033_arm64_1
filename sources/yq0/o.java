package yq0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes6.dex */
public final class o extends r0 {

    /* renamed from: d */
    public final Context f438582d;

    /* renamed from: e */
    public final FrameLayout f438583e;

    /* renamed from: f */
    public final MMRoundCornerImageView f438584f;

    /* renamed from: g */
    public final TextView f438585g;

    /* renamed from: h */
    public final View f438586h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u uVar, View view) {
        super(view, null);
        kotlin.jvm.internal.o.g(view, "view");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f438582d = context;
        View viewFindViewById = view.findViewById(R.id.rdf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f438583e = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.rdd);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f438584f = (MMRoundCornerImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.rde);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f438585g = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.rdc);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f438586h = viewFindViewById4;
    }
}
