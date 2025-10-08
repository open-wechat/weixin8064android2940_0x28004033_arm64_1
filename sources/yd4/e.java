package yd4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434988d;

    public e(n nVar) {
        this.f434988d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip_cs/model/device/VoipCSViewManager$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.voipcs.VoipCSViewManager", "switch camera", null);
        n nVar = this.f434988d;
        nVar.H.setEnabled(false);
        if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n > 1) {
            m2.j("MicroMsg.voipcs.VoipCSViewManager", "trigger dismiss button", null);
            nVar.f435015w.postDelayed(new h(nVar), 10000L);
        }
        nVar.H.setEnabled(true);
        ce4.a aVar = nVar.f435017y;
        if (aVar != null) {
            aVar.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/voip_cs/model/device/VoipCSViewManager$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
