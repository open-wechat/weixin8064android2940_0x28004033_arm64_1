package zf2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes9.dex */
public final class d implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f444602a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f444603b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f444604c;

    public d(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.f444602a = constraintLayout;
        this.f444603b = imageView;
        this.f444604c = textView;
    }

    @Override // q5.a
    public View h() {
        return this.f444602a;
    }
}
