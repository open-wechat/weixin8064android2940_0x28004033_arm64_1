package zk2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class m extends tw4.d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f445644c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f445645d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f445646e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f445647f;

    /* renamed from: g, reason: collision with root package name */
    public final int f445648g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f445644c = context;
        this.f445648g = (int) context.getResources().getDimension(R.dimen.f36550dv);
        setContentView(LayoutInflater.from(context).inflate(R.layout.aou, (ViewGroup) null));
        setClippingEnabled(false);
        View viewFindViewById = getContentView().findViewById(R.id.a4z);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f445645d = (WeImageView) viewFindViewById;
        View viewFindViewById2 = getContentView().findViewById(R.id.cgz);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f445647f = (ViewGroup) viewFindViewById2;
    }

    public final void a(View anchor) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (!this.f445646e) {
            getContentView().measure(0, 0);
            this.f445646e = true;
        }
        int measuredWidth = getContentView().getMeasuredWidth();
        getContentView().getMeasuredHeight();
        int[] iArr = new int[2];
        anchor.getLocationInWindow(iArr);
        int width = iArr[0] + ((anchor.getWidth() - measuredWidth) / 2);
        int height = iArr[1] + anchor.getHeight();
        int i16 = qg.a(this.f445644c).f196354a;
        int i17 = this.f445648g;
        int i18 = (i16 - i17) - measuredWidth;
        int i19 = i17 + 0;
        if (width > i18) {
            width = i18;
        } else if (width < i19) {
            width = i19;
        }
        WeImageView weImageView = this.f445645d;
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(((iArr[0] + (anchor.getWidth() / 2)) - width) - (weImageView.getMeasuredWidth() / 2));
        showAtLocation(anchor, 0, width, height);
    }
}
