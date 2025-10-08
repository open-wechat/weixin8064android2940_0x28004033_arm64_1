package zx;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import d35.f3;
import d35.j4;
import d35.l2;
import d35.l3;
import d35.o4;
import d35.w2;
import d90.d1;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;
import ox.y1;

/* loaded from: classes.dex */
public final class n0 implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447819g;
    }

    @Override // zx.n
    public boolean b() {
        return true;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        int iOptInt = data.optInt("selectType", 0);
        int i17 = uy.e.f376846a;
        if (iOptInt == 1) {
            f(i16, context, data, callback, jSONObject);
            return;
        }
        if (iOptInt != 2) {
            f(i16, context, data, callback, jSONObject);
            return;
        }
        String strOptString = data.optString("ticket");
        m2.j("MicroMsg.SelectContactEcsActionHandler", "handleSelectGroupMember, ticket:" + strOptString, null);
        if (context == null) {
            m2.j("MicroMsg.SelectContactEcsActionHandler", "handleSelectGroupMember, ticket:" + strOptString + ", context is null", null);
            callback.a();
            return;
        }
        String str = ((IPCString) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, new IPCString(strOptString), z.class)).f64406d;
        if (str == null || str.length() == 0) {
            m2.j("MicroMsg.SelectContactEcsActionHandler", "handleSelectGroupMember, ticket:" + strOptString + ", get chatroomName is null", null);
            callback.a();
            return;
        }
        m2.j("MicroMsg.SelectContactEcsActionHandler", "handleSelectGroupMember, chatroomName:" + str, null);
        int iA = je.a.a(this);
        ue.h.a(context).f(new m0(iA, callback, strOptString, context));
        d1 d1Var = (d1) bv4.n0.c(d1.class);
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        String string = appCompatActivity.getString(R.string.ncb);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        kotlin.jvm.internal.o.d(str);
        ph5.p0 p0Var = ph5.p0.f327427d;
        ((c90.p0) d1Var).getClass();
        m2.j("MicroMsg.MvvmSelectContactEcsFeatureService", "createSelectGroupMembersIntent title:" + string + " chatroomName:" + str + " selectedMemberList:" + p0Var + " allUserNameList:" + p0Var, null);
        Intent intent = new Intent(appCompatActivity, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", string);
        intent.putExtra("chatroomName", str);
        intent.putExtra("chatroommemberlist", ph5.n0.e0(p0Var, ",", null, null, 0, null, null, 62, null));
        intent.putExtra("block_contact", w1.s());
        d05.j0.a(intent, o4.class);
        d05.j0.a(intent, e35.z.class);
        d05.j0.a(intent, e35.k.class);
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, d35.s.class);
        d05.j0.a(intent, f3.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        intent.putExtra("block_contact", w1.s());
        appCompatActivity.startActivityForResult(intent, iA);
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(int r16, android.content.Context r17, org.json.JSONObject r18, ox.y1 r19, org.json.JSONObject r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.n0.f(int, android.content.Context, org.json.JSONObject, ox.y1, org.json.JSONObject):void");
    }
}
