package zd2;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.p f443638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(xd2.p pVar) {
        super(1);
        this.f443638d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xd2.p pVar = (xd2.p) obj;
        xd2.p pVar2 = this.f443638d;
        return Boolean.valueOf(x8.D0(pVar2 != null ? pVar2.f422719a : null, pVar.f422719a));
    }
}
