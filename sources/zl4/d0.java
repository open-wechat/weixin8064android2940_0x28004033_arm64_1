package zl4;

/* loaded from: classes13.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e0 f446200d;

    public d0(e0 e0Var) {
        this.f446200d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f446200d;
        if (e0Var.f446203d.f328365k != 0) {
            int i16 = e0Var.f446205f.f446206f.getSelection().f365717d;
            if (i16 == e0Var.f446203d.f328407s.length()) {
                e0Var.f446205f.f446206f.v();
                e0Var.f446205f.f446206f.getText().append((CharSequence) "\n");
                e0Var.f446205f.f446206f.B();
                e0Var.f446205f.f446206f.setSelection(i16);
            }
            pl4.i iVar = e0Var.f446203d;
            iVar.f328365k = 0;
            int i17 = iVar.f328366l;
            if (i17 == 1) {
                e0Var.f446205f.f446206f.s(vl4.w.f384410d, Boolean.TRUE);
            } else if (i17 == 3) {
                e0Var.f446205f.f446206f.s(vl4.w.f384409c, Boolean.TRUE);
            } else if (i17 == 2) {
                e0Var.f446205f.f446206f.s(vl4.w.f384411e, Boolean.TRUE);
            }
        }
    }
}
