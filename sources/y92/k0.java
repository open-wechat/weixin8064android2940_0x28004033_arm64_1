package y92;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class k0 extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final tb2.e f433076h;

    /* renamed from: i, reason: collision with root package name */
    public final wa2.o0 f433077i;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f433078m;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f433079n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f433080o;

    /* renamed from: p, reason: collision with root package name */
    public l92.a f433081p;

    /* renamed from: q, reason: collision with root package name */
    public View f433082q;

    /* renamed from: r, reason: collision with root package name */
    public final di5.p f433083r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, tb2.e buContext, wa2.o0 server) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(server, "server");
        this.f433076h = buContext;
        this.f433077i = server;
        HashMap map = new HashMap();
        this.f433078m = map;
        this.f433079n = new HashMap();
        this.f433080o = new HashMap();
        i0 i0Var = new i0(this, context);
        this.f433083r = i0Var;
        View view = this.f433082q;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById = view.findViewById(R.id.qtz);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        map.put(1, new ta2.c(viewFindViewById, i0Var));
        View view2 = this.f433082q;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = view2.findViewById(R.id.qub);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            this.f433078m.put(Integer.valueOf(i16 + 2), new ta2.c(viewGroup.getChildAt(i16), this.f433083r));
        }
        View view3 = this.f433082q;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById3 = view3.findViewById(R.id.quc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById3;
        int childCount2 = viewGroup2.getChildCount();
        for (int i17 = 0; i17 < childCount2; i17++) {
            this.f433078m.put(Integer.valueOf(i17 + 6), new ta2.c(viewGroup2.getChildAt(i17), this.f433083r));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return g();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        return e();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.f45019dl3;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f433082q = rootView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() {
        kotlinx.coroutines.x0 x0VarA = this.f433077i.a();
        if (x0VarA != null) {
            kotlinx.coroutines.l.d(x0VarA, null, null, new j0(this, null), 3, null);
        }
    }
}
