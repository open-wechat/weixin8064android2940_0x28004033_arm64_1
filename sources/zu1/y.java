package zu1;

import android.view.Surface;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f447539d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.sight.base.b f447540e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, com.tencent.mm.plugin.sight.base.b bVar) {
        super(0);
        this.f447539d = zVar;
        this.f447540e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        a0 oVar;
        boolean zC = eo.h.c(23);
        z zVar = this.f447539d;
        if (zC) {
            m2.j("MicroMsg.EmojiMixer", "api level 23 user async decoder", null);
            String str = zVar.f447541a;
            com.tencent.mm.plugin.sight.base.b bVar = this.f447540e;
            int i16 = bVar != null ? bVar.f152630a : 0;
            hv1.j jVar = zVar.f447549i;
            if (jVar == null) {
                kotlin.jvm.internal.o.o("mixPixelBuffer");
                throw null;
            }
            Surface surface = jVar.f265280j;
            if (surface == null) {
                kotlin.jvm.internal.o.o("videoDecodeSurface");
                throw null;
            }
            oVar = new q(str, i16, surface);
        } else {
            m2.j("MicroMsg.EmojiMixer", "api level below 23 user sync decoder", null);
            String str2 = zVar.f447541a;
            hv1.j jVar2 = zVar.f447549i;
            if (jVar2 == null) {
                kotlin.jvm.internal.o.o("mixPixelBuffer");
                throw null;
            }
            Surface surface2 = jVar2.f265280j;
            if (surface2 == null) {
                kotlin.jvm.internal.o.o("videoDecodeSurface");
                throw null;
            }
            oVar = new o(str2, surface2);
        }
        zVar.f447548h = oVar;
        oVar.f447471a = v.f447536d;
        oVar.f447472b = new x(zVar);
        if (oVar.a() < 0) {
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markVideoDecoderInitFailed", null);
            g0.INSTANCE.B(1012L, 26L, 1L);
        }
        a0 a0Var = zVar.f447548h;
        if (a0Var != null) {
            a0Var.c();
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("videoDecoder");
        throw null;
    }
}
