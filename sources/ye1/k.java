package ye1;

import com.tencent.mm.sdk.platformtools.m2;
import ff.i1;

/* loaded from: classes10.dex */
public final class k implements ff.l {

    /* renamed from: b */
    public final ff.m f435069b;

    public k(ff.t weEffectManager) {
        ff.m i1Var;
        kotlin.jvm.internal.o.g(weEffectManager, "weEffectManager");
        if (weEffectManager instanceof y) {
            m2.s("MicroMsg.AppBrand.StickerApplyAdapter", "weEffectManager is IWeEffectWorkaroundManager", null);
            i1Var = ((k) ((y) weEffectManager).f435109c).f435069b;
        } else {
            i1Var = new i1(weEffectManager);
        }
        this.f435069b = i1Var;
    }

    @Override // ff.m
    public void a(ff.s type, String path) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(path, "path");
        this.f435069b.a(type, path);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0147 A[SYNTHETIC] */
    @Override // ff.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l(ff.s r24, java.util.List r25, org.json.JSONObject r26) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ye1.k.l(ff.s, java.util.List, org.json.JSONObject):boolean");
    }
}
