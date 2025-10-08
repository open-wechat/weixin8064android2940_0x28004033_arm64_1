package yf3;

import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kq1.a;

/* loaded from: classes.dex */
public final class v1 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public qq1.c f436012d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f436013e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f436012d = qq1.c.WeChatNotesandTabsPage;
        this.f436013e = oh5.h.a(new u1(activity));
    }

    public final void B3() {
        int i16;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        u70.k2 k2Var = (u70.k2) zVar.a(activity).a(u70.k2.class);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("view_id", k2Var.f370520i ? "friend_verificate_finish" : "notesand_tabs_finish");
        lVarArr[1] = new oh5.l("add_username", k2Var.getUsername());
        lVarArr[2] = new oh5.l("note_sid", (String) ((oh5.n) k2Var.f370518g).getValue());
        String chooseData = k2Var.f370525q;
        List finishData = k2Var.f370528t;
        kotlin.jvm.internal.o.g(chooseData, "chooseData");
        if (Boolean.valueOf(!wk5.n0.K(chooseData)).booleanValue()) {
            kotlin.jvm.internal.o.g(finishData, "finishData");
            i16 = Boolean.valueOf(((ArrayList) finishData).contains(chooseData)).booleanValue() ? 1 : 2;
        } else {
            i16 = 0;
        }
        lVarArr[3] = new oh5.l("is_reedit_photo", Integer.valueOf(i16));
        List chooseData2 = k2Var.f370524p;
        List list = k2Var.f370527s;
        u70.g1 g1Var = u70.g1.f370480d;
        kotlin.jvm.internal.o.g(chooseData2, "chooseData");
        lVarArr[4] = new oh5.l("is_reedit_phone", Integer.valueOf(Boolean.valueOf(((ArrayList) chooseData2).isEmpty() ^ true).booleanValue() ? ((Boolean) g1Var.invoke(list, chooseData2)).booleanValue() ? 1 : 2 : 0));
        List chooseData3 = k2Var.f370523o;
        String str = k2Var.f370526r;
        u70.h1 h1Var = u70.h1.f370491d;
        kotlin.jvm.internal.o.g(chooseData3, "chooseData");
        lVarArr[5] = new oh5.l("is_reedit_note", Integer.valueOf(Boolean.valueOf(((ArrayList) chooseData3).isEmpty() ^ true).booleanValue() ? ((Boolean) h1Var.invoke(str, chooseData3)).booleanValue() ? 1 : 2 : 0));
        Map mapK = ph5.c1.k(lVarArr);
        mapK.putAll(k2Var.f370522n);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        sz2.m mVar = (sz2.m) zVar.a(activity2).a(sz2.m.class);
        Map mapK2 = ph5.c1.k(new oh5.l("main_tag_adopt_cnt", String.valueOf(mVar.f359913m)), new oh5.l("list_tag_adopt_cnt", String.valueOf(mVar.f359914n)), new oh5.l("main_tag_select_cnt", String.valueOf(mVar.f359917q.size())));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mapK);
        linkedHashMap.putAll(mapK2);
        int iOrdinal = this.f436012d.ordinal();
        linkedHashMap.put("view_id", iOrdinal != 196 ? iOrdinal != 197 ? iOrdinal != 202 ? "" : "friend_apply_send" : "notesand_tabs_finish" : "friend_verificate_finish");
        ah0.v.J(null, new t1(linkedHashMap));
    }

    public final void C3(qq1.c id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f436012d = id6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactModInfoReportUIC", "set currentPageId: " + id6, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("Contact_User");
        int intExtra = getIntent().getIntExtra("Contact_Scene", 9);
        int i16 = 3;
        if (intExtra == 3) {
            i16 = 4;
        } else if (intExtra == 30) {
            i16 = 2;
        } else if (intExtra == 14) {
            i16 = 1;
        } else if (intExtra != 15) {
            i16 = intExtra != 17 ? intExtra != 18 ? 0 : 6 : 5;
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        if (vVar != null) {
            a aVar = (a) vVar;
            aVar.Ld(getActivity(), this.f436012d);
            aVar.Rd(getActivity(), this.f436012d.name());
            aVar.ae(getActivity(), 4, 33926);
            aVar.da(getActivity(), new r1(this, stringExtra, i16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactModInfoReportUIC", "generate page=" + this.f436012d + " note_sid: " + ((String) ((oh5.n) this.f436013e).getValue()) + " username: " + stringExtra + ", addScene: " + i16, null);
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.cd8);
        a aVar2 = (a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar2.Wc(linearLayout);
        aVar2.pe(linearLayout, "contact_add_tag");
        aVar2.da(linearLayout, new s1(this, stringExtra));
        aVar2.ae(linearLayout, 8, 33926);
    }
}
