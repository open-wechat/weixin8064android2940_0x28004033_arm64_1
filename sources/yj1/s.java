package yj1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class s implements wm.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xj1.e f437245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f437246e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f437247f;

    public s(xj1.e eVar, View view, t tVar) {
        this.f437245d = eVar;
        this.f437246e = view;
        this.f437247f = tVar;
    }

    @Override // wm.q
    public void I4() {
        m2.j("BizFans.BizFansConvClickListener", "onChattingUIEnter", null);
        ah0.v.J(null, new r(this.f437245d));
    }

    @Override // wm.q
    public boolean Z2() {
        m2.j("BizFans.BizFansConvClickListener", "onChattingUIExit", null);
        jw4.c cVar = new jw4.c(this.f437246e);
        Pattern pattern = ah0.v.f3296a;
        x3.i(cVar, 0L);
        xj1.h hVarFa = rj1.z0.fa();
        String field_sessionId = this.f437245d.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        hVarFa.G0(field_sessionId);
        this.f437247f.f437249a.getClass();
        return false;
    }
}
