package zp3;

import android.R;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.setting.ui.widget.PrivacyUpdatePreference;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PrivacyUpdatePreference f446774d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(PrivacyUpdatePreference privacyUpdatePreference) {
        super(0);
        this.f446774d = privacyUpdatePreference;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f446774d.L;
        if (view != null) {
            return (TextView) view.findViewById(R.id.title);
        }
        return null;
    }
}
