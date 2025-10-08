package z5;

import a6.j;
import android.content.Context;
import c6.w;
import t5.a0;
import t5.b0;

/* loaded from: classes11.dex */
public class g extends d {
    static {
        a0.e("NetworkNotRoamingCtrlr");
    }

    public g(Context context, f6.a aVar) {
        super(j.a(context, aVar).f1354c);
    }

    @Override // z5.d
    public boolean a(w wVar) {
        return wVar.f19751j.f361475a == b0.NOT_ROAMING;
    }

    @Override // z5.d
    public boolean b(Object obj) {
        y5.b bVar = (y5.b) obj;
        return (bVar.f429977a && bVar.f429980d) ? false : true;
    }
}
