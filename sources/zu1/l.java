package zu1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f447501d;

    /* renamed from: e */
    public final /* synthetic */ long f447502e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, long j16) {
        super(1);
        this.f447501d = mVar;
        this.f447502e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m mVar = this.f447501d;
        String str = mVar.f447504g;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(mVar.d());
        sb6.append(" mix end: ");
        g gVar = mVar.f447503f;
        sb6.append(gVar.f447487d);
        sb6.append(' ');
        sb6.append(zBooleanValue);
        m2.j(str, sb6.toString(), null);
        Iterator it = ((ArrayList) gVar.f447488e.f447464a).iterator();
        while (it.hasNext()) {
            ((lj3.a) it.next()).b();
        }
        boolean z16 = x8.f182599a;
        mVar.f447506i = System.currentTimeMillis() - this.f447502e;
        if (zBooleanValue) {
            m.e(mVar, true);
            mVar.b(pj0.u.f327774f);
        } else {
            m.e(mVar, false);
            mVar.b(pj0.u.f327775g);
        }
        return f0.f319900a;
    }
}
