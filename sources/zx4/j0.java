package zx4;

import com.tencent.mm.autogen.events.CancelRecogImageFileEvent;
import dl.r1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes13.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f448078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(m0 m0Var) {
        super(0);
        this.f448078d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m0 m0Var = this.f448078d;
        HashMap map = m0Var.f448099d;
        Set setKeySet = map.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            z zVar = (z) map.get((String) it.next());
            CancelRecogImageFileEvent cancelRecogImageFileEvent = new CancelRecogImageFileEvent();
            r1 r1Var = cancelRecogImageFileEvent.f51373g;
            r1Var.getClass();
            r1Var.f213968a = zVar != null ? zVar.f448165a : 0L;
            cancelRecogImageFileEvent.e();
        }
        map.clear();
        m0Var.f448100e.clear();
        m0Var.f448101f.clear();
        return oh5.f0.f319900a;
    }
}
