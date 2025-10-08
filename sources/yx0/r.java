package yx0;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.dialog.v1;
import nx0.g0;
import ox0.e1;
import ox0.q1;
import pp4.b0;

/* loaded from: classes4.dex */
public final class r implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f440219a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f440220b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v1 f440221c;

    public r(ViewGroup viewGroup, g0 g0Var, v1 v1Var) {
        this.f440219a = viewGroup;
        this.f440220b = g0Var;
        this.f440221c = v1Var;
    }

    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        boolean z16 = iArr != null && iArr[0] == 0;
        q1 q1Var = q1.f322949a;
        v1 v1Var = this.f440221c;
        g0 contact = this.f440220b;
        ViewGroup viewGroup = this.f440219a;
        if (z16) {
            r3 r3VarG = r3.g(viewGroup.getContext(), viewGroup.getContext().getString(R.string.f46576zq), false, 3, null);
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            p pVar = new p(r3VarG, v1Var);
            kotlin.jvm.internal.o.g(contact, "contact");
            m2.j("MicroMsg.OpenIMKefuLocationReqController", "ACCESS_FINE_LOCATION onPermissionGranted", null);
            String str = contact.field_username;
            q1Var.a(context, str != null ? str : "", true, new e1(pVar, contact, context));
            return;
        }
        r3 r3VarG2 = r3.g(viewGroup.getContext(), viewGroup.getContext().getString(R.string.f46576zq), false, 3, null);
        Context context2 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        q qVar = new q(r3VarG2, v1Var);
        kotlin.jvm.internal.o.g(contact, "contact");
        m2.j("MicroMsg.OpenIMKefuLocationReqController", "ACCESS_FINE_LOCATION onPermissionGranted", null);
        String str2 = contact.field_username;
        q1Var.a(context2, str2 != null ? str2 : "", true, new e1(qVar, contact, context2));
    }
}
