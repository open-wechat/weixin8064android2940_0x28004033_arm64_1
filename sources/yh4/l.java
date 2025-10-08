package yh4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import fs2.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public class l extends a {

    /* renamed from: c, reason: collision with root package name */
    public List f436974c;

    /* renamed from: d, reason: collision with root package name */
    public final List f436975d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f436976e;

    public l(String str, List list) {
        super(str, Integer.MAX_VALUE);
        this.f436975d = list;
    }

    @Override // yh4.a
    public void a(List list) {
        this.f436974c = list;
        if (list != null) {
            List list2 = this.f436975d;
            ArrayList arrayList = new ArrayList(list2.size());
            Iterator it = this.f436974c.iterator();
            while (it.hasNext()) {
                w wVar = (w) it.next();
                int iIndexOf = list2.indexOf(((u1) ((i3) j1.s(i3.class))).fa().n(wVar.f233145e, true).h1());
                if (iIndexOf >= 0) {
                    if (iIndexOf < arrayList.size()) {
                        arrayList.add(iIndexOf, wVar);
                    } else {
                        arrayList.add(wVar);
                    }
                    it.remove();
                }
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                this.f436974c.add(0, (w) arrayList.get(size));
            }
        }
        this.f436976e = true;
    }

    public void b(w wVar, d3 d3Var, JSONObject jSONObject) throws JSONException {
        String str = wVar.f233148h;
        Context context = a3.f181960a;
        StringBuilder sb6 = new StringBuilder("<em class=\\\"highlight\\\">");
        String str2 = this.f436957a;
        sb6.append(str2);
        sb6.append("</em>");
        String strReplaceFirst = str.replaceFirst(str2, sb6.toString());
        int i16 = wVar.f233143c;
        if (i16 != 1) {
            if (i16 == 15) {
                strReplaceFirst = context.getString(R.string.l57) + strReplaceFirst;
            } else if (i16 != 4 && i16 != 5) {
                strReplaceFirst = "";
            }
        }
        try {
            jSONObject.put("displayText", strReplaceFirst);
        } catch (JSONException e16) {
            m2.n("JsapiFtsMatchContact", e16, "", new Object[0]);
        }
    }
}
