package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class z1 implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bg3.c f436108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f436109e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f436110f;

    public z1(bg3.c cVar, ContactMoreInfoUI contactMoreInfoUI, com.tencent.mm.storage.d3 d3Var) {
        this.f436108d = cVar;
        this.f436109e = contactMoreInfoUI;
        this.f436110f = d3Var;
    }

    @Override // es2.x
    public final void H0(fs2.u uVar) {
        MvvmList mvvmList;
        int i16 = uVar.f233128c;
        ContactMoreInfoUI contactMoreInfoUI = this.f436109e;
        bg3.c cVar = this.f436108d;
        if (i16 == 0) {
            Object obj = ((fs2.w) uVar.f233130e.get(0)).f233155o;
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 0;
            cVar.f15681g = contactMoreInfoUI.getString(R.string.f46924bd1, Integer.valueOf(iIntValue));
            y1 y1Var = new y1(iIntValue, contactMoreInfoUI, this.f436110f);
            cVar.getClass();
            cVar.f15691t = y1Var;
        } else {
            cVar.f15681g = contactMoreInfoUI.getString(R.string.f46924bd1, 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactMoreInfoUI", "update common chatroom: " + cVar, null);
        pb3.t0 t0Var = contactMoreInfoUI.f144936p;
        if (t0Var == null || (mvvmList = t0Var.H) == null) {
            return;
        }
        MvvmList.q(mvvmList, null, 1, null);
    }
}
