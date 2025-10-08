package yf3;

import android.content.Intent;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.ui.contact.ContactSayHiImagePreviewUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class mc extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f435755e;

    public mc(ud udVar, kotlin.jvm.internal.h0 h0Var) {
        this.f435754d = udVar;
        this.f435755e = h0Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initCommonSayHi$1$1$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        String path = (String) this.f435755e.f292782d;
        ud udVar = this.f435754d;
        udVar.getClass();
        kotlin.jvm.internal.o.g(path, "path");
        Intent intent = new Intent(udVar.getActivity(), (Class<?>) ContactSayHiImagePreviewUI.class);
        j45.t.e(intent, true);
        intent.putExtra("Contact_User", udVar.getUsername());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(path);
        intent.putExtra("remark_image_path", arrayList2);
        intent.putExtra("selected_item", 0);
        intent.putExtra("view_only", true);
        udVar.getActivity().startActivityForResult(intent, 103);
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initCommonSayHi$1$1$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }
}
