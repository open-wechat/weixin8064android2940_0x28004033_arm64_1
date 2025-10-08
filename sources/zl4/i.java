package zl4;

import android.content.Context;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import tl4.n0;

/* loaded from: classes13.dex */
public class i extends a {

    /* renamed from: f, reason: collision with root package name */
    public final TextView f446209f;

    /* renamed from: g, reason: collision with root package name */
    public final View f446210g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearLayout f446211h;

    public i(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.kek);
        this.f446211h = linearLayout;
        linearLayout.setVisibility(0);
        this.f446209f = (TextView) view.findViewById(R.id.kem);
        this.f446210g = view.findViewById(R.id.kel);
    }

    @Override // zl4.a
    public int h() {
        return -3;
    }

    @Override // zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        if (cVar.c() != -3) {
            return;
        }
        int i18 = this.f446193d.f365683q;
        LinearLayout linearLayout = this.f446211h;
        if (i18 == 3) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        pl4.e eVar = (pl4.e) cVar;
        if (eVar.f328368s <= 0) {
            return;
        }
        TextView textView = this.f446209f;
        Context context = textView.getContext();
        long j16 = eVar.f328368s;
        Object obj = j16 < 3600000 ? "" : DateFormat.format(context.getString(R.string.cbf), j16);
        textView.setText(textView.getContext().getString(R.string.h_q) + " " + obj);
    }
}
