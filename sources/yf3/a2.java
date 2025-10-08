package yf3;

import android.content.Intent;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI2;
import di5.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f435365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435366e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(com.tencent.mm.storage.d3 d3Var, ContactMoreInfoUI contactMoreInfoUI) {
        super(0);
        this.f435365d = d3Var;
        this.f435366e = contactMoreInfoUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.storage.d3 contact = this.f435365d;
        kotlin.jvm.internal.o.g(contact, "contact");
        ContactMoreInfoUI context = this.f435366e;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent(context, (Class<?>) (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_set_default_chatonly, 0) == 0 ? PermissionSettingUI.class : PermissionSettingUI2.class));
        intent.putExtra("sns_permission_userName", contact.h1());
        intent.putExtra("sns_permission_anim", true);
        intent.putExtra("sns_permission_block_scene", 1);
        intent.putExtra("INTENT_SOURCE_FROM_PROFILE_MENU", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/profile/ProfileUtilsKt", "jumpToPermissionSettingUI", "(Lcom/tencent/mm/storage/Contact;Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/profile/ProfileUtilsKt", "jumpToPermissionSettingUI", "(Lcom/tencent/mm/storage/Contact;Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
