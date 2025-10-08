package zk2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s5 extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h */
    public final tb2.e f445783h;

    /* renamed from: i */
    public View f445784i;

    /* renamed from: m */
    public View f445785m;

    /* renamed from: n */
    public RecyclerView f445786n;

    /* renamed from: o */
    public final List f445787o;

    /* renamed from: p */
    public qd2.m0 f445788p;

    /* renamed from: q */
    public di5.l f445789q;

    /* renamed from: r */
    public di5.a f445790r;

    /* renamed from: s */
    public View f445791s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(Context context, tb2.e buContext, int i16) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f445783h = buContext;
        this.f445787o = new ArrayList();
    }

    public static final Object w(s5 s5Var, Continuation continuation) {
        Context context = s5Var.f111732d;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            qb2.d4 d4Var = qb2.d4.f334257a;
            tb2.e eVar = s5Var.f445783h;
            Object objH = d4Var.h(mMActivity, eVar, false, ((zd2.c6) eVar.a(zd2.c6.class)).f443646g, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n, ((zd2.x0) eVar.a(zd2.x0.class)).f444314n, ((zd2.v0) eVar.a(zd2.v0.class)).E3, null, 3, ((zd2.v0) eVar.a(zd2.v0.class)).f444126b5, Boolean.FALSE, continuation);
            if (objH == uh5.a.f373049d) {
                return objH;
            }
        }
        return oh5.f0.f319900a;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dt2;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.aa8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f445784i = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.rcc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f445785m = viewFindViewById2;
        View view = this.f445784i;
        if (view == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.f6b);
        Context context = this.f111732d;
        weImageView.setIconColor(context.getResources().getColor(R.color.f7));
        View view2 = this.f445784i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        Drawable background = view2.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(context.getResources().getColor(R.color.UN_BW_0_Alpha_0_0_5));
        }
        View viewFindViewById3 = rootView.findViewById(R.id.ilp);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f445791s = viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.s1_);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById4;
        recyclerView.setAdapter(new m5(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        kotlin.jvm.internal.o.f(viewFindViewById4, "also(...)");
        this.f445786n = (RecyclerView) viewFindViewById4;
        View view3 = this.f445784i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        view3.setOnClickListener(new o5(this));
        View view4 = this.f445785m;
        if (view4 != null) {
            view4.setOnClickListener(new p5(this));
        } else {
            kotlin.jvm.internal.o.o("noProductBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        di5.a aVar = this.f445790r;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void x() {
        List list = this.f445787o;
        ((ArrayList) list).clear();
        List listB = ((zd2.c6) this.f445783h.a(zd2.c6.class)).f443652o.b(n5.f445687d);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listB, 10));
        Iterator it = ((ArrayList) listB).iterator();
        while (it.hasNext()) {
            sf2.j5 j5Var = (sf2.j5) it.next();
            kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowShelfProductItem");
            arrayList.add((qd2.m0) j5Var);
        }
        ((ArrayList) list).addAll(arrayList);
        RecyclerView recyclerView = this.f445786n;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("productList");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}
