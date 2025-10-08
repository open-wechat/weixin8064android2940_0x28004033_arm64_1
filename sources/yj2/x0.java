package yj2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x0 extends wo.n {

    /* renamed from: d, reason: collision with root package name */
    public final View f437377d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f437378e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f437379f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f437380g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f437377d = itemView;
        this.f437378e = oh5.h.a(v0.f437374d);
        this.f437379f = oh5.h.a(new w0(this));
        View viewFindViewById = itemView.findViewById(R.id.f40213b25);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f437380g = (TextView) viewFindViewById;
    }

    @Override // wo.n
    public void e(int i16, int i17) {
        int iIntValue = ((Number) ((oh5.n) this.f437379f).getValue()).intValue();
        if (i16 < iIntValue) {
            i16 = iIntValue;
        }
        super.e(i16, i17);
    }
}
