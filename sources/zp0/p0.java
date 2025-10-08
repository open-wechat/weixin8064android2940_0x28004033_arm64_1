package zp0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f446616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gq0.g f446617e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(v0 v0Var, gq0.g gVar) {
        super(0);
        this.f446616d = v0Var;
        this.f446617e = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        v0 v0Var = this.f446616d;
        v0Var.o4().V3(v0Var.I == gq0.g.f255311f ? new ao0.f0(true) : new ao0.c0(true));
        g gVar = (g) v0Var.f65158w;
        if (gVar != null) {
            dq0.f fVar = dq0.f.f215438g;
            Iterator it = gVar.F.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((dq0.n) next).f215450b == fVar) {
                    break;
                }
            }
            dq0.n nVar = (dq0.n) next;
            View view = nVar != null ? nVar.f215451c : null;
            CaptionView captionView = (CaptionView) (view instanceof CaptionView ? view : null);
            if (captionView != null) {
                gq0.g newState = this.f446617e;
                kotlin.jvm.internal.o.g(newState, "newState");
                int iOrdinal = newState.ordinal();
                if (iOrdinal == 0) {
                    View view2 = captionView.f65245n;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view3 = captionView.f65241g;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view4 = captionView.f65246o;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else if (iOrdinal == 1) {
                    View view5 = captionView.f65245n;
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view6 = captionView.f65241g;
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view7 = captionView.f65246o;
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(view7, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else if (iOrdinal == 2) {
                    View view8 = captionView.f65245n;
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(view8, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view9 = captionView.f65241g;
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(8);
                    Collections.reverse(arrayList8);
                    ie0.a.d(view9, arrayList8.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view9.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(view9, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view10 = captionView.f65246o;
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(0);
                    Collections.reverse(arrayList9);
                    ie0.a.d(view10, arrayList9.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view10.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(view10, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView", "updateCaptionViewState", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$CaptionViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
