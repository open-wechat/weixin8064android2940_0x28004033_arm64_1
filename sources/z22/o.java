package z22;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.LayoutManager f441222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f441223e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f441224f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(RecyclerView.LayoutManager layoutManager, kotlin.jvm.internal.f0 f0Var, int i16) {
        super(0);
        this.f441222d = layoutManager;
        this.f441223e = f0Var;
        this.f441224f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.f441222d;
        int i16 = this.f441223e.f292775d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f441224f));
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(gridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$genExitCallback$exitCallback$1$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        gridLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(gridLayoutManager, "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$genExitCallback$exitCallback$1$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        return oh5.f0.f319900a;
    }
}
