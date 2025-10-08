package zp0;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;

/* loaded from: classes6.dex */
public final class b1 implements qr0.b {

    /* renamed from: a */
    public final /* synthetic */ v0 f446547a;

    /* renamed from: b */
    public final /* synthetic */ pq0.a0 f446548b;

    /* renamed from: c */
    public final /* synthetic */ CaptionTimelineView f446549c;

    public b1(v0 v0Var, pq0.a0 a0Var, CaptionTimelineView captionTimelineView) {
        this.f446547a = v0Var;
        this.f446548b = a0Var;
        this.f446549c = captionTimelineView;
    }

    @Override // qr0.b
    public void a(double d16, qr0.s source) {
        kotlin.jvm.internal.o.g(source, "source");
        int iOrdinal = source.ordinal();
        v0 v0Var = this.f446547a;
        if (iOrdinal == 1 || iOrdinal == 2) {
            kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new z0(this.f446547a, d16, this.f446548b, this.f446549c, null), 3, null);
        } else if (iOrdinal == 3) {
            kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new a1(d16, this.f446548b, this.f446549c, this.f446547a, null), 3, null);
        }
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        CaptionView captionViewN4 = v0Var.n4();
        if (captionViewN4 != null) {
            View view = captionViewN4.f65240f;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = ((int) d16) + captionViewN4.f65248q;
            view.setLayoutParams(layoutParams2);
        }
        l1.h(v0Var);
    }
}
