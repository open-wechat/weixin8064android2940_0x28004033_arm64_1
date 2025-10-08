package zl4;

import android.view.View;
import com.tencent.mm.R;
import tl4.n0;

/* loaded from: classes13.dex */
public class g0 extends u {
    public g0(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        this.f446245i.setVisibility(0);
        this.f446242f.setVisibility(8);
        this.f446250q.setVisibility(8);
        this.f446245i.setTag(this);
        this.f446245i.setOnClickListener(this.f446255v);
    }

    @Override // zl4.a
    public int h() {
        return 0;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        this.f446248o.setImageResource(R.raw.msg_state_fail_resend);
        pl4.j jVar = (pl4.j) cVar;
        this.f446246m.setText(jVar.f328380s);
        this.f446247n.setText(jVar.f328381t);
        super.i(cVar, i16, i17);
    }
}
