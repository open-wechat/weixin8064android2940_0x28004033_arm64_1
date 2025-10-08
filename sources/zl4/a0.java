package zl4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import tl4.n0;

/* loaded from: classes13.dex */
public class a0 extends u {

    /* renamed from: y, reason: collision with root package name */
    public View f446195y;

    public a0(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        this.f446245i.setVisibility(8);
        this.f446242f.setVisibility(8);
        this.f446250q.setVisibility(8);
        this.f446245i.setOnClickListener(null);
        this.f446251r.setOnClickListener(new z(this));
    }

    @Override // zl4.a
    public int h() {
        return -1;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        super.i(cVar, i16, i17);
        if (cVar.c() != -1) {
            return;
        }
        LinearLayout linearLayout = this.f446252s;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        linearLayout.setLayoutParams(layoutParams);
        this.f446251r.setVisibility(0);
        this.f446195y = this.itemView.findViewById(R.id.f42509kf0);
    }
}
