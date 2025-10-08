package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bg3.c f435559e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(ContactMoreInfoUI contactMoreInfoUI, bg3.c cVar) {
        super(1);
        this.f435558d = contactMoreInfoUI;
        this.f435559e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MvvmList mvvmList;
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ContactMoreInfoUI contactMoreInfoUI = this.f435558d;
        String string = contactMoreInfoUI.getString(R.string.o3d);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        bg3.c cVar = this.f435559e;
        cVar.f15687p = string;
        pb3.t0 t0Var = contactMoreInfoUI.f144936p;
        if (t0Var != null && (mvvmList = t0Var.H) != null) {
            MvvmList.z(mvvmList, cVar, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
