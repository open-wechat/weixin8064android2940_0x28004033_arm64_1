package zi2;

import com.tencent.mm.sdk.platformtools.m2;
import j61.n1;
import java.util.LinkedList;
import oh5.f0;
import wq4.ni2;
import wq4.uk2;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f445054d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(1);
        this.f445054d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        uk2 response = (uk2) obj;
        kotlin.jvm.internal.o.g(response, "response");
        if (response.getInteger(2) > 0) {
            p.f445056f = response.getInteger(2) * 1000;
        }
        m2.j("PreloadGlobalInfoCGIFetcher", "onSceneEnd min_refresh_interval:" + response.getInteger(2), null);
        a.f445003a.b((ni2) response.getCustom(1), new LinkedList(), n1.CTRL_INDEX);
        this.f445054d.f445058e.set(false);
        return f0.f319900a;
    }
}
