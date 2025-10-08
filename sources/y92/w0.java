package y92;

import wq4.l35;
import zd2.d4;

/* loaded from: classes3.dex */
public final class w0 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n92.c f433212a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f433213b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l35 f433214c;

    public w0(n92.c cVar, String str, l35 l35Var) {
        this.f433212a = cVar;
        this.f433213b = str;
        this.f433214c = l35Var;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicSettingModePanel", "set mic setting success micSettingFlag:" + j16, null);
        n92.c cVar = this.f433212a;
        ((d4) cVar.m().a(d4.class)).T.f405537f = this.f433213b;
        ((d4) cVar.m().a(d4.class)).T.f405538g = this.f433214c;
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicSettingModePanel", "set mic setting fail, errType:" + i16 + " errCode:" + i17, null);
    }
}
