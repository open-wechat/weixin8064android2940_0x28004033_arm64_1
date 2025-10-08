package yc4;

import android.os.Handler;
import com.tencent.mm.app.r2;
import rg0.j1;

/* loaded from: classes8.dex */
public class y implements r2 {
    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            ol.j.f320412g.a(new s());
        }
    }
}
