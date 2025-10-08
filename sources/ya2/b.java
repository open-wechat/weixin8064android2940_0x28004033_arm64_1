package ya2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class b extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h */
    public final tb2.e f433391h;

    /* renamed from: i */
    public View f433392i;

    /* renamed from: m */
    public final View f433393m;

    /* renamed from: n */
    public final va2.p f433394n;

    /* renamed from: o */
    public final View f433395o;

    /* renamed from: p */
    public final View f433396p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, tb2.e liveData, ab2.b service) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(service, "service");
        this.f433391h = liveData;
        View view = this.f433392i;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View inviteListLayout = view.findViewById(R.id.qtx);
        this.f433393m = inviteListLayout;
        kotlin.jvm.internal.o.f(inviteListLayout, "inviteListLayout");
        this.f433394n = new va2.p(inviteListLayout, liveData, service, new t92.c(new t92.a(context.getResources().getColor(R.color.vu), new Rect(0, 0, 0, 1), t92.b.f362741e, null, 8, null)), new a(this, context));
        View view2 = this.f433392i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        this.f433395o = view2.findViewById(R.id.nhc);
        View view3 = this.f433392i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        this.f433396p = view3.findViewById(R.id.imn);
        this.f111735g.c(context.getResources().getDrawable(R.drawable.cle));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.ba4;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.hky);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f433392i = rootView;
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (nk.b(rootView.getContext()).y * 2) / 3;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        this.f433394n.b();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        this.f433394n.f();
    }
}
