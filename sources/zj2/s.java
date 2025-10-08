package zj2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f445263d;

    /* renamed from: e, reason: collision with root package name */
    public final View f445264e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f445265f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f445266g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f445267h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f445268i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f445268i = tVar;
        this.f445263d = itemView;
        this.f445264e = itemView.findViewById(R.id.o6y);
        this.f445265f = (TextView) itemView.findViewById(R.id.khp);
        this.f445266g = (ImageView) itemView.findViewById(R.id.gdc);
        this.f445267h = (TextView) itemView.findViewById(R.id.gdb);
    }
}
