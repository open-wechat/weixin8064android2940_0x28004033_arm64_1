package ym2;

/* loaded from: classes2.dex */
public interface b0 {
    static /* synthetic */ void M(b0 b0Var, String str, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        b0Var.o(str, z16, z17);
    }

    void J(boolean z16);

    void f0(String str);

    void k();

    void o(String str, boolean z16, boolean z17);
}
