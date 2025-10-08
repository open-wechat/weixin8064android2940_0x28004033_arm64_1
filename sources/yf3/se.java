package yf3;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class se implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.a3 f435947d;

    public se(te teVar, com.tencent.mm.pluginsdk.model.a3 a3Var) {
        this.f435947d = a3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f435947d);
    }
}
