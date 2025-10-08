package z53;

import a63.o;
import a63.p;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import rg0.j1;
import w90.e;
import x90.x;
import xp4.l3;

/* loaded from: classes.dex */
public class a extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ Bundle f441984e;

    /* renamed from: f */
    public final /* synthetic */ Map f441985f;

    /* renamed from: g */
    public final /* synthetic */ String f441986g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f441987h;

    /* renamed from: i */
    public final /* synthetic */ WeakReference f441988i;

    /* renamed from: m */
    public final /* synthetic */ d f441989m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, int i16, l3 l3Var, Bundle bundle, Map map, String str, WeakReference weakReference, String str2, WeakReference weakReference2) {
        super(i16, l3Var);
        this.f441989m = dVar;
        this.f441984e = bundle;
        this.f441985f = map;
        this.f441986g = str;
        this.f441987h = weakReference;
        this.f441988i = weakReference2;
    }

    @Override // p53.a
    public void a(View view) {
        String str;
        long j16 = this.f441984e.getLong("msg_id");
        d dVar = this.f441989m;
        dVar.f441995h = j16;
        Map map = this.f441985f;
        String str2 = this.f441986g;
        dVar.getClass();
        WeakReference weakReference = this.f441987h;
        if (weakReference != null) {
            try {
                if (weakReference.get() != null) {
                    dVar.f441994g = weakReference;
                    if ("new_tmpl_type_succeed_contact_window".equals((String) map.get(str2 + ".window_template.$type"))) {
                        String str3 = (String) map.get(str2 + ".window_template.title");
                        boolean z16 = x8.f182599a;
                        if (str3 == null) {
                            str3 = "";
                        }
                        dVar.f441996i = str3;
                        String str4 = (String) map.get(str2 + ".window_template.cancel_wording");
                        if (str4 == null) {
                            str4 = "";
                        }
                        dVar.f441997m = str4;
                        String str5 = (String) map.get(str2 + ".window_template.confirm_wording");
                        if (str5 == null) {
                            str5 = "";
                        }
                        dVar.f441998n = str5;
                        String str6 = (String) map.get(str2 + ".origin_username");
                        if (str6 == null) {
                            str6 = "";
                        }
                        dVar.f441999o = str6;
                        String str7 = (String) map.get(str2 + ".heir_username");
                        if (str7 == null) {
                            str7 = "";
                        }
                        dVar.f442000p = str7;
                        String str8 = (String) map.get(str2 + ".succeed_ticket");
                        if (str8 == null) {
                            str8 = "";
                        }
                        dVar.f442001q = str8;
                        ArrayList arrayListA = p.a(dVar.f441996i);
                        if (arrayListA != null && arrayListA.size() > 0) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = arrayListA.iterator();
                            while (true) {
                                int i16 = 0;
                                if (!it.hasNext()) {
                                    break;
                                }
                                o oVar = (o) it.next();
                                if (oVar != null && (str = oVar.f1449b) != null) {
                                    int i17 = oVar.f1448a;
                                    if (i17 == 0) {
                                        x xVar = (x) n0.c(x.class);
                                        Context context = a3.f181960a;
                                        ((e) xVar).getClass();
                                        arrayList.add(new SpannableString(a0.i(context, str)));
                                    } else if (i17 == 1) {
                                        while (true) {
                                            String str9 = str2 + ".window_template.link_list.link";
                                            if (i16 != 0) {
                                                str9 = str9 + i16;
                                            }
                                            if (x8.K0((String) map.get(str9))) {
                                                break;
                                            }
                                            String str10 = (String) map.get(str9 + ".$name");
                                            String str11 = (String) map.get(str9 + ".$type");
                                            if (str.equals(str10) && "link_plain".equals(str11)) {
                                                String str12 = (String) map.get(str9 + ".plain");
                                                if (str12 == null) {
                                                    str12 = "";
                                                }
                                                arrayList.add(str12);
                                            }
                                            i16++;
                                        }
                                    }
                                }
                            }
                            CharSequence spannableString = new SpannableString("");
                            Iterator it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                spannableString = TextUtils.concat(spannableString, (CharSequence) it5.next());
                            }
                            dVar.f441996i = spannableString.toString();
                        }
                        dVar.e((Context) weakReference.get());
                        dVar.f441993f = new x53.a(dVar.f441999o, dVar.f442000p, dVar.f442001q, 1);
                        j1.d().g(dVar.f441993f);
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.sysmsg.SysMsgHandlerNewLinkSucceedContact", "Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
        }
        p53.j1 j1Var = (p53.j1) n0.c(p53.j1.class);
        dVar.getClass();
        ((a63.e) j1Var).ga("new_link_succeed_contact", this.f441985f, this.f441984e, this.f441987h, this.f441988i);
    }
}
