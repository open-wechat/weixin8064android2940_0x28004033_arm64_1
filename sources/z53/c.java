package z53;

import android.content.Context;
import b63.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;
import java.lang.ref.WeakReference;
import rg0.j1;

/* loaded from: classes.dex */
public class c implements t1 {

    /* renamed from: a */
    public final /* synthetic */ d f441991a;

    public c(d dVar) {
        this.f441991a = dVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        m2.j("MicroMsg.sysmsg.SysMsgHandlerNewLinkSucceedContact", "click %s", Boolean.valueOf(z16));
        d dVar = this.f441991a;
        if (!z16) {
            n.o(dVar.f441995h, 10);
            return;
        }
        WeakReference weakReference = dVar.f441994g;
        if (weakReference == null || weakReference.get() == null) {
            m2.e("MicroMsg.sysmsg.SysMsgHandlerNewLinkSucceedContact", "onDialogClick context == null", null);
            return;
        }
        Context context = (Context) dVar.f441994g.get();
        dVar.f441993f = new x53.a(dVar.f441999o, dVar.f442000p, dVar.f442001q, 2);
        j1.d().g(dVar.f441993f);
        dVar.e(context);
        n.o(dVar.f441995h, 9);
    }
}
