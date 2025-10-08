package zl4;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.o1;
import tl4.n0;

/* loaded from: classes13.dex */
public class h extends u {
    public h(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        this.f446245i.setVisibility(0);
        this.f446242f.setVisibility(8);
        this.f446250q.setVisibility(8);
        this.f446245i.setTag(this);
        this.f446245i.setOnClickListener(this.f446255v);
    }

    @Override // zl4.a
    public int h() {
        return 5;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        pl4.d dVar = (pl4.d) cVar;
        this.f446248o.setImageResource(o1.d(dVar.f328410u));
        this.f446246m.setText(dVar.f328408s);
        this.f446247n.setText(dVar.f328409t);
        super.i(cVar, i16, i17);
    }

    @Override // zl4.u
    public View j() {
        return this.f446248o;
    }
}
