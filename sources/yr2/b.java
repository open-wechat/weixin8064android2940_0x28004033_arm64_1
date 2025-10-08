package yr2;

import as2.l1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import e10.s;

/* loaded from: classes7.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f438944d;

    public b(c cVar) {
        this.f438944d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("id=");
        c cVar = this.f438944d;
        sb6.append(cVar.f438946d);
        sb6.append(" timeout, removeSelf!");
        m2.j("MicroMsg.ForceNotifyMsgItem", sb6.toString(), null);
        ((l1) ((d10.k) ((s) n0.c(s.class))).aa()).l(cVar.f438946d);
    }
}
