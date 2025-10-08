package ye2;

/* loaded from: classes2.dex */
public interface b extends gj2.c {
    static void m(b bVar, long j16, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: autoFlingToRefresh");
        }
        if ((i16 & 1) != 0) {
            j16 = 0;
        }
        f1 f1Var = (f1) bVar;
        f1Var.getClass();
        we2.u0.f391426a.m("Finder.MegaVideoViewCallback", "autoFlingToRefresh delayStart=" + j16);
        if (j16 <= 0) {
            f1Var.f().post(new q0(f1Var));
        } else {
            f1Var.f().postDelayed(new r0(f1Var), j16);
        }
    }
}
