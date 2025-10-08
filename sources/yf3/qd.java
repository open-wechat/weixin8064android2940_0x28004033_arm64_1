package yf3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.contact.ContactSayHiImagePreviewUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class qd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f435879e;

    public qd(ud udVar, String str) {
        this.f435878d = udVar;
        this.f435879e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$showWithLocalPath$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ud udVar = this.f435878d;
        Intent intent = new Intent(udVar.getActivity(), (Class<?>) ContactSayHiImagePreviewUI.class);
        j45.t.e(intent, true);
        intent.putExtra("Contact_User", udVar.getUsername());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f435879e);
        intent.putExtra("remark_image_path", arrayList2);
        intent.putExtra("selected_item", 0);
        intent.putExtra("view_only", false);
        udVar.getActivity().startActivityForResult(intent, 103);
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$showWithLocalPath$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
