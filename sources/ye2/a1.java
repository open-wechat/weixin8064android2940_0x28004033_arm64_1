package ye2;

/* loaded from: classes2.dex */
public final class a1 implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f1 f435113a;

    public a1(f1 f1Var) {
        this.f435113a = f1Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
        we2.u0.f391426a.m("Finder.MegaVideoViewCallback", "onRefresh isAuto=" + z16);
        f1 f1Var = this.f435113a;
        p0 p0Var = (p0) f1Var.f435131e;
        p0Var.j().requestRefresh();
        p0Var.f435189j++;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l lVar = new oh5.l("page_name", "TopStoryFinderLongVideoListPage");
        qq1.c cVar = qq1.c.MainUI;
        ((kq1.a) vVar).Qb("page_pull_up_refresh", null, ph5.c1.j(lVar, new oh5.l("page_id", 50030), new oh5.l("finder_context_id", ((p0) f1Var.f435131e).f435181b), new oh5.l("comment_scene", 281), new oh5.l("finder_username", ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(f1Var.getActivity()))), 1, true);
    }

    @Override // k75.c
    public boolean onLoadMore() {
        we2.u0.f391426a.m("Finder.MegaVideoViewCallback", "onLoadMore");
        a.a(this.f435113a.f435131e, false, 1, null);
        return true;
    }
}
