package zp;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;

/* loaded from: classes10.dex */
public final class i implements r {

    /* renamed from: d */
    public final /* synthetic */ j f446538d;

    public i(j jVar) {
        this.f446538d = jVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        this.f446538d.f(bundle != null ? bundle.getBoolean("KEY_RESULT", false) : false);
    }
}
