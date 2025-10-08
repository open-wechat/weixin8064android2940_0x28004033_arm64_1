package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class za extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f432316m;

    /* renamed from: n, reason: collision with root package name */
    public final LiveMutableData f432317n;

    /* renamed from: o, reason: collision with root package name */
    public View f432318o;

    /* renamed from: p, reason: collision with root package name */
    public View f432319p;

    /* renamed from: q, reason: collision with root package name */
    public View f432320q;

    /* renamed from: r, reason: collision with root package name */
    public View f432321r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f432322s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f432323t;

    /* renamed from: u, reason: collision with root package name */
    public Integer f432324u;

    /* renamed from: v, reason: collision with root package name */
    public String f432325v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432316m = "Finder.LiveAnchorTaskBubbleController";
        this.f432317n = new LiveMutableData();
        this.f432323t = oh5.h.a(new ua(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View N3(wq4.py1 r6) {
        /*
            r5 = this;
            int r0 = r6.ordinal()
            r1 = 4
            r2 = 2131313686(0x7f094416, float:1.8245776E38)
            java.lang.Class<com.tencent.mm.plugin.finder.live.viewmodel.w4> r3 = com.tencent.mm.plugin.finder.live.viewmodel.w4.class
            r4 = 0
            if (r0 == r1) goto Ld9
            r1 = 15
            if (r0 == r1) goto Lc1
            r1 = 22
            if (r0 == r1) goto La9
            r1 = 26
            if (r0 == r1) goto L9b
            r1 = 40
            if (r0 == r1) goto L88
            r1 = 43
            if (r0 == r1) goto L79
            r1 = 44
            if (r0 == r1) goto L6a
            r1 = 59
            if (r0 == r1) goto L4d
            r1 = 60
            if (r0 == r1) goto L30
        L2d:
            r6 = r4
            goto Lf0
        L30:
            boolean r0 = r5.O3()
            if (r0 == 0) goto L3f
            r6 = 2131313998(0x7f09454e, float:1.8246409E38)
            android.view.View r6 = r5.F3(r6)
            goto Lf0
        L3f:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r5.controller(r3)
            com.tencent.mm.plugin.finder.live.viewmodel.w4 r0 = (com.tencent.mm.plugin.finder.live.viewmodel.w4) r0
            if (r0 == 0) goto L2d
            android.view.View r6 = r0.U3(r6)
            goto Lf0
        L4d:
            boolean r0 = r5.O3()
            if (r0 == 0) goto L5c
            r6 = 2131306038(0x7f092636, float:1.8230264E38)
            android.view.View r6 = r5.F3(r6)
            goto Lf0
        L5c:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r5.controller(r3)
            com.tencent.mm.plugin.finder.live.viewmodel.w4 r0 = (com.tencent.mm.plugin.finder.live.viewmodel.w4) r0
            if (r0 == 0) goto L2d
            android.view.View r6 = r0.U3(r6)
            goto Lf0
        L6a:
            boolean r6 = r5.O3()
            if (r6 == 0) goto L2d
            r6 = 2131318950(0x7f0958a6, float:1.8256452E38)
            android.view.View r6 = r5.F3(r6)
            goto Lf0
        L79:
            boolean r6 = r5.O3()
            if (r6 == 0) goto L2d
            r6 = 2131305048(0x7f092258, float:1.8228256E38)
            android.view.View r6 = r5.F3(r6)
            goto Lf0
        L88:
            boolean r6 = r5.O3()
            if (r6 == 0) goto L93
            android.view.View r6 = r5.F3(r2)
            goto Lf0
        L93:
            r6 = 2131305538(0x7f092442, float:1.822925E38)
            android.view.View r6 = r5.F3(r6)
            goto Lf0
        L9b:
            boolean r6 = r5.O3()
            if (r6 == 0) goto L2d
            r6 = 2131306256(0x7f092710, float:1.8230706E38)
            android.view.View r6 = r5.F3(r6)
            goto Lf0
        La9:
            boolean r0 = r5.O3()
            if (r0 == 0) goto Lb4
            android.view.View r6 = r5.F3(r2)
            goto Lf0
        Lb4:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r5.controller(r3)
            com.tencent.mm.plugin.finder.live.viewmodel.w4 r0 = (com.tencent.mm.plugin.finder.live.viewmodel.w4) r0
            if (r0 == 0) goto L2d
            android.view.View r6 = r0.U3(r6)
            goto Lf0
        Lc1:
            boolean r0 = r5.O3()
            if (r0 == 0) goto Lcc
            android.view.View r6 = r5.F3(r2)
            goto Lf0
        Lcc:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r5.controller(r3)
            com.tencent.mm.plugin.finder.live.viewmodel.w4 r0 = (com.tencent.mm.plugin.finder.live.viewmodel.w4) r0
            if (r0 == 0) goto L2d
            android.view.View r6 = r0.U3(r6)
            goto Lf0
        Ld9:
            boolean r0 = r5.O3()
            if (r0 == 0) goto Le4
            android.view.View r6 = r5.F3(r2)
            goto Lf0
        Le4:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r5.controller(r3)
            com.tencent.mm.plugin.finder.live.viewmodel.w4 r0 = (com.tencent.mm.plugin.finder.live.viewmodel.w4) r0
            if (r0 == 0) goto L2d
            android.view.View r6 = r0.U3(r6)
        Lf0:
            if (r6 == 0) goto Lf9
            boolean r0 = r6.isShown()
            if (r0 == 0) goto Lf9
            r4 = r6
        Lf9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.za.N3(wq4.py1):android.view.View");
    }

    public final boolean O3() {
        return ((zd2.v0) business(zd2.v0.class)).W4();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        View viewFindViewById;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        View viewG3 = G3(R.id.rnk, R.id.rnn);
        if (viewG3 != null) {
            viewG3.setOnTouchListener(new va(this));
        } else {
            viewG3 = null;
        }
        this.f432318o = viewG3;
        if (viewG3 == null || (viewFindViewById = viewG3.findViewById(R.id.rvc)) == null) {
            viewFindViewById = null;
        } else {
            viewFindViewById.setOnClickListener(new wa(this));
        }
        this.f432319p = viewFindViewById;
        View view = this.f432318o;
        this.f432320q = view != null ? view.findViewById(R.id.rva) : null;
        View view2 = this.f432318o;
        this.f432321r = view2 != null ? view2.findViewById(R.id.rv_) : null;
        View view3 = this.f432318o;
        this.f432322s = view3 != null ? (TextView) view3.findViewById(R.id.rvd) : null;
        View view4 = this.f432318o;
        if (view4 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LiveMutableData liveMutableData = this.f432317n;
        liveMutableData.f105769d = true;
        liveMutableData.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new ya(this));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f432318o = null;
        this.f432319p = null;
        this.f432320q = null;
        this.f432321r = null;
        this.f432322s = null;
    }
}
