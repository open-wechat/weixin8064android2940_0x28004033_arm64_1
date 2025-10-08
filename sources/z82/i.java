package z82;

import ae2.s;
import oh5.f0;

/* loaded from: classes14.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f442807d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar) {
        super(0);
        this.f442807d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        l lVar = this.f442807d;
        y82.a aVar = lVar.f442811b;
        if (aVar != null) {
            s sVar = lVar.f442819j;
            if (sVar == null || (str = sVar.f2682a) == null) {
                str = "";
            }
            aVar.d(str);
        }
        return f0.f319900a;
    }
}
