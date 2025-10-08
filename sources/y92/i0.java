package y92;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import md2.k4;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ k0 f433054d;

    /* renamed from: e */
    public final /* synthetic */ Context f433055e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k0 k0Var, Context context) {
        super(2);
        this.f433054d = k0Var;
        this.f433055e = context;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        TextView textView;
        xd2.p pVar;
        xd2.p pVar2;
        l92.h hVar;
        l92.h hVar2;
        l92.h hVar3;
        int iIntValue = ((Number) obj).intValue();
        ta2.c item = (ta2.c) obj2;
        kotlin.jvm.internal.o.g(item, "item");
        k0 k0Var = this.f433054d;
        Object value = item;
        for (Map.Entry entry : k0Var.f433078m.entrySet()) {
            if (((Number) entry.getKey()).intValue() != iIntValue) {
                if (((ta2.c) entry.getValue()).f362840c == ta2.b.f362836e) {
                    value = entry.getValue();
                } else {
                    ((ta2.c) entry.getValue()).b(false);
                }
            }
        }
        boolean zB = kotlin.jvm.internal.o.b(value, item);
        HashMap map = k0Var.f433079n;
        if (!zB) {
            ta2.c cVar = (ta2.c) value;
            l92.a aVar = cVar.f362843f;
            int i16 = (aVar == null || (hVar3 = aVar.f296807b) == null) ? 0 : hVar3.f296835e;
            if (aVar != null) {
                l92.a aVar2 = item.f362843f;
                map.put(Integer.valueOf((aVar2 == null || (hVar2 = aVar2.f296807b) == null) ? 0 : hVar2.f296835e), aVar);
                l92.h hVar4 = aVar.f296807b;
                l92.a aVar3 = item.f362843f;
                hVar4.f296835e = (aVar3 == null || (hVar = aVar3.f296807b) == null) ? 0 : hVar.f296835e;
            }
            l92.a aVar4 = item.f362843f;
            if (aVar4 != null) {
                map.put(Integer.valueOf(i16), aVar4);
                aVar4.f296807b.f296835e = i16;
            }
            l92.a aVar5 = item.f362843f;
            item.a(cVar.f362843f);
            cVar.a(aVar5);
            item.b(false);
            cVar.b(false);
        }
        String strG0 = "";
        if (item.f362840c == ta2.b.f362836e) {
            l92.a aVar6 = item.f362843f;
            if (((aVar6 == null || (pVar2 = aVar6.f296806a) == null) ? "" : k4.G0(k4.f304092a, pVar2.f422721c, pVar2.f422722d, false, 4, null)).length() > 0) {
                Context context = this.f433055e;
                Resources resources = context.getResources();
                l92.a aVar7 = item.f362843f;
                if (aVar7 != null && (pVar = aVar7.f296806a) != null) {
                    strG0 = k4.G0(k4.f304092a, pVar.f422721c, pVar.f422722d, false, 4, null);
                }
                String string = resources.getString(R.string.m0y, strG0);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String string2 = context.getResources().getString(R.string.m0z);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                k0Var.v(string, string2);
            } else {
                k0Var.v("", "");
            }
        } else {
            k0Var.v("", "");
        }
        Set setEntrySet = k0Var.f433080o.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        Iterator it = setEntrySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            Map.Entry entry2 = (Map.Entry) it.next();
            l92.a aVar8 = (l92.a) map.get(entry2.getKey());
            if (!kotlin.jvm.internal.o.b(aVar8 != null ? aVar8.b() : null, ((l92.a) entry2.getValue()).b())) {
                z16 = true;
                break;
            }
        }
        View view = k0Var.f111734f;
        if (z16) {
            textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                textView.setEnabled(true);
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.aaz));
            }
        } else {
            textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                textView.setEnabled(false);
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
            }
        }
        return oh5.f0.f319900a;
    }
}
