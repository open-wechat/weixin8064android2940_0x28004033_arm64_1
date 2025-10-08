package z22;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.LayoutManager f441225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f441226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f441227f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(RecyclerView.LayoutManager layoutManager, kotlin.jvm.internal.f0 f0Var, int i16) {
        super(0);
        this.f441225d = layoutManager;
        this.f441226e = f0Var;
        this.f441227f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f441225d;
        int i16 = this.f441226e.f292775d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f441227f));
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$genExitCallback$exitCallback$1$2", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$genExitCallback$exitCallback$1$2", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        return oh5.f0.f319900a;
    }
}
