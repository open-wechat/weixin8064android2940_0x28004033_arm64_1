package z5;

import a6.j;
import android.content.Context;
import android.os.Build;
import c6.w;
import t5.a0;
import t5.b0;

/* loaded from: classes11.dex */
public class f extends d {

    /* renamed from: e, reason: collision with root package name */
    public static final String f441934e = a0.e("NetworkMeteredCtrlr");

    public f(Context context, f6.a aVar) {
        super(j.a(context, aVar).f1354c);
    }

    @Override // z5.d
    public boolean a(w wVar) {
        return wVar.f19751j.f361475a == b0.METERED;
    }

    @Override // z5.d
    public boolean b(Object obj) {
        y5.b bVar = (y5.b) obj;
        boolean z16 = true;
        if (Build.VERSION.SDK_INT < 26) {
            a0.c().a(f441934e, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
            return !bVar.f429977a;
        }
        if (bVar.f429977a && bVar.f429979c) {
            z16 = false;
        }
        return z16;
    }
}
