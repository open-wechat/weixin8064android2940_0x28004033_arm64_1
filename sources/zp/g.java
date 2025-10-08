package zp;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import yp.p;

/* loaded from: classes3.dex */
public final class g implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f446537a;

    public g(r rVar) {
        this.f446537a = rVar;
    }

    @Override // yp.p
    public void a(boolean z16) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("KEY_RESULT", z16);
        r rVar = this.f446537a;
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
