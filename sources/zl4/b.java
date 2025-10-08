package zl4;

import android.view.View;
import tl4.n0;

/* loaded from: classes13.dex */
public class b extends u {
    public b(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        this.f446245i.setVisibility(8);
        this.f446242f.setVisibility(8);
        this.f446250q.setVisibility(8);
        this.f446245i.setOnClickListener(null);
    }

    @Override // zl4.a
    public int h() {
        return -2;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        super.i(cVar, i16, i17);
        if (cVar.c() == -2 && this.f446193d.f365683q == 3) {
            this.f446253t.setVisibility(0);
        }
    }
}
