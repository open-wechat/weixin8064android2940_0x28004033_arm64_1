package z5;

import a6.j;
import android.content.Context;
import android.os.Build;
import c6.w;
import t5.b0;

/* loaded from: classes11.dex */
public class e extends d {
    public e(Context context, f6.a aVar) {
        super(j.a(context, aVar).f1354c);
    }

    @Override // z5.d
    public boolean a(w wVar) {
        return wVar.f19751j.f361475a == b0.CONNECTED;
    }

    @Override // z5.d
    public boolean b(Object obj) {
        y5.b bVar = (y5.b) obj;
        return Build.VERSION.SDK_INT >= 26 ? (bVar.f429977a && bVar.f429978b) ? false : true : true ^ bVar.f429977a;
    }
}
