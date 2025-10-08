package z22;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.LayoutManager f441230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f441231e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f441232f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(RecyclerView.LayoutManager layoutManager, kotlin.jvm.internal.f0 f0Var, int i16) {
        super(0);
        this.f441230d = layoutManager;
        this.f441231e = f0Var;
        this.f441232f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f441230d;
        int i16 = this.f441231e.f292775d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f441232f));
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$genExitCallback$exitCallback$1$3", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/animation/ActivityToggleAnimator$genExitCallback$exitCallback$1$3", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        return oh5.f0.f319900a;
    }
}
