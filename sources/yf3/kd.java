package yf3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.ui.base.MMLimitedClearEditTextWithPhoto;
import di5.a;

/* loaded from: classes.dex */
public final class kd extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(ud udVar) {
        super(0);
        this.f435703d = udVar;
    }

    @Override // di5.a
    public Object invoke() {
        ud udVar = this.f435703d;
        MMLimitedClearEditTextWithPhoto mMLimitedClearEditTextWithPhoto = (MMLimitedClearEditTextWithPhoto) udVar.findViewById(R.id.m9y);
        View addPhotoLayout = mMLimitedClearEditTextWithPhoto.getAddPhotoLayout();
        kotlin.jvm.internal.o.f(addPhotoLayout, "<get-addPhotoLayout>(...)");
        if ((udVar.getActivity() instanceof SayHiWithSnsPermissionUI) || (udVar.getActivity() instanceof SayHiWithSnsPermissionUI3)) {
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(addPhotoLayout, "friend_request_add_img_btn");
            aVar.ae(addPhotoLayout, 40, 33926);
            aVar.Xd(addPhotoLayout, ph5.c1.k(new oh5.l("friend_request_id", (String) ((oh5.n) udVar.f436001n).getValue()), new oh5.l("add_username", udVar.getUsername())));
        }
        return mMLimitedClearEditTextWithPhoto;
    }
}
