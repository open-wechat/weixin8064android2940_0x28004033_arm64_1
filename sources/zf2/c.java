package zf2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class c implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f444598a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f444599b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f444600c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f444601d;

    public c(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, WeImageView weImageView) {
        this.f444598a = constraintLayout;
        this.f444599b = imageView;
        this.f444600c = textView;
        this.f444601d = weImageView;
    }

    @Override // q5.a
    public View h() {
        return this.f444598a;
    }
}
