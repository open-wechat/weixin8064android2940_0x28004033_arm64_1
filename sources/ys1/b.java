package ys1;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class b implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f439149a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f439150b;

    public b(c cVar, Bundle bundle) {
        this.f439150b = cVar;
        this.f439149a = bundle;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.BottomEntranceView", "OpenLiteApp fail", null);
        c cVar = this.f439150b;
        String str = cVar.f439153d.f91983d.f283854e;
        Bundle bundle = this.f439149a;
        bundle.putString("rawUrl", str);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).fa(cVar.f439153d.getContext(), bundle);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.BottomEntranceView", "OpenLiteApp success", null);
    }
}
