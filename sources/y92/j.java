package y92;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final kc f433058a;

    /* renamed from: b, reason: collision with root package name */
    public final TextureView f433059b;

    /* renamed from: c, reason: collision with root package name */
    public final View f433060c;

    /* renamed from: d, reason: collision with root package name */
    public final View f433061d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f433062e;

    /* renamed from: f, reason: collision with root package name */
    public TextureView.SurfaceTextureListener f433063f;

    /* renamed from: g, reason: collision with root package name */
    public SurfaceTexture f433064g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f433065h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f433066i;

    /* renamed from: j, reason: collision with root package name */
    public final i f433067j;

    public j(ViewGroup root, kc basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f433058a = basePlugin;
        this.f433059b = (TextureView) root.findViewById(R.id.b58);
        this.f433060c = root.findViewById(R.id.oxy);
        this.f433061d = root.findViewById(R.id.imn);
        this.f433062e = (ViewGroup) root.findViewById(R.id.f40230b54);
        this.f433066i = true;
        this.f433067j = new i(this);
        b();
    }

    public final void a(ViewGroup viewGroup, Bitmap bitmap) {
        ImageView imageView = this.f433065h;
        if (imageView != null) {
            viewGroup.removeView(imageView);
        }
        ImageView imageView2 = this.f433065h;
        if (imageView2 == null) {
            imageView2 = new ImageView(a3.f181960a);
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        this.f433065h = imageView2;
        imageView2.setImageBitmap(bitmap);
        viewGroup.addView(this.f433065h, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void b() {
        View view = this.f433060c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicCameraPreviewManager", "initCameraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicCameraPreviewManager", "initCameraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f433061d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicCameraPreviewManager", "initCameraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicCameraPreviewManager", "initCameraView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f433059b.setSurfaceTextureListener(this.f433067j);
    }
}
