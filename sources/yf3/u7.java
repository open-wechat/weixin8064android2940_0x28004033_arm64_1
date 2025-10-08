package yf3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;

/* loaded from: classes7.dex */
public class u7 implements y7 {

    /* renamed from: a */
    public final /* synthetic */ TextView f435987a;

    public u7(NormalProfileHeaderPreference normalProfileHeaderPreference, TextView textView) {
        this.f435987a = textView;
    }

    @Override // yf3.y7
    public CharSequence getText() {
        return this.f435987a.getText();
    }

    @Override // yf3.y7
    public View getView() {
        return this.f435987a;
    }

    @Override // yf3.y7
    public void setText(CharSequence charSequence) {
        this.f435987a.setText(charSequence);
    }
}
