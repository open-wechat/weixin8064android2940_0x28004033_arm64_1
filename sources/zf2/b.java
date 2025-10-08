package zf2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes9.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f444595a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f444596b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f444597c;

    public b(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.f444595a = constraintLayout;
        this.f444596b = imageView;
        this.f444597c = textView;
    }

    @Override // q5.a
    public View h() {
        return this.f444595a;
    }
}
