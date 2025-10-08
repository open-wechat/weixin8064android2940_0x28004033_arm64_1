package zl4;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class j0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ k0 f446215a;

    public j0(k0 k0Var) {
        this.f446215a = k0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        k0 k0Var = this.f446215a;
        if (k0Var.F.f328385q) {
            k0Var.G.removeMessages(4096);
            return;
        }
        k0Var.E.setText(" " + ((String) kw0.a.b(a3.f181960a, k0Var.F.f328412t)).toString());
        sendEmptyMessageDelayed(4096, 500L);
    }
}
