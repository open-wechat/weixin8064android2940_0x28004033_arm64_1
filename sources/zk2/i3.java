package zk2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class i3 implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m3 f445557a;

    public i3(m3 m3Var) {
        this.f445557a = m3Var;
    }

    @Override // zk2.p0
    public void a() {
        m3 m3Var = this.f445557a;
        ViewGroup viewGroup = m3Var.f445663n;
        boolean z16 = (viewGroup != null ? viewGroup.getTag() : null) != null;
        com.tencent.mm.sdk.platformtools.m2.j(m3Var.f445660h, "selling anim view anim end, promoting now:" + z16 + '!', null);
    }
}
