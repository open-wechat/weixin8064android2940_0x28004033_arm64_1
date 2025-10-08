package z71;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes8.dex */
public final class i implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f442310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f442311b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f442312c;

    public i(h0 h0Var, j jVar, l lVar) {
        this.f442310a = h0Var;
        this.f442311b = jVar;
        this.f442312c = lVar;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.c
    public void c(int i16) {
        Object obj = this.f442310a.f292782d;
        if (obj == null) {
            m2.e("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "requestFullscreen, page view is null", null);
            return;
        }
        int i17 = -90;
        if (i16 != -90) {
            if (i16 != 0) {
                i17 = 90;
                if (i16 != 90 && i16 == 180) {
                    i17 = 180;
                }
            } else {
                i17 = 0;
            }
        }
        p5 p5Var = (p5) obj;
        p5Var.p(new g(p5Var, this.f442311b, this.f442312c, i17));
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.c
    public void i() {
        Object obj = this.f442310a.f292782d;
        if (obj == null) {
            m2.e("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "exitFullscreen, page view is null", null);
        } else {
            p5 p5Var = (p5) obj;
            p5Var.p(new h(p5Var, this.f442311b, this.f442312c));
        }
    }
}
