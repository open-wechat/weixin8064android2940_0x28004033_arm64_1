package yf3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;

/* loaded from: classes7.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f435738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f435739e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435740f;

    public m1(ContactInfoUI contactInfoUI, View view, String str) {
        this.f435740f = contactInfoUI;
        this.f435738d = view;
        this.f435739e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        final String str = this.f435739e;
        n1 n1Var = new n1() { // from class: yf3.m1$$a
            @Override // yf3.n1
            public final Boolean apply(Object obj) {
                View view = (View) obj;
                if (view.getId() != R.id.m7k) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf((view.findViewById(android.R.id.title) instanceof TextView) && ((TextView) view.findViewById(android.R.id.title)).getText().equals(str));
            }
        };
        int i16 = ContactInfoUI.U;
        ContactInfoUI contactInfoUI = this.f435740f;
        View viewN6 = contactInfoUI.N6(this.f435738d, n1Var);
        if (viewN6 == null || viewN6.isAccessibilityFocused() || System.currentTimeMillis() - contactInfoUI.Q <= 0) {
            return;
        }
        contactInfoUI.Q = System.currentTimeMillis();
        viewN6.sendAccessibilityEvent(128);
    }
}
