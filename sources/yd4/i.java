package yd4;

import od4.k0;

/* loaded from: classes13.dex */
public class i implements de5.h {
    public i(n nVar) {
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "VoipCS_play_end_sound";
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = a.f434983b;
        if (aVar == null) {
            if (aVar == null) {
                a.f434983b = new a();
            }
            a.f434983b = a.f434983b;
        }
        k0 k0Var = a.f434983b.f434984a;
        if (k0Var != null) {
            k0Var.b("close_lower_volume", false, 0, true);
        }
    }
}
