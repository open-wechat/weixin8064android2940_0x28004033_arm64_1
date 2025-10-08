package yd4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434986d;

    public c(n nVar) {
        this.f434986d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        n nVar = this.f434986d;
        nVar.f435004i.setText(a3.f181960a.getString(R.string.kbf));
        TextView textView = nVar.f435005m;
        textView.setVisibility(0);
        int[] iArr = n.U;
        ce4.c cVar = nVar.E;
        cVar.getClass();
        if (textView == null) {
            m2.e("MicroMsg.DynamicTextWrap", "textList or tv is null", null);
            return true;
        }
        cVar.a();
        cVar.f23272c = 0;
        cVar.f23270a = iArr;
        cVar.f23271b = textView;
        e4 e4Var = cVar.f23273d;
        if (e4Var != null) {
            long j16 = 500;
            e4Var.c(j16, j16);
        }
        m2.m("MicroMsg.DynamicTextWrap", "start textview:" + textView, new Object[0]);
        return true;
    }
}
