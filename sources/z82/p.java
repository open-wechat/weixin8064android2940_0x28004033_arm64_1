package z82;

import ae2.s;
import oh5.f0;

/* loaded from: classes14.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f442827d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar) {
        super(0);
        this.f442827d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        r rVar = this.f442827d;
        y82.a aVar = rVar.f442830b;
        if (aVar != null) {
            s sVar = rVar.f442834f;
            if (sVar == null || (str = sVar.f2682a) == null) {
                str = "";
            }
            aVar.d(str);
        }
        return f0.f319900a;
    }
}
