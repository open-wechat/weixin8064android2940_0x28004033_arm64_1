package zx4;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f448067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecogQBarOfImageFileResultEvent f448068e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(m0 m0Var, RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent) {
        super(0);
        this.f448067d = m0Var;
        this.f448068e = recogQBarOfImageFileResultEvent;
    }

    @Override // di5.a
    public Object invoke() {
        m0 m0Var = this.f448067d;
        m0Var.getClass();
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = this.f448068e;
        String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
        if (str == null) {
            str = "";
        }
        HashMap map = m0Var.f448100e;
        ArrayList arrayList = (ArrayList) map.get(str);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ah0.v.V(new i0((u) it.next(), recogQBarOfImageFileResultEvent));
            }
        }
        z zVar = (z) m0Var.f448099d.remove(str);
        if (zVar != null) {
            m0Var.e(zVar);
        } else {
            zVar = null;
        }
        map.remove(str);
        if (m0Var.a(zVar)) {
            HashMap map2 = m0Var.f448101f;
            a0 a0Var = (a0) map2.get(str);
            if (a0Var == null) {
                a0 a0Var2 = new a0();
                a0Var2.f448028a = recogQBarOfImageFileResultEvent;
                a0Var2.f448029b = null;
                a0Var2.f448030c = true;
                map2.put(str, a0Var2);
            } else {
                a0Var.f448028a = recogQBarOfImageFileResultEvent;
                a0Var.f448029b = null;
                a0Var.f448030c = true;
            }
        }
        return oh5.f0.f319900a;
    }
}
