package zj2;

import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import d72.c0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import pp2.qa;
import wq4.uz1;
import yc2.f3;
import yc2.h0;
import yc2.x0;

/* loaded from: classes3.dex */
public final class d extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public c0 f445224m;

    /* renamed from: n, reason: collision with root package name */
    public View f445225n;

    /* renamed from: o, reason: collision with root package name */
    public View f445226o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewGroup viewGroup = (ViewGroup) pluginLayout.findViewById(R.id.fk7);
        kotlin.jvm.internal.o.d(viewGroup);
        this.f445224m = new c0(viewGroup, this);
        this.f445225n = viewGroup.findViewById(R.id.f42652kx1);
        this.f445226o = viewGroup.findViewById(R.id.pnt);
        this.f208505i = new a(this);
        boolean z16 = ((dk2.j) business(dk2.j.class)).f212120f;
        x0 x0Var = x0.f434680a;
        if (z16) {
            View view = this.f445225n;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view2 = this.f445225n;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = this.f445225n;
            if (view3 != null) {
                view3.setOnClickListener(new b(this));
            }
            qa qaVar = (qa) n0.c(qa.class);
            f3[] f3VarArr = f3.f433863d;
            String string = x0.b(x0Var, null, 1, null).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((h0) qaVar).sd("watch_live_speed_exp", string);
        }
        uz1 uz1Var = (uz1) ((zd2.x0) business(zd2.x0.class)).f444317q.getCustom(44);
        LinkedList list = uz1Var != null ? uz1Var.getList(7) : null;
        if (list == null || list.isEmpty()) {
            View view4 = this.f445226o;
            if (view4 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view5 = this.f445226o;
        if (view5 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/replay/controller/ReplayBottomAreaController", "onViewMount", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view6 = this.f445226o;
        if (view6 != null) {
            view6.setOnClickListener(new c(this));
        }
        qa qaVar2 = (qa) n0.c(qa.class);
        f3[] f3VarArr2 = f3.f433863d;
        String string2 = x0.b(x0Var, null, 1, null).toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        ((h0) qaVar2).sd("watch_live_wonderful_button_exp", string2);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f445224m = null;
        this.f445225n = null;
        this.f445226o = null;
    }
}
