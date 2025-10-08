package yj0;

import android.text.TextUtils;
import com.tencent.mm.feature.performance.p4;
import fk.n;
import fk.p;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class j implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lf3.g f437160a;

    public j(lf3.g gVar) {
        this.f437160a = gVar;
    }

    @Override // fk.n
    public void a(p runtime) {
        o.g(runtime, "runtime");
        ((p4) this.f437160a).a(runtime);
    }

    @Override // fk.n
    public void b(p runtime) {
        o.g(runtime, "runtime");
        ((p4) this.f437160a).a(runtime);
    }

    @Override // fk.n
    public void c(p runtime) {
        com.tencent.mm.sdk.platformtools.g gVar;
        o.g(runtime, "runtime");
        lf3.e eVarB = ((p4) this.f437160a).b(runtime);
        try {
            gVar = (com.tencent.mm.sdk.platformtools.g) com.tencent.mm.sdk.platformtools.h.f182108a.call();
        } catch (Exception unused) {
            gVar = null;
        }
        if (gVar == null || TextUtils.isEmpty(gVar.f182088b)) {
            return;
        }
        eVarB.f298060e = gVar.f182088b;
    }
}
