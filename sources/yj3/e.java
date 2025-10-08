package yj3;

import android.widget.TextView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e extends r {
    @Override // c75.r
    public int e() {
        return R.layout.dpp;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        d item = (d) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f43342sb0);
        if (textView == null) {
            return;
        }
        textView.setText(item.f437391d.f403403e);
    }
}
