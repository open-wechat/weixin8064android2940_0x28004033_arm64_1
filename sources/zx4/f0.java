package zx4;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f448061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecogQBarOfImageFileFailedEvent f448062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(m0 m0Var, RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent) {
        super(0);
        this.f448061d = m0Var;
        this.f448062e = recogQBarOfImageFileFailedEvent;
    }

    @Override // di5.a
    public Object invoke() {
        m0 m0Var = this.f448061d;
        m0Var.getClass();
        RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = this.f448062e;
        String str = recogQBarOfImageFileFailedEvent.f52009g.f212733a;
        if (str == null) {
            str = "";
        }
        z zVar = (z) m0Var.f448099d.remove(str);
        if (zVar != null) {
            m0Var.e(zVar);
            recogQBarOfImageFileFailedEvent.f52009g.getClass();
        } else {
            zVar = null;
        }
        HashMap map = m0Var.f448100e;
        ArrayList arrayList = (ArrayList) map.get(str);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ah0.v.V(new h0((u) it.next(), recogQBarOfImageFileFailedEvent));
            }
        }
        map.remove(str);
        if (m0Var.a(zVar)) {
            HashMap map2 = m0Var.f448101f;
            a0 a0Var = (a0) map2.get(str);
            if (a0Var == null) {
                a0 a0Var2 = new a0();
                a0Var2.f448029b = recogQBarOfImageFileFailedEvent;
                a0Var2.f448028a = null;
                a0Var2.f448030c = false;
                map2.put(str, a0Var2);
            } else {
                a0Var.f448029b = recogQBarOfImageFileFailedEvent;
                a0Var.f448028a = null;
                a0Var.f448030c = false;
            }
        }
        return oh5.f0.f319900a;
    }
}
