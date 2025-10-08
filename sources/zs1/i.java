package zs1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;
import tw4.d5;

/* loaded from: classes2.dex */
public final class i extends d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f447302c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f447303d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f447304e;

    /* renamed from: f, reason: collision with root package name */
    public final int f447305f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        o.g(context, "context");
        this.f447302c = context;
        this.f447305f = (int) context.getResources().getDimension(R.dimen.f36550dv);
        setContentView(LayoutInflater.from(context).inflate(R.layout.dh_, (ViewGroup) null));
        setClippingEnabled(false);
        View viewFindViewById = getContentView().findViewById(R.id.a4z);
        o.f(viewFindViewById, "findViewById(...)");
        this.f447303d = (WeImageView) viewFindViewById;
        View viewFindViewById2 = getContentView().findViewById(R.id.cgz);
        o.f(viewFindViewById2, "findViewById(...)");
        ((ViewGroup) viewFindViewById2).setOnClickListener(new h(this));
    }

    public final void a(View anchor) {
        o.g(anchor, "anchor");
        if (!this.f447304e) {
            getContentView().measure(0, 0);
            this.f447304e = true;
        }
        int measuredWidth = getContentView().getMeasuredWidth();
        getContentView().getMeasuredHeight();
        int[] iArr = new int[2];
        anchor.getLocationInWindow(iArr);
        int width = iArr[0] + ((anchor.getWidth() - measuredWidth) / 2);
        int height = iArr[1] - (anchor.getHeight() * 2);
        int i16 = this.f447305f;
        int i17 = height + i16;
        int i18 = (qg.a(this.f447302c).f196354a - i16) - measuredWidth;
        int i19 = i16 + 0;
        if (width > i18) {
            width = i18;
        } else if (width < i19) {
            width = i19;
        }
        WeImageView weImageView = this.f447303d;
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(((iArr[0] + (anchor.getWidth() / 2)) - width) - (weImageView.getMeasuredWidth() / 2));
        showAtLocation(anchor, 0, width, i17);
    }
}
