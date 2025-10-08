package zd2;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.p f443972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(xd2.p pVar) {
        super(1);
        this.f443972d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xd2.p pVar = (xd2.p) obj;
        xd2.p pVar2 = this.f443972d;
        return Boolean.valueOf(x8.D0(pVar2 != null ? pVar2.f422719a : null, pVar.f422719a));
    }
}
