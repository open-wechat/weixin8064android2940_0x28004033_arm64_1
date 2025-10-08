package z65;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import java.util.ArrayList;
import tw4.q8;

/* loaded from: classes3.dex */
public final class a extends q8 {

    /* renamed from: g, reason: collision with root package name */
    public final Activity f442098g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f442099h;

    public a(Activity activity, ArrayList data) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(data, "data");
        this.f442098g = activity;
        this.f442099h = data;
    }

    @Override // tw4.q8
    public MultiTouchImageView c(int i16, boolean z16) {
        return null;
    }

    @Override // tw4.q8
    public Object d(int i16, View view, ViewGroup viewGroup) {
        ArrayList arrayList = this.f442099h;
        if (view != null) {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.view.page.ImageQueryGalleryViewHolder");
            String str = ((QueryImageData) arrayList.get(i16)).f50558g;
            kotlin.jvm.internal.o.f(str, "getScanImagePath(...)");
            ((b) tag).a(str);
            return view;
        }
        View viewInflate = View.inflate(this.f442098g, R.layout.bki, null);
        kotlin.jvm.internal.o.d(viewInflate);
        b bVar = new b(viewInflate);
        viewInflate.setTag(bVar);
        String str2 = ((QueryImageData) arrayList.get(i16)).f50558g;
        kotlin.jvm.internal.o.f(str2, "getScanImagePath(...)");
        bVar.a(str2);
        return viewInflate;
    }

    @Override // tw4.q8
    public WxImageView f(int i16, boolean z16) {
        View viewE = e(i16);
        if (viewE == null) {
            return null;
        }
        View viewFindViewById = viewE.findViewById(R.id.h_l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        if (z16 && viewFindViewById.getVisibility() == 8) {
            return null;
        }
        return (WxImageView) viewFindViewById;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f442099h.size();
    }
}
