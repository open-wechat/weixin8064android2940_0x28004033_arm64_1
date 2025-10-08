package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class v7 implements y7 {

    /* renamed from: a */
    public final /* synthetic */ MMNeat7extView f436021a;

    public v7(NormalProfileHeaderPreference normalProfileHeaderPreference, MMNeat7extView mMNeat7extView) {
        this.f436021a = mMNeat7extView;
    }

    @Override // yf3.y7
    public CharSequence getText() {
        return this.f436021a.a();
    }

    @Override // yf3.y7
    public View getView() {
        return this.f436021a;
    }

    @Override // yf3.y7
    public void setText(CharSequence charSequence) throws Exception {
        this.f436021a.b(charSequence);
    }
}
