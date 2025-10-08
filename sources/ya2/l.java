package ya2;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import zd2.d4;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f433407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar) {
        super(0);
        this.f433407d = nVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        n nVar = this.f433407d;
        String str = nVar.f433412g;
        StringBuilder sb6 = new StringBuilder("onTimerUpdateData linkMicVisitorUserList:");
        tb2.e eVar = nVar.f433410e;
        sb6.append(eVar != null ? ((d4) eVar.a(d4.class)).f443698o : null);
        m2.j(str, sb6.toString(), null);
        nVar.m(((d4) eVar.a(d4.class)).T.f405535d);
        return f0.f319900a;
    }
}
