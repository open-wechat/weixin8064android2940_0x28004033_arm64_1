package zk2;

import android.content.res.Resources;
import android.view.ViewTreeObserver;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class f3 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m3 f445506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f445507e;

    public f3(m3 m3Var, qd2.m0 m0Var) {
        this.f445506d = m3Var;
        this.f445507e = m0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        m3 m3Var = this.f445506d;
        m3Var.f445662m.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        qd2.m0 m0Var = this.f445507e;
        LinkedList list = m0Var.f335606v.getList(55);
        if (list.size() <= 1) {
            kotlinx.coroutines.q2 q2Var = m3Var.F;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            m3.b(m3Var, m0Var, 0);
            com.tencent.mm.sdk.platformtools.m2.j(m3Var.f445660h, "product " + m0Var.f335607w + " parse showbox directly", null);
            return;
        }
        kotlinx.coroutines.q2 q2Var2 = m3Var.F;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        m3Var.F = ld2.u.n(m3Var.getPlugin(), null, null, new e3(m3Var, m0Var, list, null), 3, null);
        com.tencent.mm.sdk.platformtools.m2.j(m3Var.f445660h, "product " + m0Var.f335607w + " start play showBox with item size " + list.size() + ", job = " + m3Var.F, null);
    }
}
