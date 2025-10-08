package zl4;

import android.view.View;
import com.tencent.mm.R;
import tl4.n0;

/* loaded from: classes13.dex */
public class l extends u {
    public l(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        this.f446245i.setVisibility(0);
        this.f446242f.setVisibility(8);
        this.f446250q.setVisibility(8);
        this.f446245i.setTag(this);
        this.f446245i.setOnClickListener(this.f446255v);
    }

    @Override // zl4.a
    public int h() {
        return 3;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        this.f446248o.setImageResource(R.raw.app_attach_file_icon_location);
        pl4.g gVar = (pl4.g) cVar;
        this.f446246m.setText(gVar.f328399s);
        this.f446247n.setText(gVar.f328403w);
        super.i(cVar, i16, i17);
    }

    @Override // zl4.u
    public View j() {
        return this.f446248o;
    }
}
