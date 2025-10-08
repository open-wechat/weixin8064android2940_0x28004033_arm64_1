package ze2;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.List;
import we2.u0;

/* loaded from: classes2.dex */
public class n extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.dkb;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        o(holder);
    }

    @Override // c75.r
    /* renamed from: n */
    public void h(s0 holder, af2.b item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        u0 u0Var = u0.f391426a;
        StringBuilder sb6 = new StringBuilder("onBindViewHolder ");
        String str = item.f2893d;
        sb6.append(str);
        u0Var.l("Finder.MegaVideo.TitleConvert", sb6.toString());
        TextView textView = (TextView) holder.itemView.findViewById(R.id.obc);
        textView.setText(str);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = item.f2894e.height;
    }

    public void o(s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.obc);
        if (textView != null) {
            sj.a(textView);
            textView.setTextColor(holder.f20431e.getResources().getColor(R.color.abw));
        }
    }
}
