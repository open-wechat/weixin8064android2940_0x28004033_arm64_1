package zi2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f445055d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(1);
        this.f445055d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.e("PreloadGlobalInfoCGIFetcher", "fetch error", it);
        this.f445055d.f445058e.set(false);
        return f0.f319900a;
    }
}
