package yf3;

import android.view.View;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class v implements i80.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CharSequence f436009a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f436010b;

    public v(w wVar, CharSequence charSequence) {
        this.f436010b = wVar;
        this.f436009a = charSequence;
    }

    @Override // i80.p
    public void a(String str) {
        w wVar = this.f436010b;
        wVar.f436034e.f144903z[1] = 1;
        if (!yy0.t1.b(str)) {
            wVar.f436034e.f144903z[2] = 1;
        }
        wVar.f436034e.f144886f.setText(((Object) this.f436009a) + str);
        wVar.f436034e.f144886f.clearFocus();
        View view = wVar.f436034e.f144890m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/AddDescriptionUI$WriteRemarkSpan$1", "onClick", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/profile/ui/AddDescriptionUI$WriteRemarkSpan$1", "onClick", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
