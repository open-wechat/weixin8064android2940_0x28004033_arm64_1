package z65;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.widget.TextView;
import com.davemorrissey.labs.subscaleview.view.ImageSource;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final View f442101a;

    /* renamed from: b, reason: collision with root package name */
    public final WxImageView f442102b;

    /* renamed from: c, reason: collision with root package name */
    public final View f442103c;

    public b(View convertView) {
        kotlin.jvm.internal.o.g(convertView, "convertView");
        this.f442101a = convertView;
        View viewFindViewById = convertView.findViewById(R.id.h_l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f442102b = (WxImageView) viewFindViewById;
        View viewFindViewById2 = convertView.findViewById(R.id.h_g);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f442103c = viewFindViewById2;
    }

    public final void a(String str) {
        String origPath = str;
        kotlin.jvm.internal.o.g(origPath, "origPath");
        if (y1.g(str)) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            origPath = c2.ya().d1(origPath);
            kotlin.jvm.internal.o.f(origPath, "exportToJpgAndGetFullPath(...)");
        }
        m2.j("MicroMsg.ImageQueryGalleryViewHolder", "setImage >> ".concat(origPath), null);
        boolean zK = w6.k(origPath);
        WxImageView wxImageView = this.f442102b;
        if (zK && !wk5.i0.l(origPath, ".temp", false)) {
            m2.j("MicroMsg.ImageQueryGalleryViewHolder", "setImage >> is set", null);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            Bitmap bitmapD = com.tencent.mm.graphics.e.d(origPath, options);
            if (bitmapD != null) {
                bitmapD.recycle();
            }
            int iA = com.tencent.mm.sdk.platformtools.l.a(origPath);
            wxImageView.setVisibility(0);
            View view = this.f442103c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/view/page/ImageQueryGalleryViewHolder", "setImage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/view/page/ImageQueryGalleryViewHolder", "setImage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wxImageView.setOrientation(iA);
            int i16 = options.outWidth;
            int i17 = options.outHeight;
            wxImageView.f64221h = i16;
            wxImageView.f64222i = i17;
            wxImageView.i();
            wxImageView.t(origPath, ImageSource.uri(origPath));
            return;
        }
        boolean zL = wk5.i0.l(origPath, ".temp", false);
        View view2 = this.f442103c;
        if (zL) {
            m2.j("MicroMsg.ImageQueryGalleryViewHolder", "path: " + origPath + " is error", null);
            View view3 = this.f442103c;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/view/page/ImageQueryGalleryViewHolder", "setImage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/view/page/ImageQueryGalleryViewHolder", "setImage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wxImageView.setVisibility(8);
            View viewFindViewById = view2.findViewById(R.id.h_a);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            ((TextView) viewFindViewById).setText(R.string.fza);
            return;
        }
        m2.j("MicroMsg.ImageQueryGalleryViewHolder", "path: " + origPath + " is no exist", null);
        View view4 = this.f442103c;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/view/page/ImageQueryGalleryViewHolder", "setImage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/view/page/ImageQueryGalleryViewHolder", "setImage", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        wxImageView.setVisibility(8);
        View viewFindViewById2 = view2.findViewById(R.id.h_a);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ((TextView) viewFindViewById2).setText(R.string.fz_);
    }
}
