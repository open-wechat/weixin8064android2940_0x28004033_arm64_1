package yf3;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class ag implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.a3 f435385d;

    public ag(bg bgVar, com.tencent.mm.pluginsdk.model.a3 a3Var) {
        this.f435385d = a3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f435385d);
    }
}
