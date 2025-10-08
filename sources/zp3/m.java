package zp3;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.widget.PrivacyUpdatePreference;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ PrivacyUpdatePreference f446773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(PrivacyUpdatePreference privacyUpdatePreference) {
        super(0);
        this.f446773d = privacyUpdatePreference;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f446773d.L;
        if (view != null) {
            return (ImageView) view.findViewById(R.id.lqe);
        }
        return null;
    }
}
