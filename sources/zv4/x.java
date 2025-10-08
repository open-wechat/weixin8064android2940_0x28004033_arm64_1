package zv4;

import bv4.n0;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;
import java.util.List;
import wk5.i0;

/* loaded from: classes.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f447762d;

    public x(List list) {
        this.f447762d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wv4.h hVarGa;
        for (String str : this.f447762d) {
            if (i0.x(str, "wxalite", false, 2, null) && (hVarGa = ((v0) ((c0) n0.c(c0.class))).ga(str)) != null) {
                hVarGa.onCallBackStartPeriod(str);
            }
        }
    }
}
