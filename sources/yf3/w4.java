package yf3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class w4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ vf3.e f436043d;

    /* renamed from: e */
    public final /* synthetic */ b5 f436044e;

    public w4(b5 b5Var, vf3.e eVar) {
        this.f436044e = b5Var;
        this.f436043d = eVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f436043d);
        nt0.n8.e().s(p61.t.CTRL_INDEX, this.f436044e);
    }
}
