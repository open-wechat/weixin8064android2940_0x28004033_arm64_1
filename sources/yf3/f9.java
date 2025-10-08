package yf3;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMSearchFriendtLogStruct;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j9 f435543d;

    public f9(j9 j9Var) {
        this.f435543d = j9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NormalHandler$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j9 j9Var = this.f435543d;
        if (j9Var.f435664f.C1.getIntent() != null) {
            String stringExtra = j9Var.f435664f.C1.getIntent().getStringExtra("key_ww_add_session_id");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                OpenIMSearchFriendtLogStruct openIMSearchFriendtLogStruct = new OpenIMSearchFriendtLogStruct();
                openIMSearchFriendtLogStruct.p(stringExtra);
                openIMSearchFriendtLogStruct.f56873e = 0L;
                openIMSearchFriendtLogStruct.f56875g = 1L;
                openIMSearchFriendtLogStruct.k();
            }
        }
        j9Var.m();
        int i16 = j9Var.f435664f.B1;
        if (i16 != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11263, Integer.valueOf(i16), j9Var.f435664f.K.h1());
        }
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NormalHandler$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
