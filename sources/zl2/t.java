package zl2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f446137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar) {
        super(1);
        this.f446137d = wVar;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        w wVar = this.f446137d;
        wVar.getClass();
        if (it instanceof JSONObject) {
            try {
                int iOptInt = ((JSONObject) it).optInt("warnFlag");
                String strOptString = ((JSONObject) it).optString("warningWording");
                wVar.f446146f = ((JSONObject) it).optInt("tagType");
                String strOptString2 = ((JSONObject) it).optString("tagSecKey");
                kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                wVar.f446147g = strOptString2;
                m2.j("FinderPostAddTagUIC", "[finishSetWarningWording] warnFlag:" + iOptInt + " warningWording:" + strOptString + " tagType:" + wVar.f446146f + " tagSecKey:" + wVar.f446147g, null);
                oh5.g gVar = wVar.f446145e;
                if (iOptInt == 1) {
                    ((TextView) ((oh5.n) gVar).getValue()).setText(strOptString);
                } else {
                    ((TextView) ((oh5.n) gVar).getValue()).setText(wVar.getString(R.string.nq9));
                }
            } catch (JSONException e16) {
                m2.e("FinderPostAddTagUIC", String.valueOf(e16.getMessage()), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
