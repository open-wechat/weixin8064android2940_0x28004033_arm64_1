package zk2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m3 f445447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(m3 m3Var) {
        super(0);
        this.f445447d = m3Var;
    }

    @Override // di5.a
    public Object invoke() {
        m3 m3Var = this.f445447d;
        ViewGroup viewGroup = m3Var.f445663n;
        if ((viewGroup != null ? viewGroup.getTag() : null) != null) {
            m3Var.getPlugin().v1(true);
        }
        return oh5.f0.f319900a;
    }
}
