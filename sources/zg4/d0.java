package zg4;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.walletlock.gesture.ui.widget.PatternLockView;

/* loaded from: classes10.dex */
public class d0 {

    /* renamed from: a, reason: collision with root package name */
    public View f444728a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f444729b;

    /* renamed from: c, reason: collision with root package name */
    public PatternLockView f444730c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f444731d;

    public d0(Activity activity) {
        this.f444728a = null;
        this.f444729b = null;
        this.f444730c = null;
        this.f444731d = null;
        View viewInflate = View.inflate(activity, R.layout.bl8, null);
        this.f444728a = viewInflate;
        this.f444729b = (TextView) viewInflate.findViewById(R.id.onj);
        this.f444730c = (PatternLockView) this.f444728a.findViewById(R.id.kq5);
        this.f444731d = (TextView) this.f444728a.findViewById(R.id.omq);
    }
}
