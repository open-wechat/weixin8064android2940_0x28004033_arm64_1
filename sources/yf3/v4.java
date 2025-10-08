package yf3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class v4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ vf3.f f436016d;

    /* renamed from: e */
    public final /* synthetic */ b5 f436017e;

    public v4(b5 b5Var, vf3.f fVar) {
        this.f436017e = b5Var;
        this.f436016d = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f436016d);
        nt0.n8.e().s(com.tencent.mm.plugin.appbrand.jsapi.finder.p0.CTRL_INDEX, this.f436017e);
    }
}
