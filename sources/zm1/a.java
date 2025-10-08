package zm1;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ScrollView f446285a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f446286b;

    /* renamed from: c, reason: collision with root package name */
    public final ProgressBar f446287c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f446288d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f446289e;

    /* renamed from: f, reason: collision with root package name */
    public final Button f446290f;

    /* renamed from: g, reason: collision with root package name */
    public final RelativeLayout f446291g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f446292h;

    public a(ScrollView scrollView, WeImageView weImageView, ScrollView scrollView2, TextView textView, ProgressBar progressBar, WeImageView weImageView2, WeImageView weImageView3, RelativeLayout relativeLayout, WeImageView weImageView4, Button button, RelativeLayout relativeLayout2, TextView textView2) {
        this.f446285a = scrollView;
        this.f446286b = textView;
        this.f446287c = progressBar;
        this.f446288d = weImageView2;
        this.f446289e = weImageView3;
        this.f446290f = button;
        this.f446291g = relativeLayout2;
        this.f446292h = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f446285a;
    }
}
