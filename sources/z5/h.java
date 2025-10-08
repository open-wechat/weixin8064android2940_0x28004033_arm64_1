package z5;

import a6.j;
import android.content.Context;
import android.os.Build;
import c6.w;
import t5.b0;

/* loaded from: classes11.dex */
public class h extends d {
    public h(Context context, f6.a aVar) {
        super(j.a(context, aVar).f1354c);
    }

    @Override // z5.d
    public boolean a(w wVar) {
        b0 b0Var = wVar.f19751j.f361475a;
        return b0Var == b0.UNMETERED || (Build.VERSION.SDK_INT >= 30 && b0Var == b0.TEMPORARILY_UNMETERED);
    }

    @Override // z5.d
    public boolean b(Object obj) {
        y5.b bVar = (y5.b) obj;
        return !bVar.f429977a || bVar.f429979c;
    }
}
