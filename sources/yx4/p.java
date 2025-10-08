package yx4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f440312d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.hjj);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f440312d = (TextView) viewFindViewById;
    }
}
