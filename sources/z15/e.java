package z15;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class e implements q43.c {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f441098a;

    /* renamed from: b, reason: collision with root package name */
    public final q43.b f441099b;

    /* renamed from: c, reason: collision with root package name */
    public final List f441100c;

    /* renamed from: d, reason: collision with root package name */
    public final LifecycleScope f441101d;

    public e(AppCompatActivity activity, q43.b cacheManager) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(cacheManager, "cacheManager");
        this.f441098a = activity;
        this.f441099b = cacheManager;
        this.f441100c = new ArrayList();
        this.f441101d = new LifecycleScope("ChatImageLoaderImpl", activity, 1);
    }

    @Override // q43.c
    public void a(q43.f loadParam, q43.i callback) {
        kotlin.jvm.internal.o.g(loadParam, "loadParam");
        kotlin.jvm.internal.o.g(callback, "callback");
        loadParam.c();
        ((ArrayList) this.f441100c).add(us4.i.d(this.f441101d, null, new d(this, loadParam, callback, null), 1, null));
    }

    @Override // q43.c
    public Bitmap b(q43.f loadParam) {
        kotlin.jvm.internal.o.g(loadParam, "loadParam");
        loadParam.c();
        Bitmap bitmapB = this.f441099b.b(loadParam);
        if (bitmapB != null) {
            return bitmapB;
        }
        return null;
    }

    @Override // q43.c
    public void recycle() {
        Iterator it = this.f441100c.iterator();
        while (it.hasNext()) {
            o2.a((q2) it.next(), null, 1, null);
        }
    }
}
