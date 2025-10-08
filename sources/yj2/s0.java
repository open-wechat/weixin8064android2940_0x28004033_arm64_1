package yj2;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import tw4.h4;

/* loaded from: classes6.dex */
public final class s0 implements o55.n {

    /* renamed from: a, reason: collision with root package name */
    public static final s0 f437362a = new s0();

    @Override // o55.n
    public final View a(Context context, MenuItem menuItem) {
        View viewInflate = View.inflate(context, R.layout.c_6, null);
        View viewFindViewById = viewInflate.findViewById(R.id.h5n);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.cg7);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ((LinearLayout) viewFindViewById3).getLayoutParams().width = context.getResources().getDimensionPixelOffset(R.dimen.f36546dr);
        weImageView.setImageDrawable(menuItem.getIcon());
        textView.setText(menuItem.getTitle());
        h4 h4Var = (h4) menuItem;
        int i16 = h4Var.f367665u;
        int i17 = h4Var.f367657m;
        if (i16 != 0) {
            weImageView.setIconColor(i16);
        }
        if (i17 != 0) {
            textView.setTextColor(i17);
        }
        return viewInflate;
    }
}
