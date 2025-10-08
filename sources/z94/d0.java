package z94;

import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.UUID;
import mh4.l2;
import wq4.gt5;
import wq4.ja6;
import wq4.ma6;
import wq4.t20;
import x94.z0;

/* loaded from: classes14.dex */
public class d0 extends x94.m implements a {
    public View A;
    public TextView B;
    public View C;
    public View D;
    public View E;
    public TextView F;
    public TextView G;
    public TextView H;
    public ImageView I;

    /* renamed from: J, reason: collision with root package name */
    public ImageView f442903J;
    public ImageView K;
    public final boolean L;

    /* renamed from: h, reason: collision with root package name */
    public x94.g f442904h;

    /* renamed from: i, reason: collision with root package name */
    public FrameLayout f442905i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f442906m;

    /* renamed from: n, reason: collision with root package name */
    public View f442907n;

    /* renamed from: o, reason: collision with root package name */
    public View f442908o;

    /* renamed from: p, reason: collision with root package name */
    public View f442909p;

    /* renamed from: q, reason: collision with root package name */
    public View f442910q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f442911r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f442912s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f442913t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f442914u;

    /* renamed from: v, reason: collision with root package name */
    public View f442915v;

    /* renamed from: w, reason: collision with root package name */
    public View f442916w;

    /* renamed from: x, reason: collision with root package name */
    public View f442917x;

    /* renamed from: y, reason: collision with root package name */
    public View f442918y;

    /* renamed from: z, reason: collision with root package name */
    public View f442919z;

    public d0(View view, b bVar, boolean z16) {
        super(view, bVar);
        this.L = z16;
    }

    @Override // x94.m
    public x94.g h() {
        return this.f442904h;
    }

    @Override // x94.m
    public View i() {
        return this.f442910q;
    }

    @Override // x94.m
    public void j(View view) throws ClassNotFoundException {
        int id6 = view.getId();
        int id7 = this.f442914u.getId();
        x94.b bVar = this.f421722d;
        if (id6 == id7) {
            ma6 ma6Var = this.f421723e;
            if (ma6Var == null || x8.K0(ma6Var.f404822z)) {
                return;
            }
            String str = this.f421723e.f404822z;
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(bVar.B(), "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
            if (bVar.B2().f421715e) {
                this.f442904h.getClass();
                bVar.B2().h();
            }
            bVar.q4().d(this.f421723e);
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(bVar.v0(), this.f421723e, u(), 1, "");
            return;
        }
        if (view.getId() == this.f442909p.getId()) {
            oh4.a.a(8);
            q(bVar, bVar.B(), this.f442904h, u());
            return;
        }
        if (view.getId() == this.f442908o.getId()) {
            bVar.x2(this.f442908o, u());
            return;
        }
        if (view.getId() != this.F.getId() && view.getId() != this.G.getId()) {
            if (view.getId() == this.f442906m.getId() || view.getId() == this.f442913t.getId() || view.getId() == this.f442915v.getId()) {
                if (z0.h(this.f421723e, bVar.B())) {
                    ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(bVar.v0(), this.f421723e, u(), 3, "");
                    return;
                }
                return;
            } else {
                if (view.getId() == this.f442910q.getId()) {
                    bVar.c6(this.f421723e, view);
                    if (this.f421723e.R) {
                        this.f442911r.setImageResource(R.raw.top_story_wow_selected);
                        TextView textView = this.f442912s;
                        textView.setTextColor(textView.getResources().getColor(R.color.a9b));
                        return;
                    } else {
                        this.f442911r.setImageResource(R.raw.top_story_wow_unselected);
                        TextView textView2 = this.f442912s;
                        textView2.setTextColor(textView2.getResources().getColor(R.color.f36366ab0));
                        return;
                    }
                }
                return;
            }
        }
        boolean z16 = true;
        bVar.u1().f421706a = true;
        bVar.B2().m();
        this.f442904h.l();
        gt5 gt5Var = (gt5) view.getTag();
        ja6 ja6VarA = h94.b0.a(bVar.v0());
        ja6VarA.f402230r = UUID.randomUUID().toString();
        ja6VarA.f402219d = this.f421723e.f404806h;
        ja6VarA.f402223h = gt5Var.f400287f;
        ja6VarA.f402227o = null;
        ja6VarA.f402228p = gt5Var;
        ja6VarA.f402236x = bVar.isMute();
        ja6VarA.f402232t = bVar.u1().f421706a;
        Iterator it = ja6VarA.f402229q.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            t20 t20Var = (t20) it.next();
            if ("show_tag_list".equals(t20Var.f410410d)) {
                t20Var.f410412f = gt5Var.f400285d;
                break;
            }
        }
        if (!z16) {
            t20 t20Var2 = new t20();
            t20Var2.f410410d = "show_tag_list";
            t20Var2.f410412f = gt5Var.f400285d;
            ja6VarA.f402229q.add(t20Var2);
        }
        l2.q(bVar.B(), ja6VarA, 10001);
        oh4.a.a(28);
        ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da().a(bVar.v0(), this.f421723e, u(), 4, gt5Var.f400286e + ":" + gt5Var.f400285d);
    }

    @Override // x94.m
    public void k(View view) {
        if ((1 >= m2.g()) && view.getId() == this.f442914u.getId()) {
            this.f421722d.B2().f421718h = true;
        }
        super.k(view);
    }

    @Override // x94.m
    public void l(View view) {
        this.f442905i = (FrameLayout) view.findViewById(R.id.p0y);
        this.f442906m = (ImageView) view.findViewById(R.id.ne8);
        this.f442913t = (TextView) view.findViewById(R.id.nec);
        this.f442914u = (TextView) view.findViewById(R.id.odf);
        this.f442915v = view.findViewById(R.id.ne7);
        this.f442909p = view.findViewById(R.id.msx);
        this.f442910q = view.findViewById(R.id.poj);
        this.f442911r = (ImageView) view.findViewById(R.id.poi);
        this.f442912s = (TextView) view.findViewById(R.id.poh);
        this.f442907n = view.findViewById(R.id.jqz);
        this.f442908o = view.findViewById(R.id.jrb);
        this.A = view.findViewById(R.id.avu);
        this.B = (TextView) view.findViewById(R.id.au7);
        this.C = view.findViewById(R.id.nvx);
        this.D = view.findViewById(R.id.f43401nw1);
        this.E = view.findViewById(R.id.nw5);
        this.F = (TextView) view.findViewById(R.id.nvy);
        this.G = (TextView) view.findViewById(R.id.f43402nw2);
        this.H = (TextView) view.findViewById(R.id.nw6);
        this.I = (ImageView) view.findViewById(R.id.nvw);
        this.f442903J = (ImageView) view.findViewById(R.id.f43400nw0);
        this.K = (ImageView) view.findViewById(R.id.f43404nw4);
        this.f442917x = view.findViewById(R.id.at7);
        this.f442918y = view.findViewById(R.id.gyv);
        this.f442919z = view.findViewById(R.id.gby);
        this.f442916w = view.findViewById(R.id.gbu);
        if (this.L) {
            View view2 = this.A;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "inflateView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "inflateView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.A;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "inflateView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "inflateView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // x94.m, x94.a
    public void m() {
        super.m();
    }

    @Override // x94.m
    public boolean n() {
        return (this.f442919z.getAlpha() == 0.0f || this.f442918y.getAlpha() == 0.0f) ? false : true;
    }

    @Override // x94.m
    public void o() {
        x94.b bVar;
        if (x8.K0(this.f421723e.f404802d)) {
            this.f442914u.setVisibility(8);
        } else {
            this.f442914u.setText(this.f421723e.f404802d);
            this.f442914u.setVisibility(0);
            this.f442914u.requestLayout();
        }
        TextView textView = this.f442914u;
        View.OnClickListener onClickListener = this.f421724f;
        textView.setOnClickListener(onClickListener);
        this.f442913t.setText(this.f421723e.f404816t);
        if (z0.f(this.f421723e)) {
            View view = this.f442915v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "updateSourceItems", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "updateSourceItems", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f442915v;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "updateSourceItems", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "updateSourceItems", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f442906m.setOnClickListener(onClickListener);
        this.f442913t.setOnClickListener(onClickListener);
        this.f442915v.setOnClickListener(onClickListener);
        if (x8.K0(this.f421723e.C)) {
            this.f442906m.setImageResource(R.drawable.bhm);
        } else {
            vu0.a.b().h(this.f421723e.C, this.f442906m, o94.u.f317452a);
        }
        x94.b bVar2 = this.f421722d;
        if (bVar2.w6()) {
            View view3 = this.f442909p;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f442909p.setOnClickListener(onClickListener);
        } else {
            View view4 = this.f442909p;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (bVar2.G4()) {
            this.f442908o.setTag(this.f421723e);
            this.f442908o.setOnClickListener(onClickListener);
            View view5 = this.f442908o;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f442907n;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view7 = this.f442908o;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = this.f442907n;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f442908o.setTag(this.f421723e);
        this.f442908o.setOnClickListener(onClickListener);
        this.f442916w.setOnClickListener(onClickListener);
        View view9 = this.f442917x;
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(0);
        Collections.reverse(arrayList9);
        ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
        ie0.a.f(view9, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view10 = this.f442918y;
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(0);
        Collections.reverse(arrayList10);
        ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
        ie0.a.f(view10, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view11 = this.f442919z;
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(0);
        Collections.reverse(arrayList11);
        ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
        ie0.a.f(view11, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f442904h == null) {
            this.f442904h = new z(bVar2.B(), bVar2, this);
            this.f442905i.removeAllViews();
            FrameLayout frameLayout = this.f442905i;
            x94.g gVar = this.f442904h;
            m2.j("MicroMsg.TopStory.TopStoryBaseVideoHolder", "lxl getVideoViewLayoutParams: %s, %s", Integer.valueOf(bVar2.getVideoWidth()), Integer.valueOf(bVar2.getVideoHeight()));
            frameLayout.addView(gVar, new FrameLayout.LayoutParams(bVar2.getVideoWidth(), bVar2.getVideoHeight()));
        }
        this.f442904h.s(this.f421723e, u());
        if (bVar2.S2() == u()) {
            super.m();
        }
        this.B.setText(this.f421723e.f404811p);
        if (!this.L || this.f421723e.D.size() <= 0) {
            bVar = bVar2;
            View view12 = this.A;
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view13 = this.A;
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(0);
            Collections.reverse(arrayList13);
            ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            gt5 gt5Var = (gt5) this.f421723e.D.get(0);
            this.F.setTag(gt5Var);
            this.F.setText(gt5Var.f400286e);
            this.F.setVisibility(0);
            this.F.setOnClickListener(onClickListener);
            View view14 = this.C;
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(0);
            Collections.reverse(arrayList14);
            bVar = bVar2;
            ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.I.setVisibility(8);
            if (!x8.K0(gt5Var.f400292n)) {
                vu0.a.b().h(gt5Var.f400292n, this.I, o94.u.f317453b);
                this.I.setVisibility(0);
            }
            if (this.f421723e.D.size() > 1) {
                gt5 gt5Var2 = (gt5) this.f421723e.D.get(1);
                this.G.setTag(gt5Var2);
                this.G.setText(gt5Var2.f400286e);
                this.G.setOnClickListener(onClickListener);
                this.G.setVisibility(0);
                View view15 = this.D;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(0);
                Collections.reverse(arrayList15);
                ie0.a.d(view15, arrayList15.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view15.setVisibility(((Integer) arrayList15.get(0)).intValue());
                ie0.a.f(view15, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f442903J.setVisibility(8);
                if (!x8.K0(gt5Var2.f400292n)) {
                    vu0.a.b().h(gt5Var2.f400292n, this.f442903J, o94.u.f317453b);
                    this.f442903J.setVisibility(0);
                }
            } else {
                View view16 = this.D;
                ArrayList arrayList16 = new ArrayList();
                arrayList16.add(8);
                Collections.reverse(arrayList16);
                ie0.a.d(view16, arrayList16.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view16.setVisibility(((Integer) arrayList16.get(0)).intValue());
                ie0.a.f(view16, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.G.setVisibility(8);
            }
            if (this.f421723e.D.size() > 2) {
                gt5 gt5Var3 = (gt5) this.f421723e.D.get(2);
                this.H.setTag(gt5Var3);
                this.H.setText(gt5Var3.f400286e);
                this.H.setOnClickListener(onClickListener);
                this.H.setVisibility(0);
                View view17 = this.E;
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(0);
                Collections.reverse(arrayList17);
                ie0.a.d(view17, arrayList17.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view17.setVisibility(((Integer) arrayList17.get(0)).intValue());
                ie0.a.f(view17, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.K.setVisibility(8);
                if (!x8.K0(gt5Var3.f400292n)) {
                    vu0.a.b().h(gt5Var3.f400292n, this.K, o94.u.f317453b);
                    this.K.setVisibility(0);
                }
            } else {
                View view18 = this.E;
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(8);
                Collections.reverse(arrayList18);
                ie0.a.d(view18, arrayList18.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view18.setVisibility(((Integer) arrayList18.get(0)).intValue());
                ie0.a.f(view18, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.H.setVisibility(8);
            }
        }
        if (bVar.S2() != u()) {
            v();
        }
        if ((this.f421723e.L & 128) <= 0) {
            View view19 = this.f442910q;
            ArrayList arrayList19 = new ArrayList();
            arrayList19.add(8);
            Collections.reverse(arrayList19);
            ie0.a.d(view19, arrayList19.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view19.setVisibility(((Integer) arrayList19.get(0)).intValue());
            ie0.a.f(view19, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view20 = this.f442910q;
        ArrayList arrayList20 = new ArrayList();
        arrayList20.add(0);
        Collections.reverse(arrayList20);
        ie0.a.d(view20, arrayList20.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view20.setVisibility(((Integer) arrayList20.get(0)).intValue());
        ie0.a.f(view20, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onBindViewHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f442910q.setOnClickListener(onClickListener);
        if (this.f421723e.R) {
            this.f442911r.setImageResource(R.raw.top_story_wow_selected);
            TextView textView2 = this.f442912s;
            textView2.setTextColor(textView2.getResources().getColor(R.color.a9b));
        } else {
            this.f442911r.setImageResource(R.raw.top_story_wow_unselected);
            TextView textView3 = this.f442912s;
            textView3.setTextColor(textView3.getResources().getColor(R.color.f36366ab0));
        }
        this.f442912s.setText(o94.u.p(this.f421723e.X));
    }

    @Override // x94.m
    public void r(boolean z16) {
        ma6 ma6Var = this.f421723e;
        x94.b bVar = this.f421722d;
        bVar.u4(ma6Var);
        s();
        bVar.T1(u());
        if (this.f442904h.p(z16, false)) {
            t();
            super.m();
        }
    }

    public void s() {
        this.f442919z.animate().cancel();
        this.f442918y.animate().cancel();
        this.f442917x.animate().cancel();
        View view = this.f442917x;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "hideMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "hideMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f442919z;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "hideMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "hideMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = this.f442918y;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "hideMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "hideMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // x94.m, x94.a
    public void t() {
        super.t();
        this.f442919z.animate().cancel();
        this.f442918y.animate().cancel();
        View view = this.f442919z;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onExitImmersionModel", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onExitImmersionModel", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f442918y;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onExitImmersionModel", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "onExitImmersionModel", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public void v() {
        this.f442919z.animate().cancel();
        this.f442918y.animate().cancel();
        this.f442917x.animate().cancel();
        View view = this.f442917x;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.8f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "showMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "showMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f442919z;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.8f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "showMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "showMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = this.f442918y;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(0.8f));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "showMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoItemHolder", "showMaskView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
