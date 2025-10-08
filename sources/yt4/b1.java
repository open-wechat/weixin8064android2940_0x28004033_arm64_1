package yt4;

/* loaded from: classes8.dex */
public final class b1 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f439574a;

    public b1(m0 m0Var) {
        this.f439574a = m0Var;
    }

    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        boolean z16 = true;
        if (iArr != null) {
            int length = iArr.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    break;
                }
                if (iArr[i17] == -1) {
                    z16 = false;
                    break;
                }
                i17++;
            }
        }
        m0 m0Var = this.f439574a;
        if (z16) {
            m0Var.a(i0.GRANTED);
        } else {
            m0Var.a(i0.SYSTEM_REFUSE);
        }
    }
}
