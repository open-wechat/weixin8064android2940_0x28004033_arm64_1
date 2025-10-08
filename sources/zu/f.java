package zu;

import ah0.v;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ l f447444d;

    public f(l lVar) {
        this.f447444d = lVar;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        v.V(new d(this));
        if (z16) {
            l lVar = this.f447444d;
            kotlinx.coroutines.l.d(lVar.f447462d, null, null, new e(lVar, f17, f16, null), 3, null);
            return true;
        }
        l lVar2 = this.f447444d;
        synchronized (this) {
            Result.Companion companion = Result.INSTANCE;
            lVar2.f447460b = Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("Location failed"))));
            di5.l lVar3 = lVar2.f447461c;
            if (lVar3 != null) {
                Result result = lVar2.f447460b;
                o.d(result);
                lVar3.invoke(result);
            }
            lVar2.f447461c = null;
        }
        return false;
    }
}
