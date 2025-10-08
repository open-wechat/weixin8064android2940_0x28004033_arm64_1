package zk2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s3 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f445777a;

    /* renamed from: b, reason: collision with root package name */
    public final View f445778b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f445779c;

    /* renamed from: d, reason: collision with root package name */
    public final View f445780d;

    public s3(ViewGroup root, View cartGroup) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(cartGroup, "cartGroup");
        this.f445777a = root;
        this.f445778b = cartGroup;
        this.f445779c = (ImageView) root.findViewById(R.id.l6l);
        this.f445780d = cartGroup.findViewById(R.id.t2i);
    }
}
