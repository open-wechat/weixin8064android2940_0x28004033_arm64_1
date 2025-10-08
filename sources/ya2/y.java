package ya2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import r82.o2;
import yc2.h0;
import yc2.i4;
import zd2.x0;

/* loaded from: classes3.dex */
public final class y extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final tb2.e f433434h;

    /* renamed from: i, reason: collision with root package name */
    public final n92.c f433435i;

    /* renamed from: m, reason: collision with root package name */
    public final n92.e f433436m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f433437n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f433438o;

    /* renamed from: p, reason: collision with root package name */
    public View f433439p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f433440q;

    /* renamed from: r, reason: collision with root package name */
    public View f433441r;

    /* renamed from: s, reason: collision with root package name */
    public View f433442s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f433443t;

    /* renamed from: u, reason: collision with root package name */
    public final View f433444u;

    /* renamed from: v, reason: collision with root package name */
    public final v f433445v;

    /* renamed from: w, reason: collision with root package name */
    public final va2.p f433446w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, tb2.e liveData, n92.c pluginAbility, n92.e userInterface) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(userInterface, "userInterface");
        this.f433434h = liveData;
        this.f433435i = pluginAbility;
        this.f433436m = userInterface;
        this.f433437n = oh5.h.a(new s(this));
        this.f433438o = oh5.h.a(new x(context, this));
        View view = this.f433442s;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View inviteListLayout = view.findViewById(R.id.qtx);
        this.f433444u = inviteListLayout;
        this.f433445v = new v(this);
        kotlin.jvm.internal.o.f(inviteListLayout, "inviteListLayout");
        this.f433446w = new va2.p(inviteListLayout, liveData, new t(this), null, new u(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.f44943ci0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f433442s = rootView;
        View viewFindViewById = rootView.findViewById(R.id.f6c);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f433441r = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = rootView.findViewById(R.id.pxk);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f433439p = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.r_k);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f433440q = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.fno);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f433443t = (TextView) viewFindViewById4;
        View view = this.f433439p;
        if (view == null) {
            kotlin.jvm.internal.o.o("ktvLayout");
            throw null;
        }
        view.setOnClickListener(this);
        View view2 = this.f433439p;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("ktvLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel", "initContentView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel", "initContentView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f433442s;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (nk.b(rootView.getContext()).y * 2) / 3;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.f6c) {
            a();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.pxk) {
            y(true);
            n92.b bVarB = this.f433435i.b();
            if (bVarB != null) {
                ((o2) bVarB).l4();
            }
            a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        this.f433446w.b();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() throws JSONException, Resources.NotFoundException {
        if (o()) {
            return;
        }
        super.u();
        View view = this.f433439p;
        if (view == null) {
            kotlin.jvm.internal.o.o("ktvLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel", "openPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        tb2.e eVar = this.f433434h;
        if (((x0) eVar.a(x0.class)).N3()) {
            TextView textView = this.f433443t;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleView");
                throw null;
            }
            Context context = this.f111732d;
            textView.setText(context.getString(R.string.no9));
            View view2 = this.f433439p;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("ktvLayout");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel", "onKTVModeOpen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomLinkPanel", "onKTVModeOpen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (((ae2.g) eVar.a(ae2.g.class)).f2623x > 0) {
                TextView textView2 = this.f433440q;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("ktvTextView");
                    throw null;
                }
                textView2.setText(context.getResources().getString(R.string.epl, Integer.valueOf(((ae2.g) eVar.a(ae2.g.class)).f2623x)));
            } else {
                TextView textView3 = this.f433440q;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("ktvTextView");
                    throw null;
                }
                textView3.setText("");
            }
            y(false);
        }
        this.f433446w.f();
        w().n();
        x().r("onBind");
    }

    public final r w() {
        return (r) ((oh5.n) this.f433437n).getValue();
    }

    public final xa2.m x() {
        return (xa2.m) ((oh5.n) this.f433438o).getValue();
    }

    public final void y(boolean z16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", z16 ? 2 : 1);
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, i4.S1, jSONObject.toString(), null, 4, null);
    }
}
