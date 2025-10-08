package zj2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import d72.c0;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.p0;
import pp2.qa;
import wq4.dz3;
import wq4.uz1;
import yc2.f3;
import yc2.h0;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class x extends d72.b implements View.OnTouchListener {

    /* renamed from: m, reason: collision with root package name */
    public c0 f445273m;

    /* renamed from: n, reason: collision with root package name */
    public ViewGroup f445274n;

    /* renamed from: o, reason: collision with root package name */
    public RecyclerView f445275o;

    /* renamed from: p, reason: collision with root package name */
    public View f445276p;

    /* renamed from: q, reason: collision with root package name */
    public float f445277q;

    /* renamed from: r, reason: collision with root package name */
    public long f445278r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, this.f445274n != null ? r1.getHeight() : 0.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setFillAfter(false);
        translateAnimation.setAnimationListener(new u(this));
        ViewGroup viewGroup = this.f445274n;
        if (viewGroup != null) {
            viewGroup.startAnimation(translateAnimation);
        }
    }

    public final void O3() throws JSONException {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", true);
        ((v0) business(v0.class)).D1 = true;
        L3(aj0.b.S2, bundle);
        c0 c0Var = this.f445273m;
        if (c0Var != null) {
            c0Var.c(0);
        }
        ViewGroup viewGroup = this.f445274n;
        if (viewGroup != null) {
            viewGroup.measure(0, 0);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, viewGroup.getMeasuredHeight(), 0.0f);
            translateAnimation.setDuration(200L);
            translateAnimation.setFillAfter(true);
            viewGroup.startAnimation(translateAnimation);
        }
        uz1 uz1Var = (uz1) ((x0) business(x0.class)).f444317q.getCustom(44);
        Iterable<dz3> list = uz1Var != null ? uz1Var.getList(7) : null;
        if (list == null) {
            list = p0.f327427d;
        }
        JSONObject jSONObjectB = yc2.x0.b(yc2.x0.f434680a, null, 1, null);
        jSONObjectB.put("wonderful_list_type", 1);
        for (dz3 dz3Var : list) {
            qa qaVar = (qa) n0.c(qa.class);
            f3[] f3VarArr = f3.f433863d;
            String string = jSONObjectB.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((h0) qaVar).sd("watch_live_wonderful_list_exp", string);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r10, android.view.MotionEvent r11) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/replay/controller/WonderfulFragmentController"
            java.lang.String r1 = "android/view/View$OnTouchListener"
            java.lang.String r2 = "onTouch"
            java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r10)
            r4.add(r11)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r9
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "v"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r11, r0)
            int r0 = r11.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L81
            r3 = 0
            if (r0 == r2) goto L61
            r4 = 2
            if (r0 == r4) goto L3a
            r11 = 3
            if (r0 == r11) goto L61
            goto L9c
        L3a:
            android.view.ViewGroup r10 = r9.f445274n
            if (r10 == 0) goto L45
            int r10 = r10.getVisibility()
            if (r10 != 0) goto L45
            r3 = r2
        L45:
            if (r3 != 0) goto L9c
            float r10 = r9.f445277q
            float r11 = r11.getY()
            float r10 = r10 - r11
            android.content.Context r11 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.view.ViewConfiguration r11 = android.view.ViewConfiguration.get(r11)
            int r11 = r11.getScaledTouchSlop()
            float r11 = (float) r11
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L9c
            r9.O3()
            goto L9c
        L61:
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = r9.f445278r
            long r4 = r4 - r6
            int r11 = android.view.ViewConfiguration.getTapTimeout()
            long r6 = (long) r11
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 > 0) goto L74
            r9.N3()
        L74:
            boolean r11 = r10 instanceof android.view.ViewGroup
            if (r11 == 0) goto L7b
            r1 = r10
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L7b:
            if (r1 == 0) goto L9c
            r1.requestDisallowInterceptTouchEvent(r3)
            goto L9c
        L81:
            r11.getX()
            float r11 = r11.getY()
            r9.f445277q = r11
            long r3 = java.lang.System.currentTimeMillis()
            r9.f445278r = r3
            boolean r11 = r10 instanceof android.view.ViewGroup
            if (r11 == 0) goto L97
            r1 = r10
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L97:
            if (r1 == 0) goto L9c
            r1.requestDisallowInterceptTouchEvent(r2)
        L9c:
            java.lang.String r5 = "com/tencent/mm/plugin/finder/replay/controller/WonderfulFragmentController"
            java.lang.String r6 = "android/view/View$OnTouchListener"
            java.lang.String r7 = "onTouch"
            java.lang.String r8 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r3 = 1
            r4 = r9
            ie0.a.i(r3, r4, r5, r6, r7, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: zj2.x.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewGroup viewGroup = (ViewGroup) pluginLayout.findViewById(R.id.fkc);
        kotlin.jvm.internal.o.d(viewGroup);
        this.f445273m = new c0(viewGroup, this);
        viewGroup.setOnClickListener(new v(this));
        this.f445276p = viewGroup.findViewById(R.id.f41705h03);
        this.f445275o = (RecyclerView) viewGroup.findViewById(R.id.pnu);
        this.f445274n = (ViewGroup) viewGroup.findViewById(R.id.pnv);
        View view = this.f445276p;
        if (view != null) {
            view.setOnClickListener(new w(this));
        }
        RecyclerView recyclerView = this.f445275o;
        if (recyclerView != null) {
            recyclerView.setAdapter(new t(this));
            recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext(), 0, false));
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        c0 c0Var = this.f445273m;
        if (c0Var != null) {
            c0Var.c(8);
        }
        this.f445274n = null;
        this.f445275o = null;
        this.f445276p = null;
    }
}
