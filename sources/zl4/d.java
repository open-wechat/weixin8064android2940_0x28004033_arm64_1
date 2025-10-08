package zl4;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class d extends q3 {

    /* renamed from: a */
    public final /* synthetic */ e f446199a;

    public d(e eVar) {
        this.f446199a = eVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        e eVar = this.f446199a;
        if (eVar.E.f328385q) {
            eVar.F.removeMessages(4096);
            return;
        }
        eVar.D.setText(" " + ((String) kw0.a.b(a3.f181960a, eVar.E.f328412t)).toString());
        sendEmptyMessageDelayed(4096, 500L);
    }
}
