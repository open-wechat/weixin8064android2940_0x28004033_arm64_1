package yf3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import di5.a;

/* loaded from: classes.dex */
public final class f2 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bg3.c f435531d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435532e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(bg3.c cVar, ContactMoreInfoUI contactMoreInfoUI) {
        super(0);
        this.f435531d = cVar;
        this.f435532e = contactMoreInfoUI;
    }

    @Override // di5.a
    public Object invoke() {
        MvvmList mvvmList;
        bg3.c cVar = this.f435531d;
        cVar.f15687p = null;
        pb3.t0 t0Var = this.f435532e.f144936p;
        if (t0Var != null && (mvvmList = t0Var.H) != null) {
            MvvmList.z(mvvmList, cVar, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
