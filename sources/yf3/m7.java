package yf3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.x0;
import di5.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m7 extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f435749d;

    public m7(a aVar) {
        this.f435749d = aVar;
        setColor(is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.f35365a5), is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.agr));
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/FriendProfilePreference$onBindView$1$4$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        this.f435749d.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/FriendProfilePreference$onBindView$1$4$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
