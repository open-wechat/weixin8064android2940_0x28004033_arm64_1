package yj1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class w extends wm.j {

    /* renamed from: n, reason: collision with root package name */
    public final MMRoundCornerImageView f437255n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f437256o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f437257p;

    /* renamed from: q, reason: collision with root package name */
    public final WeImageView f437258q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f437259r;

    /* renamed from: s, reason: collision with root package name */
    public final TextView f437260s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f437261t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(View view) {
        super(view, null, 2, null);
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.a9o);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f437255n = (MMRoundCornerImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.civ);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f437256o = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.cua);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f437257p = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.nh8);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f437258q = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.o7m);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f437259r = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.o_5);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f437260s = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.o_4);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f437261t = (TextView) viewFindViewById7;
    }
}
