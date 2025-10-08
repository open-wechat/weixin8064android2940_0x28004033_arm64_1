package yf3;

import org.json.JSONException;

/* loaded from: classes7.dex */
public class x6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y6 f436071d;

    public x6(y6 y6Var) {
        this.f436071d = y6Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetWxGame", "doClearData", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetWxGame", "doClearData result:%d", Integer.valueOf(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().R0("gh_25d9ac85a4bc")));
        if (((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).ya()) {
            this.f436071d.f436097d.a("clearAllMessage", true);
        } else {
            ((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).Ca();
        }
    }
}
