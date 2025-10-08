package zd2;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f444115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(2);
        this.f444115d = wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        w wVar = this.f444115d;
        ((w) wVar.business(w.class)).f444286q = iIntValue;
        ((w) wVar.business(w.class)).f444287r = iIntValue2;
        com.tencent.mm.sdk.platformtools.m2.j("LiveUtil", "validVideoSize videoWidth:" + iIntValue + ",videoHeight:" + iIntValue2, null);
        boolean z16 = iIntValue > 0 && iIntValue2 > 0;
        com.tencent.mm.sdk.platformtools.m2.j("LiveUtil", "isLandscapeVideo validVideoSize:" + z16, null);
        if (z16 && iIntValue >= iIntValue2) {
            h hVar = wVar.f444285p;
            if (hVar != null) {
                hVar.setScaleType(1);
            }
        } else {
            h hVar2 = wVar.f444285p;
            if (hVar2 != null) {
                hVar2.setScaleType(0);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "onVideoSizeChange [" + iIntValue + " x " + iIntValue2 + ']', null);
        return oh5.f0.f319900a;
    }
}
