package yf3;

import android.app.Activity;
import android.view.View;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class pa extends androidx.customview.widget.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qa f435828a;

    public pa(qa qaVar) {
        this.f435828a = qaVar;
    }

    @Override // androidx.customview.widget.k
    public int a(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int b(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        if (i16 >= 0) {
            return i16;
        }
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int d(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        return this.f435828a.f435864m;
    }

    @Override // androidx.customview.widget.k
    public void i(View changedView, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(changedView, "changedView");
        qa qaVar = this.f435828a;
        if (changedView != qaVar.f435860f || i17 < qaVar.f435864m || qaVar.f435865n) {
            return;
        }
        qaVar.f435865n = true;
        Activity activity = qaVar.f435861g;
        if (activity == null) {
            kotlin.jvm.internal.o.o("mActivity");
            throw null;
        }
        activity.finish();
        View view = qaVar.f435860f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/PullDownCloseLayout$DragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/profile/ui/PullDownCloseLayout$DragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Activity activity2 = qaVar.f435861g;
        if (activity2 == null) {
            kotlin.jvm.internal.o.o("mActivity");
            throw null;
        }
        View decorView = activity2.getWindow().getDecorView();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(decorView, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/PullDownCloseLayout$DragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        decorView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(decorView, "com/tencent/mm/plugin/profile/ui/PullDownCloseLayout$DragCallback", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.customview.widget.k
    public void j(View releasedChild, float f16, float f17) {
        kotlin.jvm.internal.o.g(releasedChild, "releasedChild");
        float top = releasedChild.getTop();
        qa qaVar = this.f435828a;
        if (top <= qaVar.f435863i) {
            androidx.customview.widget.l lVar = qaVar.f435862h;
            if (lVar == null) {
                kotlin.jvm.internal.o.o("mViewDragHelper");
                throw null;
            }
            lVar.s(0, 0);
        } else {
            androidx.customview.widget.l lVar2 = qaVar.f435862h;
            if (lVar2 == null) {
                kotlin.jvm.internal.o.o("mViewDragHelper");
                throw null;
            }
            lVar2.s(0, qaVar.f435864m);
        }
        qaVar.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View child, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        return true;
    }
}
