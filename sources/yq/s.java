package yq;

import android.content.res.Resources;
import com.tencent.mm.ext.ui.SwipeBackLayout;

/* loaded from: classes12.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f438424d;

    /* renamed from: e */
    public final /* synthetic */ t f438425e;

    public s(t tVar, boolean z16) {
        this.f438425e = tVar;
        this.f438424d = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        boolean z16 = this.f438424d;
        Boolean boolValueOf = Boolean.valueOf(z16);
        t tVar = this.f438425e;
        rc.c.c("MicroMsg.SwipeBackLayout", "on Complete, result %B, releaseLeft %d", boolValueOf, Integer.valueOf(tVar.f438427b));
        SwipeBackLayout swipeBackLayout = tVar.f438428c;
        swipeBackLayout.f61869t = z16;
        if (!z16) {
            swipeBackLayout.f61872w = false;
        } else if (tVar.f438427b > 0) {
            k.b(0.0f);
        } else {
            k.b(1.0f);
        }
        SwipeBackLayout swipeBackLayout2 = tVar.f438428c;
        swipeBackLayout2.getClass();
        rc.c.c("MicroMsg.SwipeBackLayout", "ashutest::markTranslucent %B", Boolean.valueOf(z16));
        swipeBackLayout2.f61870u = z16;
        if (z16) {
            SwipeBackLayout swipeBackLayout3 = tVar.f438428c;
            if (swipeBackLayout3.f61873x) {
                int i16 = tVar.f438427b;
                if (i16 == 0) {
                    g.a(swipeBackLayout3.f61862m, 200L, 0.0f, 0.0f, new p(this));
                } else {
                    g.a(swipeBackLayout3.f61862m, 200L, i16, 0.0f, new r(this));
                    k.a(true, tVar.f438427b);
                }
            }
        }
        tVar.f438428c.f61873x = false;
    }
}
